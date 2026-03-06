package com.example.travelassist.activities;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.travelassist.R;
import com.example.travelassist.database.DatabaseHelper;

public class RegisterActivity extends AppCompatActivity {

    EditText name, email, password, phone;
    Button registerBtn;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Back button in top bar
        if(getSupportActionBar()!=null){
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        db = new DatabaseHelper(this);

        // ✅ MATCHING XML IDS
        name = findViewById(R.id.regFullname);
        email = findViewById(R.id.regEmail);
        password = findViewById(R.id.regPassword);
        phone = findViewById(R.id.regPhone);
        registerBtn = findViewById(R.id.regButton);

        registerBtn.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {

        String nm = name.getText().toString().trim();
        String em = email.getText().toString().trim();
        String pw = password.getText().toString().trim();
        String ph = phone.getText().toString().trim();

        // ✅ Validation
        if(nm.isEmpty()){
            name.setError("Enter Name");
            return;
        }

        if(!Patterns.EMAIL_ADDRESS.matcher(em).matches()){
            email.setError("Enter valid Email");
            return;
        }

        if(pw.length() < 4){
            password.setError("Password min 4 chars");
            return;
        }

        if(ph.length() < 10){
            phone.setError("Enter valid phone");
            return;
        }

        // ✅ Insert into DB
        boolean inserted = db.insertUser(nm, em, pw, ph);

        if(inserted){
            Toast.makeText(this,"Registration Successful",Toast.LENGTH_LONG).show();
            finish();
        }else{
            Toast.makeText(this,"User already exists",Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
