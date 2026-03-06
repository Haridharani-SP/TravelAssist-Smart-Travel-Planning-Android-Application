package com.example.travelassist.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.travelassist.R;

public class CalculatorActivity extends AppCompatActivity {

    TextView display;

    String currentInput = "";
    String operator = "";
    double firstNumber = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        display = findViewById(R.id.calculatorDisplay);
    }

    // Number Click
    public void onNumberClick(View view) {
        Button btn = (Button) view;
        currentInput += btn.getText().toString();
        display.setText(currentInput);
    }

    // Operator Click
    public void onOperatorClick(View view) {
        Button btn = (Button) view;

        if (!currentInput.isEmpty()) {
            firstNumber = Double.parseDouble(currentInput);
            operator = btn.getText().toString();
            currentInput = "";
        }
    }

    // Equals Click
    public void onEqualsClick(View view) {

        if (currentInput.isEmpty()) return;

        double secondNumber = Double.parseDouble(currentInput);
        double result = 0;

        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;

            case "-":
                result = firstNumber - secondNumber;
                break;

            case "*":
                result = firstNumber * secondNumber;
                break;

            case "/":
                if (secondNumber != 0)
                    result = firstNumber / secondNumber;
                else {
                    display.setText("Error");
                    return;
                }
                break;
        }

        display.setText(String.valueOf(result));
        currentInput = String.valueOf(result);
    }

    // Clear Button
    public void onClearClick(View view) {
        currentInput = "";
        operator = "";
        firstNumber = 0;
        display.setText("0");
    }
}
