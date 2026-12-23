package com.example.mplab1;

import android.os.Bundle;
import android.content.Intent;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class Question6 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.question6);

        EditText name = findViewById(R.id.name);
        Button send = findViewById(R.id.send);

        send.setOnClickListener(v -> {

            String username = name.getText().toString();

            Intent intent = new Intent(
                    Question6.this,
                    SecondActivity.class);

            intent.putExtra("name", username);

            startActivity(intent);
        });
    }
}