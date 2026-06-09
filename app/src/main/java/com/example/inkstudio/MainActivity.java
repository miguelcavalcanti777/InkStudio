package com.example.inkstudio;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etEmail;
    EditText etSenha;

    Button btnEntrar;
    Button btnCadastro;

    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        etEmail = findViewById(R.id.etEmail);
        etSenha = findViewById(R.id.etSenha);

        btnEntrar = findViewById(R.id.btnEntrar);
        btnCadastro = findViewById(R.id.btnCadastro);

        btnCadastro.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            CadastroActivity.class
                    );

            startActivity(intent);

        });

        btnEntrar.setOnClickListener(v -> {

            String email =
                    etEmail.getText().toString();

            String senha =
                    etSenha.getText().toString();

            if(email.isEmpty() ||
                    senha.isEmpty()){

                Toast.makeText(
                        MainActivity.this,
                        "Preencha todos os campos",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            boolean loginValido =
                    dbHelper.validarLogin(
                            email,
                            senha
                    );

            if(loginValido){

                String nome =
                        dbHelper.buscarNomeUsuario(
                                email
                        );

                Intent intent =
                        new Intent(
                                MainActivity.this,
                                HomeActivity.class
                        );

                intent.putExtra(
                        "nomeUsuario",
                        nome
                );

                startActivity(intent);

            }else{

                Toast.makeText(
                        MainActivity.this,
                        "Usuário ou senha inválidos",
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

    }
}