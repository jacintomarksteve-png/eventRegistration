package com.name.eventregistration;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.name.eventregistration.R;

public class MainActivity extends AppCompatActivity {

    private EditText etEmail;
    private Button btnRegister;
    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEmail = findViewById(R.id.etEmail);
        btnRegister = findViewById(R.id.btnRegister);
        tvStatus = findViewById(R.id.tvStatus);

        btnRegister.setOnClickListener(v -> {

            String email = etEmail.getText().toString().trim();

            if (email.isEmpty()) {
                tvStatus.setText("Please enter an email address.");
                tvStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            }
            else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                tvStatus.setText("Invalid email format.");
                tvStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            }
            else {
                tvStatus.setText("Registration successful for: " + email);
                tvStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
            }
        });
    }
}