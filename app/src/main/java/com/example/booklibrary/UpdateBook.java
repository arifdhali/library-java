package com.example.booklibrary;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.booklibrary.database.MyDb;
import com.example.booklibrary.model.Book;
import com.google.android.material.button.MaterialButton;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class UpdateBook extends AppCompatActivity {
    int bookid;
    EditText etBookTitle, etAuthor, etPublisher, etYear, etCategory, etQuantity;
    AppCompatSpinner statusSpinner;


    MaterialButton updateBookBtn, deleteBookBtn;

//    all book


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_book);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.updateBookPage), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etBookTitle = findViewById(R.id.etBookTitle);
        etAuthor = findViewById(R.id.etAuthor);
        etPublisher = findViewById(R.id.etPublisher);
        etYear = findViewById(R.id.etYear);
        etCategory = findViewById(R.id.etCategory);
        etQuantity = findViewById(R.id.etQuantity);
        statusSpinner = findViewById(R.id.status);
        updateBookBtn = findViewById(R.id.btnUpdateBook);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Active", "Inactive"}
        );
        statusSpinner.setAdapter(adapter);
        bookid = getIntent().getIntExtra("book_id", -1);
        MyDb db = new MyDb(this);
        ArrayList<Book> books = db.getBooksByID(bookid);
        loadUpdateData(books);
        updateBookBtn.setOnClickListener(v -> handleUpdateBooks(db));
    }

    private void handleUpdateBooks(MyDb db) {

        String newTitle = etBookTitle.getText().toString().trim();
        String newAuthor = etAuthor.getText().toString().trim();
        String newPublisher = etPublisher.getText().toString().trim();
        String newYear = etYear.getText().toString().trim();
        String newCategory = etCategory.getText().toString().trim();
        int newQuantity = Integer.parseInt(etQuantity.getText().toString().trim());
        String newStatus = statusSpinner.getSelectedItem().toString();

        int updatedStatus = newStatus.equalsIgnoreCase("Active") ? 1 : 0;


        Boolean isUpdated = db.updateBook(bookid, newTitle, newAuthor, newCategory, newYear, newQuantity, updatedStatus);
        if (isUpdated) {
            Intent intent = new Intent(UpdateBook.this, CatalogBook.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        }

    }

    private void loadUpdateData(ArrayList<Book> books) {
        if (bookid != -1) {
            Book book = books.get(0);
            etBookTitle.setText(book.getTitle());
            etAuthor.setText(book.getAuthor());
            etYear.setText(book.getYear());
            etCategory.setText(book.getCategory());
            etQuantity.setText(String.valueOf(book.getAvailable()));
            if(book.getStatus()){
                statusSpinner.setSelection(0);
            }else{
                statusSpinner.setSelection(1);

            }
        }
    }
}