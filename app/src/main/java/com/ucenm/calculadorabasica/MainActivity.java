package com.ucenm.calculadorabasica;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText numero1, numero2;
    Button btnSumar, btnRestar, btnDividir, btnMultiplicar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        numero1 = (EditText) findViewById(R.id.numero1);
        numero2 = (EditText) findViewById(R.id.numero2);

        btnSumar = (Button) findViewById(R.id.btnSumar);
        btnRestar = (Button) findViewById(R.id.btnRestar);
        btnDividir = (Button) findViewById(R.id.btnDividir);
        btnMultiplicar = (Button) findViewById(R.id.btnMultiplicar);

        btnSumar.setOnClickListener(v -> ejecutarOperacion("sumar"));
        btnRestar.setOnClickListener(v -> ejecutarOperacion("restar"));
        btnDividir.setOnClickListener(v -> ejecutarOperacion("dividir"));
        btnMultiplicar.setOnClickListener(v -> ejecutarOperacion("multiplicar"));

        ;
    }

    private void ejecutarOperacion(String tipo) {
        if (numero1.getText().toString().isEmpty() ||
                numero2.getText().toString().isEmpty()) {
            Toast.makeText(this, "Ingrese ambos números", Toast.LENGTH_SHORT).show();
            return;
        }

        double n1 = Double.parseDouble(numero1.getText().toString());
        double n2 = Double.parseDouble(numero2.getText().toString());

        OperacionesMatematicas op = new OperacionesMatematicas(n1, n2);
        double ValorResultado = 0;

        switch (tipo) {
            case "sumar": ValorResultado = op.sumar();break;
            case "restar": ValorResultado = op.restar();break;
            case "dividir": ValorResultado = op.dividir();break;
            case "multiplicar": ValorResultado = op.multiplicar();break;

        }

        Intent intent = new Intent (this, ResultadoActivity.class);
        intent.putExtra ("resultado", ValorResultado);
        startActivity(intent);
    }

}


