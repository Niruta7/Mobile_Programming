package com.example.mplab1;

import android.os.Bundle;
import android.content.Intent;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class Question11 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.question11);

        EditText p = findViewById(R.id.principal);
        EditText r = findViewById(R.id.rate);
        EditText t = findViewById(R.id.time);

        Button calculate = findViewById(R.id.calculate);

        calculate.setOnClickListener(v -> {

            double principal = Double.parseDouble(p.getText().toString());
            double rate = Double.parseDouble(r.getText().toString());
            double time = Double.parseDouble(t.getText().toString());

            double si = (principal * rate * time) / 100;

            Intent intent = new Intent(Question11.this,
                    InterestResultActivity.class);

            intent.putExtra("result", si);
            startActivity(intent);
        });
    }
}