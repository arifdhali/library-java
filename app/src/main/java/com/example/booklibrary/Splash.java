package com.example.booklibrary;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

public class Splash extends AppCompatActivity {

    ProgressBar progressBar;
    int progressStatus = 0;
    Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        progressBar = findViewById(R.id.progressBar);

        new Thread(() -> {
            while (progressStatus < 100) {
                progressStatus++;
                handler.post(() -> progressBar.setProgress(progressStatus));

                try {
                    Thread.sleep(25);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            Intent i = new Intent(Splash.this, MainActivity.class);
            startActivity(i);
            finish();
        }).start();
    }
}
