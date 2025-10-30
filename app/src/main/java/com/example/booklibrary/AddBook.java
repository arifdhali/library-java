package com.example.booklibrary;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import android.widget.Button;

import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.booklibrary.database.MyDb;

import java.util.Calendar;

public class AddBook extends AppCompatActivity {

    EditText etTitle, etAuthor, etISBN, etPublisher, etYear, etGenre, etQuantity, etCategory;
    Button btnSave;
    ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_book);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.addBook), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Bind Views
        etTitle = findViewById(R.id.etBookTitle);
        etAuthor = findViewById(R.id.etAuthor);
        etISBN = findViewById(R.id.etISBN);
        etCategory = findViewById(R.id.etCategory);
        etPublisher = findViewById(R.id.etPublisher);
        etYear = findViewById(R.id.etYear);
        etGenre = findViewById(R.id.etGenre);
        etQuantity = findViewById(R.id.etQuantity);
        btnSave = findViewById(R.id.btnSaveBook);
        btnBack = findViewById(R.id.btnBack);

        // Date Picker
        etYear.setFocusable(false);
        etYear.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            new DatePickerDialog(AddBook.this, (view, y, m, d) ->
                    etYear.setText(d + "/" + (m + 1) + "/" + y), year, month, day).show();
        });

        // Back Button Action
        btnBack.setOnClickListener(v -> finish());

        // Save Book
        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String author = etAuthor.getText().toString().trim();
            String category = etCategory.getText().toString().trim();
            String year = etYear.getText().toString().trim();

            if (title.isEmpty() || author.isEmpty() || year.isEmpty()) {
                Toast.makeText(AddBook.this, "Please fill required fields!", Toast.LENGTH_SHORT).show();
                return;
            }

            int qty = 1;
            if (!etQuantity.getText().toString().isEmpty()) {
                qty = Integer.parseInt(etQuantity.getText().toString());
            }
            btnSave.setEnabled(false);
            btnSave.setText(ContextCompat.getString(this,R.string.submitting));
            btnSave.setBackground(ContextCompat.getDrawable(this,R.drawable.disabled_button));
            MyDb db = new MyDb(AddBook.this);
           Boolean inserted =  db.insertBook(title, author, category, year, qty);

            if (inserted) {
                Toast.makeText(AddBook.this, "✅ Book Added Successfully", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(AddBook.this,CatalogBook.class);
                startActivity(intent);
            } else {
                Toast.makeText(AddBook.this, "❌ Failed to add book", Toast.LENGTH_SHORT).show();
                btnSave.setEnabled(false);
                btnSave.setText(ContextCompat.getString(this,R.string.save_book));
            }
        });
    }
}
