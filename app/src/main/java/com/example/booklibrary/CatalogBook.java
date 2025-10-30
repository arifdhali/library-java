package com.example.booklibrary;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.AutoCompleteTextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.booklibrary.Adapter.CatalogAdapter;
import com.example.booklibrary.database.MyDb;
import com.example.booklibrary.model.Book;

import java.util.ArrayList;

public class CatalogBook extends AppCompatActivity {

    ArrayList<Book> data;
    RecyclerView rvBooks;
    CatalogAdapter adapter;
    AutoCompleteTextView etSearch;
    MyDb db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_catalog_book);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = new MyDb(this);
        data = db.getCatalogs();

        rvBooks = findViewById(R.id.rvBooks);
        etSearch = findViewById(R.id.etSearch);

        rvBooks.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CatalogAdapter(this, data);
        rvBooks.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String searchValue = s.toString().trim();
                if (searchValue.isEmpty()) {
                    data = db.getCatalogs();
                } else {
                    data = db.searchBooks(searchValue);
                }
                adapter.updateList(data);
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });
    }
}
