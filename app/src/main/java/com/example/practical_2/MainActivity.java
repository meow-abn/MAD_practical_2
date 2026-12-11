package com.example.practical_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import androidx.core.view.WindowCompat;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        EditText n1 =  findViewById(R.id.num1);
        EditText n2 = findViewById(R.id.num2);
        Button b1 = findViewById(R.id.Add);
        Button b2 = findViewById(R.id.Sub);
        Button b3 = findViewById(R.id.Mul);
        Button b4 = findViewById(R.id.Div);
        TextView output = findViewById(R.id.output);

        b1.setOnClickListener(view -> {
            double a = Double.parseDouble(n1.getText().toString());
            double b = Double.parseDouble(n2.getText().toString());
            double sum = a + b;
            String s = Double.toString(sum);
            output.setText(s);
        });

        b2.setOnClickListener(view -> {
            double c = Double.parseDouble(n1.getText().toString());
            double d = Double.parseDouble(n2.getText().toString());
            double sub = c - d;
            String z = Double.toString(sub);
            output.setText(z);

        });
        b3.setOnClickListener(view -> {
            double e = Double.parseDouble(n1.getText().toString());
            double f = Double.parseDouble(n2.getText().toString());
            double mul = e * f;
            String z = Double.toString(mul);
            output.setText(z);
        });

        b4.setOnClickListener(view -> {
            double g = Double.parseDouble(n1.getText().toString());
            double h = Double.parseDouble(n2.getText().toString());
            double div = g * h;
            String z = Double.toString(div);
            output.setText(z);
        });

    }

}