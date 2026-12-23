package com.example.mplab1;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class Question3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.question3);

        Spinner province = findViewById(R.id.province);
        CheckBox terms = findViewById(R.id.terms);
        Button register = findViewById(R.id.register);

        String[] provinces = {
                "Koshi",
                "Madhesh",
                "Bagmati",
                "Gandaki",
                "Lumbini",
                "Karnali",
                "Sudurpashchim"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_item,
                        provinces);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        province.setAdapter(adapter);

        register.setOnClickListener(v -> {
            if (terms.isChecked()) {
                Toast.makeText(this,
                        "Registration Successful",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "Please Accept Terms",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}