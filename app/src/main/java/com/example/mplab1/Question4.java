package com.example.mplab1;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class Question4 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.question4);

        EditText name = findViewById(R.id.name);
        Button ok = findViewById(R.id.ok);
        TextView result = findViewById(R.id.result);

        ok.setOnClickListener(v -> {
            String username = name.getText().toString();
            result.setText("Hello " + username);
        });
    }
}