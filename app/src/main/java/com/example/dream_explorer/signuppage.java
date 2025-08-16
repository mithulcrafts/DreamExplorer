package com.example.dream_explorer;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class signuppage extends AppCompatActivity {
    EditText name, dob, num, email, age;
    Button b;
    CheckBox check;
    RadioGroup radgrp;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signuppage);

        name = findViewById(R.id.Name);
        dob = findViewById(R.id.Dob);
        num = findViewById(R.id.MBnum);
        email = findViewById(R.id.EmailAddress);
        age = findViewById(R.id.age);
        b = findViewById(R.id.button);
        check = findViewById(R.id.checkBox);
        radgrp = findViewById(R.id.radiogroup);
        result = findViewById(R.id.Display);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String Name = name.getText().toString().trim();
                String Dob = dob.getText().toString().trim();
                String Num = num.getText().toString().trim();
                String Mail = email.getText().toString().trim();
                String Age = age.getText().toString().trim();
                boolean termsAccepted = check.isChecked();
                int selectedGenderId = radgrp.getCheckedRadioButtonId();

                if (Name.isEmpty() || Dob.isEmpty() || Num.isEmpty() || Mail.isEmpty() || Age.isEmpty() || selectedGenderId == -1 || !termsAccepted) {
                    Toast.makeText(signuppage.this, "Fill all the fields", Toast.LENGTH_SHORT).show();
                } else {
                    RadioButton selectedGender = findViewById(selectedGenderId);
                    String gender = selectedGender.getText().toString();

                    // Optionally show the entered info
                    result.setText("Registered:\n" + Name + ", " + Dob + ", " + Num + ", " + Mail + ", " + Age + ", " + gender);

                    // Proceed to login page
                    Intent intent = new Intent(signuppage.this, login_page2.class);
                    startActivity(intent);
                }
            }
        });
    }
}
