package com.example.travelassist.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.travelassist.R;

public class DashboardActivity extends AppCompatActivity {

    ImageView logo, trip, budget, calc, editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Find Views
        logo = findViewById(R.id.logoIcon);
        trip = findViewById(R.id.iconTrip);
        budget = findViewById(R.id.iconBudget);
        calc = findViewById(R.id.iconCalc);
        editor = findViewById(R.id.iconEditor);

        // ================= ICON LOAD =================

        Glide.with(this)
                .load("https://cdn-icons-png.flaticon.com/512/684/684908.png")
                .into(logo);

        Glide.with(this)
                .load("https://static.thenounproject.com/png/flight-icon-102798-512.png")
                .into(trip);

        Glide.with(this)
                .load("https://cdn-icons-png.flaticon.com/512/2331/2331970.png")
                .into(budget);

        Glide.with(this)
                .load("https://cdn-icons-png.flaticon.com/512/2921/2921222.png")
                .into(calc);

        Glide.with(this)
                .load("https://cdn-icons-png.flaticon.com/512/1828/1828911.png")
                .into(editor);

        // ================= CLICK EVENTS =================

        // ⭐ TRIP PLANNER CLICK
        trip.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this,
                    TripPlannerActivity.class);
            startActivity(intent);
        });

        // ⭐ (Optional Future Modules)

        budget.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, BudgetActivity.class);
            startActivity(intent);
        });


        calc.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, CalculatorActivity.class);
            startActivity(intent);
        });


        editor.setOnClickListener(v -> {
            startActivity(new Intent(this, ImageEditorActivity.class));
        });

    }
}
