package com.ahmedalslwi.a03admob;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

public class MainActivity extends AppCompatActivity {

    private EditText inputValue, inputTotal;
    private AppCompatButton btnCalculatePercent, btnResetPercenTool, btnSharePercenTool;
    private CardView resultCardPercenTool;
    private TextView textPercentResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputValue = findViewById(R.id.inputValue);
        inputTotal = findViewById(R.id.inputTotal);
        btnCalculatePercent = findViewById(R.id.btnCalculatePercent);
        btnResetPercenTool = findViewById(R.id.btnResetPercenTool);
        btnSharePercenTool = findViewById(R.id.btnSharePercenTool);
        resultCardPercenTool = findViewById(R.id.resultCardPercenTool);
        textPercentResult = findViewById(R.id.textPercentResult);

        btnCalculatePercent.setOnClickListener(v -> calculatePercent());
        btnResetPercenTool.setOnClickListener(v -> resetAll());
        btnSharePercenTool.setOnClickListener(v -> sharePercent());
    }

    private void calculatePercent() {
        String valueStr = inputValue.getText().toString().trim();
        String totalStr = inputTotal.getText().toString().trim();

        if (TextUtils.isEmpty(valueStr) || TextUtils.isEmpty(totalStr)) {
            inputValue.setError(TextUtils.isEmpty(valueStr) ? "Required" : null);
            inputTotal.setError(TextUtils.isEmpty(totalStr) ? "Required" : null);
            return;
        }

        double value = Double.parseDouble(valueStr);
        double total = Double.parseDouble(totalStr);

        if (total == 0) {
            inputTotal.setError("Total cannot be zero");
            return;
        }
        if (value < 0 || total < 0) {
            inputValue.setError(value < 0 ? "Cannot be negative" : null);
            inputTotal.setError(total < 0 ? "Cannot be negative" : null);
            return;
        }

        double percent = (value / total) * 100.0;
        String percentText = String.format("%.2f%%", percent);

        textPercentResult.setText(percentText);
        resultCardPercenTool.setVisibility(View.VISIBLE);
    }

    private void resetAll() {
        inputValue.setText("");
        inputTotal.setText("");
        resultCardPercenTool.setVisibility(View.GONE);
        textPercentResult.setText("0%");
        inputValue.setError(null);
        inputTotal.setError(null);
    }

    private void sharePercent() {
        String valueStr = inputValue.getText().toString().trim();
        String totalStr = inputTotal.getText().toString().trim();
        String percentStr = textPercentResult.getText().toString();

        String shareText = "Value: " + valueStr +
                "\nTotal: " + totalStr +
                "\nPercentage: " + percentStr;

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(shareIntent, "Share Percentage Result"));
    }
}