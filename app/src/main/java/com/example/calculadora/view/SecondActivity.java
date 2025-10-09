package com.example.calculadora.view;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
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

    private controlador loginController; // Cambiado de 'loginModel' a 'loginController' para mayor claridad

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

        loginController = new controlador();

        EditText userNameEditText = findViewById(R.id.userName);
        EditText passwordEditText = findViewById(R.id.TextPassword);
        Button startButton = findViewById(R.id.start);

        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String usuario = userNameEditText.getText().toString().trim();
                String password = passwordEditText.getText().toString().trim();


                if (usuario.isEmpty()) {
                    Toast.makeText(SecondActivity.this, "rellena los campos perro", Toast.LENGTH_SHORT).show();
                    userNameEditText.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
                    return;
                } else {
                    userNameEditText.setBackgroundTintList(ColorStateList.valueOf(Color.GREEN));
                }

                if (password.isEmpty()) {
                    Toast.makeText(SecondActivity.this, "rellena los campos perro", Toast.LENGTH_SHORT).show();
                    passwordEditText.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
                    return;
                } else {
                    passwordEditText.setBackgroundTintList(ColorStateList.valueOf(Color.GREEN));
                }

                if (!isAlphanumeric(usuario)) {
                    Toast.makeText(SecondActivity.this, "El usuario solo puede contener letras y números", Toast.LENGTH_SHORT).show();
                    userNameEditText.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
                    return;
                }
                if (!isAlphanumeric(password)) {
                    Toast.makeText(SecondActivity.this, "La contra solo puede contener letras y números", Toast.LENGTH_SHORT).show();
                    passwordEditText.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
                    return;
                }

                if (password.length() < 4 || password.length() > 10) {
                    Toast.makeText(SecondActivity.this, "La contra debe tener entre 4 y 10 caracteres", Toast.LENGTH_SHORT).show();
                    passwordEditText.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
                    return;
                }


                Test(usuario, password);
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

    /**
     * Encripta la contraseña, muestra los Toasts de bienvenida y envía los datos
     * a la TercerActivity.
     * @param user El nombre de usuario.
     * @param pass La contraseña sin encriptar.
     */
    void Test(String user, String pass) {
        int claveCesar = 3;
        String passwordEncriptada = loginController.encriptarCesar(pass, claveCesar);

        Toast.makeText(SecondActivity.this, "¡Bienvenido " + user + "!", Toast.LENGTH_SHORT).show();
        Toast.makeText(SecondActivity.this, "Pass encriptada: " + passwordEncriptada, Toast.LENGTH_LONG).show();

        Bundle data = new Bundle();
        data.putString("userName", user);
        data.putString("password", passwordEncriptada);

        Intent intent = new Intent(SecondActivity.this, TercerActivity.class);
        intent.putExtras(data);
        startActivity(intent);
    }
}

