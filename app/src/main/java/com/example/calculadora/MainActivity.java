package com.example.calculadora;

import android.media.VolumeShaper;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {


    EditText edtCaja1, edtCaja2;
    TextView txtResultado;
    AppCompatButton btnCalcular;
    Spinner operacionespiner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        operacionespiner = findViewById(R.id.operacionesspiner);
        edtCaja1 = findViewById(R.id.edtCaja1);
        edtCaja2 = findViewById(R.id.edtCaja2);
        txtResultado = findViewById(R.id.txtResultado);
        btnCalcular = findViewById(R.id.btnCalcular);

        String[] operaciones ={ "+", "-", "*", "/"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, operaciones);
        operacionespiner.setAdapter(adapter);


        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String val1 = edtCaja1.getText().toString();
                String val2 = edtCaja2.getText().toString();

                if (val1.isEmpty() && val2.isEmpty()){
                    Toast.makeText(MainActivity.this,"Por favor digita todos los campos.", Toast.LENGTH_LONG);
                }else {
                    try {
                        double num1 = Double.parseDouble(val1);
                        double num2 = Double.parseDouble(val2);
                        String operacion = operacionespiner.getSelectedItem().toString();
                        double resultado = 0;

                        switch (operacion) {
                            case "+":
                                resultado = num1 + num2;
                                break;
                            case "-":
                                resultado = num1 - num2;
                                break;
                            case "*":
                                resultado = num1 * num2;
                                break;
                            case "/":
                                if (num2 != 0) {
                                    resultado = num1 / num2;
                                } else {
                                    txtResultado.setText("Error: división por cero");
                                    return;
                                }
                                break;
                        }

                        txtResultado.setText(""+resultado);

                    } catch (NumberFormatException e) {
                        Toast.makeText(MainActivity.this, "Entrada inválida. Usa solo números.", Toast.LENGTH_LONG).show();
                    }
                }

            }
        });


    }
}