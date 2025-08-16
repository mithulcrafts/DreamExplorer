package com.example.dream_explorer;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Toast;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;
public class login_page2 extends AppCompatActivity {
TextView t1,t2,signup;
Button sign;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_page2);
        t1 = findViewById(R.id.id);
        t2 = findViewById(R.id.password);
        sign = findViewById(R.id.signinbutton);
        signup = findViewById(R.id.signupbutton);
        sign.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = t1.getText().toString(), pass = t2.getText().toString();
                if (id.equals("imt@iiitm.ac.in") && pass.equals("abcd$1234")) {
                    Intent intent = new Intent(login_page2.this, Dashboard.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(login_page2.this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
                    return;
                }
            }
        });
        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(login_page2.this, signuppage.class);
                startActivity(intent);
            }
        });
    }
}