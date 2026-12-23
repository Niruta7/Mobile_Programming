package com.example.mplab1;

import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;

public class Question7 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.question7);

        // Explicit Intent
        findViewById(R.id.explicit).setOnClickListener(v -> {
            Intent i = new Intent(this, IntentActivity.class);
            startActivity(i);
        });

        // Implicit Intent
        findViewById(R.id.implicit).setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com"));
            startActivity(i);
        });
    }
}