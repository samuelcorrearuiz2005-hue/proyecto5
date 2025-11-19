package com.samuelcorrea.calculadorajava;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.TextView;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button buttonSuma, buttonResta, buttonMultiplicacion, buttonDivision;
    TextView textViewTitulo, textViewValorA, textViewValorB, textViewResultado;
    EditText editTextValorA, editTextValorB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editTextValorA = findViewById(R.id.IdEdtValorA);
        editTextValorB = findViewById(R.id.IdEdtValorB);
        textViewResultado = findViewById(R.id.IdTxvResultado);

        buttonSuma = findViewById(R.id.IdBtnSuma);
        buttonResta = findViewById(R.id.IdBtnResta);
        buttonMultiplicacion = findViewById(R.id.IdBtnMultiplicacion);
        buttonDivision = findViewById(R.id.IdBtnDividir);

        buttonSuma.setOnClickListener(v -> Suma());
        buttonResta.setOnClickListener(v -> Resta());
        buttonMultiplicacion.setOnClickListener(v -> Multiplicacion());
        buttonDivision.setOnClickListener(v -> Division());
    }

    public void Suma() {
        String stringValorA = editTextValorA.getText().toString();
        String stringValorB = editTextValorB.getText().toString();
        if (stringValorA.isEmpty() || stringValorB.isEmpty()) {
            Toast.makeText(this, "Error: Campos Vacios!", Toast.LENGTH_SHORT).show();
        } else {
            double doubleValorA = Double.parseDouble(stringValorA);
            double doubleValorB = Double.parseDouble(stringValorB);
            double doubleResultado = 0;
            doubleResultado = doubleValorA + doubleValorB;
            textViewResultado.setText("=" + doubleResultado);
        }
    }

    public void Resta() {
        String stringValorA = editTextValorA.getText().toString();
        String stringValorB = editTextValorB.getText().toString();
        if (stringValorA.isEmpty() || stringValorB.isEmpty()) {
            Toast.makeText(this, "Error: Campos Vacios!", Toast.LENGTH_SHORT).show();
        } else {
            double doubleValorA = Double.parseDouble(stringValorA);
            double doubleValorB = Double.parseDouble(stringValorB);
            double doubleResultado = 0;
            doubleResultado = doubleValorA - doubleValorB;
            textViewResultado.setText("=" + doubleResultado);
        }
    }

    public void Multiplicacion() {
        String stringValorA = editTextValorA.getText().toString();
        String stringValorB = editTextValorB.getText().toString();
        if (stringValorA.isEmpty() || stringValorB.isEmpty()) {
            Toast.makeText(this, "Error: Campos Vacios!", Toast.LENGTH_SHORT).show();
        } else {
            double doubleValorA = Double.parseDouble(stringValorA);
            double doubleValorB = Double.parseDouble(stringValorB);
            double doubleResultado = 0;
            doubleResultado = doubleValorA * doubleValorB;
            textViewResultado.setText("=" + doubleResultado);
        }
    }

    public void Division() {
        String stringValorA = editTextValorA.getText().toString();
        String stringValorB = editTextValorB.getText().toString();
        if (stringValorA.isEmpty() || stringValorB.isEmpty()) {
            Toast.makeText(this, "Error: Campos Vacios!", Toast.LENGTH_SHORT).show();
        } else {
            double doubleValorA = Double.parseDouble(stringValorA);
            double doubleValorB = Double.parseDouble(stringValorB);
            if (doubleValorB == 0) {
                Toast.makeText(this, "Error: División entre cero!", Toast.LENGTH_SHORT).show();
            } else {
                double doubleResultado = 0;
                doubleResultado = doubleValorA / doubleValorB;
                textViewResultado.setText("=" + doubleResultado);
            }
        }
    }
}
