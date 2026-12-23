package com.example.mplab1;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class Question5 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.question5);

        EditText username = findViewById(R.id.username);
        EditText password = findViewById(R.id.password);
        EditText address = findViewById(R.id.address);
        EditText age = findViewById(R.id.age);

        RadioGroup gender = findViewById(R.id.gender);
        DatePicker dob = findViewById(R.id.dob);
        Spinner state = findViewById(R.id.state);

        Button submit = findViewById(R.id.submit);
        TextView result = findViewById(R.id.result);

        String[] states = {
                "Koshi", "Madhesh", "Bagmati",
                "Gandaki", "Lumbini", "Karnali",
                "Sudurpashchim"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_item,
                        states);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        state.setAdapter(adapter);

        submit.setOnClickListener(v -> {

            int selectedId =
                    gender.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this,
                        "Select Gender",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selectedGender =
                    findViewById(selectedId);

            String date = dob.getDayOfMonth() + "/" +
                    (dob.getMonth() + 1) + "/" +
                    dob.getYear();

            String data =
                    "User Name: " + username.getText() +
                            "\nPassword: " + password.getText() +
                            "\nAddress: " + address.getText() +
                            "\nGender: " + selectedGender.getText() +
                            "\nAge: " + age.getText() +
                            "\nDate of Birth: " + date +
                            "\nState: " + state.getSelectedItem();

            result.setText(data);
        });
    }
}