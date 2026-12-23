package com.example.mplab1;

import android.os.Bundle;
import android.content.Intent;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class Question10 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.question10);

        EditText name = findViewById(R.id.name);
        EditText email = findViewById(R.id.email);
        EditText phone = findViewById(R.id.phone);
        EditText address = findViewById(R.id.address);

        Button submit = findViewById(R.id.submit);

        submit.setOnClickListener(v -> {
            Intent intent = new Intent(Question10.this, DisplayActivity.class);

            intent.putExtra("name", name.getText().toString());
            intent.putExtra("email", email.getText().toString());
            intent.putExtra("phone", phone.getText().toString());
            intent.putExtra("address", address.getText().toString());

            startActivity(intent);
        });
    }
}