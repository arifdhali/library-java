package com.example.booklibrary;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.booklibrary.database.MyDb;

public class MainActivity extends AppCompatActivity {

    Button addBook, allbook;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        addBook = findViewById(R.id.addpage);
        allbook = findViewById(R.id.allBook);
        addBook.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddBook.class);
            startActivity(intent);
        });
        allbook.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CatalogBook.class);
            startActivity(intent);
        });
    }
}