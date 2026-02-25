package com.example.unitconverter;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerCategory, spinnerUnit;
    private EditText editTextValue;
    private Button buttonConvert;
    private TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerCategory = findViewById(R.id.spinnerCategory);
        spinnerUnit = findViewById(R.id.spinnerUnit);
        editTextValue = findViewById(R.id.editTextValue);
        buttonConvert = findViewById(R.id.buttonConvert);
        textViewResult = findViewById(R.id.textViewResult);

        spinnerCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateUnitSpinner(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        buttonConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performConversion();
            }
        });
    }

    private void updateUnitSpinner(int categoryPosition) {
        int arrayResId;
        switch (categoryPosition) {
            case 0: // Length
                arrayResId = R.array.length_units;
                break;
            case 1: // Weight
                arrayResId = R.array.weight_units;
                break;
            case 2: // Temperature
                arrayResId = R.array.temp_units;
                break;
            default:
                arrayResId = R.array.length_units;
        }

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                arrayResId, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerUnit.setAdapter(adapter);
    }

    private void performConversion() {
        String input = editTextValue.getText().toString();
        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter a value", Toast.LENGTH_SHORT).show();
            return;
        }

        double val;
        try {
            val = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number", Toast.LENGTH_SHORT).show();
            return;
        }

        int categoryPos = spinnerCategory.getSelectedItemPosition();
        int unitPos = spinnerUnit.getSelectedItemPosition();
        double result = 0;
        String resultText = "";

        if (categoryPos == 0) { // Length
            if (unitPos == 0) { // M to KM
                result = val / 1000;
                resultText = val + " m = " + result + " km";
            } else if (unitPos == 1) { // KM to M
                result = val * 1000;
                resultText = val + " km = " + result + " m";
            } else if (unitPos == 2) { // CM to M
                result = val / 100;
                resultText = val + " cm = " + result + " m";
            }
        } else if (categoryPos == 1) { // Weight
            if (unitPos == 0) { // KG to G
                result = val * 1000;
                resultText = val + " kg = " + result + " g";
            } else if (unitPos == 1) { // G to KG
                result = val / 1000;
                resultText = val + " g = " + result + " kg";
            } else if (unitPos == 2) { // KG to LB
                result = val * 2.20462;
                resultText = String.format("%.2f kg = %.2f lbs", val, result);
            }
        } else if (categoryPos == 2) { // Temp
            if (unitPos == 0) { // C to F
                result = (val * 9 / 5) + 32;
                resultText = String.format("%.2f °C = %.2f °F", val, result);
            } else if (unitPos == 1) { // F to C
                result = (val - 32) * 5 / 9;
                resultText = String.format("%.2f °F = %.2f °C", val, result);
            }
        }

        textViewResult.setText(resultText);
    }
}
