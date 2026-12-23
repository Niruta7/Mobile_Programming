package com.example.mplab1;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class InterestResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.interest_result);

        TextView result = findViewById(R.id.result);

        double si = getIntent().getDoubleExtra("result", 0);

        result.setText("Simple Interest: " + si);
    }
}
