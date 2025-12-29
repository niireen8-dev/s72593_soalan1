package com.example.s72593_soalan1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etBillAmount = findViewById(R.id.etBillAmount);
        RadioGroup rgTipPercent = findViewById(R.id.rgTipPercent);
        Button btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String billText = etBillAmount.getText().toString();

                // 1. Validate input: Bill amount must not be empty
                if (billText.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Bill amount must not be empty", Toast.LENGTH_SHORT).show();
                    return;
                }

                double billAmount;
                try {
                    billAmount = Double.parseDouble(billText);
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Invalid bill amount", Toast.LENGTH_SHORT).show();
                    return;
                }


                if (billAmount <= 0) {
                    Toast.makeText(MainActivity.this, "Bill amount must be greater than 0", Toast.LENGTH_SHORT).show();
                    return;
                }

                int selectedId = rgTipPercent.getCheckedRadioButtonId();
                if (selectedId == -1) {
                    Toast.makeText(MainActivity.this, "A tip percentage must be selected", Toast.LENGTH_SHORT).show();
                    return;
                }


                RadioButton selectedRadioButton = findViewById(selectedId);
                String percentageText = selectedRadioButton.getText().toString(); // e.g., "5%"
                double percentage = Double.parseDouble(percentageText.replace("%", ""));
                double tip = billAmount * (percentage / 100);


                String message = String.format("Tip Amount: RM%.2f", tip);
                Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show();
            }
        });
    }
}
