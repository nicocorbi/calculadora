package com.example.calculadora.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.calculadora.R;
import com.example.calculadora.controller.controlador;

public class SecondActivity extends AppCompatActivity {


    private controlador loginModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        loginModel = new controlador();

        EditText userNameEditText = findViewById(R.id.userName);
        EditText passwordEditText = findViewById(R.id.TextPassword);
        Button startButton = findViewById(R.id.start);

        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String usuario = userNameEditText.getText().toString().trim();
                String password = passwordEditText.getText().toString().trim();

                if (usuario.isEmpty() || password.isEmpty()) {
                    Toast.makeText(SecondActivity.this, " rellena los campos perro", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!isAlphanumeric(usuario) || !isAlphanumeric(password)) {
                    Toast.makeText(SecondActivity.this, "El usuario y la contra solo pueden contener letras y números", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (password.length() < 4 || password.length() > 10) {
                    Toast.makeText(SecondActivity.this, "La contra debe tener entre 4 y 10 caracteres", Toast.LENGTH_SHORT).show();
                    return;
                }
                int claveCesar = 3;

                String passwordEncriptada = loginModel.encriptarCesar(password, claveCesar);



                Toast.makeText(SecondActivity.this, "¡Bienvenido " + usuario + "!", Toast.LENGTH_SHORT).show();

                Toast.makeText(SecondActivity.this, "Pass encriptada: " + passwordEncriptada, Toast.LENGTH_LONG).show();

                Bundle data = new Bundle();
                data.putString("userName", usuario);

                data.putString("password", passwordEncriptada);

                Intent intent = new Intent(SecondActivity.this, TercerActivity.class);
                intent.putExtras(data);
                startActivity(intent);
            }

            private boolean isAlphanumeric(String texto) {

                for (char c : texto.toCharArray()) {
                    if (!Character.isLetterOrDigit(c)) {
                        return false;
                    }
                }
                return true;
            }
        });
    }
}


// que el login que tenemos creado solo acepte letras y numeros. nada de simbolos ni caracteres extraños o emojis
        // la contraseña debe contener entre 4 y 10 caracteres.
        // la contraseña debe ser encriptada en la clase modelo con un cifrado a elegir por el desarrollador(Cesar, asscii...)
        // de forma automatica(esto se debe hacer en el controlador)
        // A.toChartArray

// cambiar modelo a controlador
// no instanciar el "modelo"(login)
