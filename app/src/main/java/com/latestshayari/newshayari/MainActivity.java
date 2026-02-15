package com.latestshayari.newshayari;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextFuelLiters, editTextMileage;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textCarRangeLeftResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextFuelLiters = findViewById(R.id.editTextFuelLiters);
        editTextMileage = findViewById(R.id.editTextMileage);
        btnCalculate = findViewById(R.id.btnCalculateCarRangeLeft);
        btnCopy = findViewById(R.id.btnCopyCarRangeLeft);
        btnShare = findViewById(R.id.btnShareCarRangeLeft);
        btnReset = findViewById(R.id.btnResetCarRangeLeft);
        resultCard = findViewById(R.id.resultCardCarRangeLeft);
        textCarRangeLeftResult = findViewById(R.id.textCarRangeLeftResult);

        resultCard.setVisibility(View.VISIBLE);
        textCarRangeLeftResult.setText("Remaining distance will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCarRangeLeft();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateCarRangeLeft() {
        String fuelStr = editTextFuelLiters.getText().toString().trim();
        String mileageStr = editTextMileage.getText().toString().trim();

        if (fuelStr.isEmpty() || mileageStr.isEmpty()) {
            Toast.makeText(this, "Enter fuel and mileage.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double liters = Double.parseDouble(fuelStr);
            double mileage = Double.parseDouble(mileageStr);

            if (liters < 0 || mileage <= 0) {
                resultText = "Fuel must be ≥ 0 and mileage > 0.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                double range = liters * mileage;
                resultText = "Remaining Distance: " + String.format("%.2f", range) + " km";
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textCarRangeLeftResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textCarRangeLeftResult.setText("Remaining distance will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("CarRangeLeft Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextFuelLiters.setText("");
        editTextMileage.setText("");
        resultText = "";
        textCarRangeLeftResult.setText("Remaining distance will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}