package com.example.mplab1;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class Question8 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.question8);

        EditText n1 = findViewById(R.id.number1);
        EditText n2 = findViewById(R.id.number2);
        EditText op = findViewById(R.id.operator);

        findViewById(R.id.calculate).setOnClickListener(v -> {
            try {
                double a = Double.parseDouble(n1.getText().toString());
                double b = Double.parseDouble(n2.getText().toString());
                double result;

                switch (op.getText().toString().trim()) {
                    case "+": result = a + b; break;
                    case "-": result = a - b; break;
                    case "*": result = a * b; break;
                    case "/":
                        if (b == 0) {
                            Toast.makeText(this, "Cannot divide by zero",
                                    Toast.LENGTH_SHORT).show();
                            return;
                        }
                        result = a / b;
                        break;
                    default:
                        Toast.makeText(this, "Invalid Operator",
                                Toast.LENGTH_SHORT).show();
                        return;
                }

                Toast.makeText(this, "Result: " + result,
                        Toast.LENGTH_SHORT).show();

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Enter valid numbers",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}