package com.example.travelassist.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.travelassist.R;
import com.example.travelassist.database.DatabaseHelper;

public class LoginActivity extends AppCompatActivity {

    EditText email, password;
    Button loginBtn;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Safe Action Bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        db = new DatabaseHelper(this);

        email = findViewById(R.id.loginEmail);
        password = findViewById(R.id.loginPassword);
        loginBtn = findViewById(R.id.loginButton);

        loginBtn.setOnClickListener(v -> loginUser());
    }

    private void loginUser() {

        String em = email.getText().toString().trim();
        String pass = password.getText().toString().trim();

        if (!Patterns.EMAIL_ADDRESS.matcher(em).matches()) {
            email.setError("Enter valid email");
            return;
        }

        if (db.checkUser(em, pass)) {

            Toast.makeText(this, "Login Successful", Toast.LENGTH_LONG).show();

            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
            startActivity(intent);
            finish();

        } else {

            Toast.makeText(this, "Wrong Credentials", Toast.LENGTH_LONG).show();

        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
