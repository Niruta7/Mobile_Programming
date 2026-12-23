package com.example.mplab1;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second_activity);

        TextView result = findViewById(R.id.result);

        String name = getIntent().getStringExtra("name");

        result.setText("Hello " + name);
    }
}