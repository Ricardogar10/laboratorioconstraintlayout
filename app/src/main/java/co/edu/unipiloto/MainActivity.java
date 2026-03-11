package co.edu.unipiloto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnEjercicio1, btnEjercicio2, btnEjercicio3, btnEjercicio4;
    private Button btnCorreo, btnCombustible;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnEjercicio1 = findViewById(R.id.btnEjercicio1);
        btnEjercicio2 = findViewById(R.id.btnEjercicio2);
        btnEjercicio3 = findViewById(R.id.btnEjercicio3);
        btnEjercicio4 = findViewById(R.id.btnEjercicio4);
        btnCorreo = findViewById(R.id.btnCorreo);
        btnCombustible = findViewById(R.id.btnCombustible);

        btnEjercicio1.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Ejercicioactivity.class);
            startActivity(intent);
        });

        btnEjercicio2.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Ejercicioactivity2.class);
            startActivity(intent);
        });

        btnEjercicio3.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Ejercicioactivity3.class);
            startActivity(intent);
        });

        btnEjercicio4.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Ejercicioactivity4.class);
            startActivity(intent);
        });

        btnCorreo.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CorreoActivity.class);
            startActivity(intent);
        });

        btnCombustible.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CombustibleActivity.class);
            startActivity(intent);
        });
    }
}