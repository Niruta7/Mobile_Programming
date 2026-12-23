package com.example.mplab1;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class Question9 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.question9);

        EditText name = findViewById(R.id.name);
        EditText email = findViewById(R.id.email);
        EditText age = findViewById(R.id.age);
        EditText website = findViewById(R.id.website);

        RadioGroup gender = findViewById(R.id.gender);
        TextView result = findViewById(R.id.result);

        findViewById(R.id.submit).setOnClickListener(v -> {

            int id = gender.getCheckedRadioButtonId();
            String g = id == -1 ? "Not Selected" :
                    ((RadioButton)findViewById(id)).getText().toString();

            String data = "Name: " + name.getText()
                    + "\nEmail: " + email.getText()
                    + "\nGender: " + g
                    + "\nAge: " + age.getText()
                    + "\nWebsite: " + website.getText();

            result.setText(data);
        });
    }
}