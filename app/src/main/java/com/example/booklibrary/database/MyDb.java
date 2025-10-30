package com.example.booklibrary.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import com.example.booklibrary.model.Book;

import java.util.ArrayList;

public class MyDb extends SQLiteOpenHelper {
    // BOOK TABLE
    public static final String TABLE_BOOKS = "books";
    public static final String BOOK_ID = "book_id";
    public static final String BOOK_TITLE = "title";
    public static final String BOOK_AUTHOR = "author";
    public static final String BOOK_CATEGORY = "category";
    public static final String BOOK_YEAR = "published_year";
    public static final String BOOK_QUANTITY = "quantity";
    public static final String BOOK_AVAILABLE = "available";
    public static final String BOOK_STATUS = "status";
    // USERS TABLE
    public static final String TABLE_USERS = "users";
    public static final String USER_ID = "user_id";
    public static final String USER_NAME = "name";
    public static final String USER_EMAIL = "email";
    // ISSUED BOOKS TABLE
    public static final String TABLE_ISSUED = "issued_books";
    public static final String ISSUE_ID = "issue_id";
    public static final String ISSUE_BOOK_ID = "book_id";
    public static final String ISSUE_USER_ID = "issued_to";
    public static final String ISSUE_DATE = "issue_date";
    public static final String RETURN_DATE = "return_date";
    public static final String STATUS = "status"; // Issued / Returned
    private static final String DB_NAME = "book.db";
    private static final int DB_VERSION = 2;

    public MyDb(Context context) {
        super(context, DB_NAME, null, DB_VERSION);

    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createBookTable = "CREATE TABLE " + TABLE_BOOKS + " (" +
                BOOK_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                BOOK_TITLE + " TEXT NOT NULL, " +
                BOOK_AUTHOR + " TEXT NOT NULL, " +
                BOOK_CATEGORY + " TEXT, " +
                BOOK_YEAR + " TEXT, " +
                BOOK_QUANTITY + " INTEGER DEFAULT 1, " +
                BOOK_AVAILABLE + " INTEGER DEFAULT 1, " +
                BOOK_STATUS + " INTEGER DEFAULT 1)";

        String createUserTable = "CREATE TABLE " + TABLE_USERS + " (" +
                USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                USER_NAME + " TEXT NOT NULL, " +
                USER_EMAIL + " TEXT UNIQUE)";


        String createIssuedTable = "CREATE TABLE " + TABLE_ISSUED + " (" +
                ISSUE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                ISSUE_BOOK_ID + " INTEGER, " +
                ISSUE_USER_ID + " INTEGER, " +
                ISSUE_DATE + " TEXT NOT NULL, " +
                RETURN_DATE + " TEXT, " +
                STATUS + " TEXT DEFAULT 'Issued', " +
                "FOREIGN KEY(" + ISSUE_BOOK_ID + ") REFERENCES " +
                TABLE_BOOKS + "(" + BOOK_ID + "), " +
                "FOREIGN KEY(" + ISSUE_USER_ID + ") REFERENCES " +
                TABLE_USERS + "(" + USER_ID + "))";


        db.execSQL(createBookTable);
        db.execSQL(createUserTable);
        db.execSQL(createIssuedTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ISSUED);

        onCreate(db);
    }

//    INSERT BOOK
    public Boolean insertBook(String title, String author, String category, String year, int qty) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(BOOK_TITLE, title);
        cv.put(BOOK_AUTHOR, author);
        cv.put(BOOK_CATEGORY, category);
        cv.put(BOOK_YEAR, year);
        cv.put(BOOK_QUANTITY, qty);
        cv.put(BOOK_AVAILABLE, qty);
        cv.put(BOOK_STATUS, 1);

        long result = db.insert(TABLE_BOOKS, null, cv);

        return result != -1;
    }

    private void insertUsers(SQLiteDatabase db, String username, String email) {
        ContentValues cv = new ContentValues();
        cv.put(USER_NAME, username);
        cv.put(USER_EMAIL, email);

        db.insert(TABLE_USERS, null, cv);
    }

    public ArrayList<Book> searchBooks(String searchValue) {
        SQLiteDatabase db = this.getReadableDatabase();
        ArrayList<Book> searchResults = new ArrayList<>();

        String query = "SELECT * FROM " + TABLE_BOOKS +
                " WHERE LOWER(" + BOOK_TITLE + ") LIKE ? OR LOWER(" + BOOK_AUTHOR + ") LIKE ?";
        String value = "%" + searchValue.toLowerCase().trim() + "%";

        Cursor cursor = db.rawQuery(query, new String[]{value, value});

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(BOOK_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(BOOK_TITLE));
                String author = cursor.getString(cursor.getColumnIndexOrThrow(BOOK_AUTHOR));
                Boolean status = cursor.getInt(cursor.getColumnIndexOrThrow(BOOK_STATUS)) == 1;
                searchResults.add(new Book(id, title, author, status));
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return searchResults;
    }

    public ArrayList<Book> getCatalogs() {
        SQLiteDatabase db = this.getReadableDatabase();
        ArrayList<Book> catalogsBooks = new ArrayList<>();
        String query = "SELECT * FROM " + TABLE_BOOKS;

        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(BOOK_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(BOOK_TITLE));
                String author = cursor.getString(cursor.getColumnIndexOrThrow(BOOK_AUTHOR));
                Boolean status = cursor.getInt(cursor.getColumnIndexOrThrow(BOOK_STATUS)) == 1;
                catalogsBooks.add(new Book(id, title, author, status));
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();

        return catalogsBooks;
    }

    public ArrayList<Book> getBooksByID(int bookId) {
        SQLiteDatabase db = this.getReadableDatabase();
        ArrayList<Book> allBooks = new ArrayList<>();

        String query = "SELECT * FROM " + TABLE_BOOKS + " WHERE " + BOOK_ID + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(bookId)});

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(BOOK_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(BOOK_TITLE));
                String author = cursor.getString(cursor.getColumnIndexOrThrow(BOOK_AUTHOR));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(BOOK_CATEGORY));
                String year = cursor.getString(cursor.getColumnIndexOrThrow(BOOK_YEAR));
                int quantity = cursor.getInt(cursor.getColumnIndexOrThrow(BOOK_QUANTITY));
                boolean status = cursor.getInt(cursor.getColumnIndexOrThrow(BOOK_STATUS)) == 1;

                allBooks.add(new Book(id, title, author, category, year, quantity,status));
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return allBooks;
    }
    public boolean updateBook(int id, String title, String author, String category, String year, int quantity, int status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(BOOK_TITLE, title);
        cv.put(BOOK_AUTHOR, author);
        cv.put(BOOK_CATEGORY, category);
        cv.put(BOOK_YEAR, year);
        cv.put(BOOK_QUANTITY, quantity);
        cv.put(BOOK_STATUS, status);

        int result = db.update(TABLE_BOOKS, cv, BOOK_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();

        return result > 0;
    }




}
