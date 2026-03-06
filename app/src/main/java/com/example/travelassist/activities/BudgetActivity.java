package com.example.travelassist.activities;

import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.travelassist.R;
import com.example.travelassist.database.BudgetDatabaseHelper;

public class BudgetActivity extends AppCompatActivity {

    BudgetDatabaseHelper db;

    TextView foodTotal, lifeTotal, personalTotal, travelTotal, stayTotal;
    EditText inputAmount;
    Spinner spinnerCategory;
    Button btnAddExpense;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_budget);

        db = new BudgetDatabaseHelper(this);

        foodTotal = findViewById(R.id.foodTotal);
        lifeTotal = findViewById(R.id.lifeTotal);
        personalTotal = findViewById(R.id.personalTotal);
        travelTotal = findViewById(R.id.travelTotal);
        stayTotal = findViewById(R.id.stayTotal);

        inputAmount = findViewById(R.id.inputAmount);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnAddExpense = findViewById(R.id.btnAddExpense);

        setupSpinner();
        loadTotals();

        btnAddExpense.setOnClickListener(v -> addExpense());
    }

    private void setupSpinner() {

        String[] categories = {"Food","Lifestyle","Personal","Travel","Stay"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                categories
        );

        spinnerCategory.setAdapter(adapter);
    }

    private void loadTotals() {

        foodTotal.setText("₹ " + db.getAmount("Food"));
        lifeTotal.setText("₹ " + db.getAmount("Lifestyle"));
        personalTotal.setText("₹ " + db.getAmount("Personal"));
        travelTotal.setText("₹ " + db.getAmount("Travel"));
        stayTotal.setText("₹ " + db.getAmount("Stay"));
    }

    private void addExpense() {

        String category = spinnerCategory.getSelectedItem().toString();
        String amountStr = inputAmount.getText().toString();

        if(amountStr.isEmpty()){
            Toast.makeText(this,"Enter Amount",Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(amountStr);

        db.addExpense(category, amount);

        loadTotals();

        inputAmount.setText("");

        Toast.makeText(this,"Expense Added",Toast.LENGTH_SHORT).show();
    }
}
