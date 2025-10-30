package com.example.booklibrary.Adapter;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.booklibrary.R;
import com.example.booklibrary.UpdateBook;
import com.example.booklibrary.model.Book;

import java.util.ArrayList;

public class CatalogAdapter extends RecyclerView.Adapter<CatalogAdapter.CatalogsHolder> {

    private Context context;
    private ArrayList<Book> books;

    public CatalogAdapter(Context context, ArrayList<Book> Books) {
        this.context = context;
        this.books = Books;
    }

    @NonNull
    @Override
    public CatalogsHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.catalog_list, parent, false);
        return new CatalogsHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CatalogsHolder holder, int position) {
        Book book = books.get(position);

        holder.title.setText(book.getTitle());
        holder.author.setText(book.getAuthor());
        holder.bookImage.setBackground(ContextCompat.getDrawable(context, R.drawable.img));
        Log.d("Book statuss",String.valueOf(book.getStatus()));
        if (book.getStatus()) {
            holder.status.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.status_dot_available));
        } else {
            holder.status.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.status_dot_checked));
        }

        // Update books
        holder.updateButton.setOnClickListener(v -> handleUpdateBook(book));
    }

    private void handleUpdateBook(Book book) {
        Intent intent = new Intent(context, UpdateBook.class);
        intent.putExtra("book_id", book.getBookId());
        context.startActivity(intent);
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    // 🔄 Used for updating the list dynamically (for search)
    public void updateList(ArrayList<Book> newBooks) {
        this.books = newBooks;
        notifyDataSetChanged();
    }

    public class CatalogsHolder extends RecyclerView.ViewHolder {
        TextView title, author;
        ImageView status, bookImage, updateButton;

        public CatalogsHolder(@NonNull View cataView) {
            super(cataView);
            title = cataView.findViewById(R.id.bookTitle);
            author = cataView.findViewById(R.id.bookAuthor);
            status = cataView.findViewById(R.id.statusDot);
            bookImage = cataView.findViewById(R.id.bookImage);
            updateButton = cataView.findViewById(R.id.updateBook);
        }
    }
}
