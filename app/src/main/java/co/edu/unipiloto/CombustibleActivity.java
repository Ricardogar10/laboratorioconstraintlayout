package co.edu.unipiloto;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CombustibleActivity extends AppCompatActivity {

    private EditText etEmpleado, etPlaca, etTipoCombustible, etGalones, etValor, etObservaciones;
    private Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_combustible);

        etEmpleado = findViewById(R.id.etEmpleado);
        etPlaca = findViewById(R.id.etPlaca);
        etTipoCombustible = findViewById(R.id.etTipoCombustible);
        etGalones = findViewById(R.id.etGalones);
        etValor = findViewById(R.id.etValor);
        etObservaciones = findViewById(R.id.etObservaciones);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(v -> {
            String empleado = etEmpleado.getText().toString().trim();
            String placa = etPlaca.getText().toString().trim();
            String tipo = etTipoCombustible.getText().toString().trim();
            String galones = etGalones.getText().toString().trim();
            String valor = etValor.getText().toString().trim();
            String observaciones = etObservaciones.getText().toString().trim();

            if (empleado.isEmpty() || placa.isEmpty() || tipo.isEmpty() ||
                    galones.isEmpty() || valor.isEmpty()) {
                Toast.makeText(this, "Complete los campos obligatorios", Toast.LENGTH_SHORT).show();
                return;
            }

            String resumen = "Empleado: " + empleado +
                    "\nPlaca: " + placa +
                    "\nTipo de combustible: " + tipo +
                    "\nGalones: " + galones +
                    "\nValor: " + valor +
                    "\nObservaciones: " + observaciones;

            Toast.makeText(this, "Solicitud registrada:\n" + resumen, Toast.LENGTH_LONG).show();
        });
    }
}