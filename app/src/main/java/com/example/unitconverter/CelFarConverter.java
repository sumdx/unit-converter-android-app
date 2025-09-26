package com.example.unitconverter;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CelFarConverter extends AppCompatActivity {

    Button btnReset, btnConvert;
    EditText valueFrom, valueTo, value;
    TextView tvResult;
    ImageView iSwap,iArrow, iques;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cel_far_converter);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



//       All the variables
        btnConvert = findViewById(R.id.btnConvert);
        btnReset = findViewById(R.id.btnReset);
        valueFrom = findViewById(R.id.etFrom);
        valueTo = findViewById(R.id.etTo);
        value = findViewById(R.id.etValue);
        tvResult = findViewById(R.id.tvResult);
        iSwap = findViewById(R.id.iSwap);
        iArrow= findViewById(R.id.iArrow);
        iques = findViewById(R.id.iques);

        valueFrom.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                    if(valueFrom.getText().toString().toLowerCase().equals("fahrenheit")){
                        iArrow.setVisibility(0);
                        iques.setVisibility(8);
                        iArrow.setRotation(180);
                    } else if (valueFrom.getText().toString().toLowerCase().equals("celcius")) {
                        iArrow.setVisibility(0);
                        iques.setVisibility(8);
                        iArrow.setRotation(0);
                    }else {
                        iques.setVisibility(0);
                        iArrow.setVisibility(8);
                    }
            }
        });

        iSwap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String temp = valueTo.getText().toString();
                valueTo.setText(valueFrom.getText().toString());
                valueFrom.setText(temp);
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                valueFrom.setText("");
                valueTo.setText("");
                value.setText("");
            }
        });
        
        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String valueFromString = valueFrom.getText().toString().toLowerCase();
                String valueToString = valueTo.getText().toString().toLowerCase();
               
                
                if(valueFromString.equals("celcius")&& valueToString.equals("fahrenheit")){

                    int valueString = Integer.parseInt(value.getText().toString());
                    double convertedFahrenheit= (double) (valueString * 9 / 5) + 32;
                    tvResult.setText(String.format("%.1f", convertedFahrenheit) + getString(R.string.fahrenheit_unit));
                    value.setText("");
                    valueFrom.setText("");
                    valueTo.setText("");

                } else if (valueFromString.equals("fahrenheit")&& valueToString.equals("celcius")) {

                    int valueString = Integer.parseInt(value.getText().toString());
                    double convertedCelsius = (double) ((valueString - 32) * 5) / 9;
                    tvResult.setText(String.format("%.1f", convertedCelsius) + getString(R.string.celcius_unit));
                    value.setText("");
                    valueFrom.setText("");
                    valueTo.setText("");
                }else if (valueFromString.equals(valueToString)){

                    tvResult.setText("Both cant be the same !");
                    tvResult.setTextColor(ContextCompat.getColor(CelFarConverter.this,R.color.accent));
                }else {

                    tvResult.setText("Error!! Please check the input fields");
                    tvResult.setTextColor(ContextCompat.getColor(CelFarConverter.this,R.color.accent));
                }
            }
        });
    }
}