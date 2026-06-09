package com.example.inkstudio;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

public class CadastroActivity extends AppCompatActivity {

    EditText etNome;
    EditText etCpf;
    EditText etTelefone;
    EditText etEmailCadastro;
    EditText etSenhaCadastro;
    EditText etConfirmarSenha;

    Button btnCadastrar;
    Button btnVoltar;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);
        dbHelper = new DatabaseHelper(this);

        etNome = findViewById(R.id.etNome);
        etCpf = findViewById(R.id.etCpf);
        etTelefone = findViewById(R.id.etTelefone);
        etEmailCadastro = findViewById(R.id.etEmailCadastro);
        etSenhaCadastro = findViewById(R.id.etSenhaCadastro);
        etConfirmarSenha = findViewById(R.id.etConfirmarSenha);

        btnVoltar =
                findViewById(R.id.btnVoltar);

        btnCadastrar = findViewById(R.id.btnCadastrar);

        btnCadastrar.setOnClickListener(v -> {

            String nome = etNome.getText().toString();
            String cpf = etCpf.getText().toString();
            String telefone = etTelefone.getText().toString();
            String email = etEmailCadastro.getText().toString();
            String senha = etSenhaCadastro.getText().toString();
            String confirmar = etConfirmarSenha.getText().toString();

            if(nome.isEmpty() ||
                    cpf.isEmpty() ||
                    telefone.isEmpty() ||
                    email.isEmpty() ||
                    senha.isEmpty()){

                Toast.makeText(
                        CadastroActivity.this,
                        "Preencha todos os campos",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if(!senha.equals(confirmar)){

                Toast.makeText(
                        CadastroActivity.this,
                        "As senhas não coincidem",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            SQLiteDatabase db =
                    dbHelper.getWritableDatabase();

            ContentValues values =
                    new ContentValues();

            values.put("nome", nome);
            values.put("cpf", cpf);
            values.put("telefone", telefone);
            values.put("email", email);
            values.put("senha", senha);

            long resultado =
                    db.insert(
                            "usuario",
                            null,
                            values
                    );

            if(resultado == -1){

                Toast.makeText(
                        CadastroActivity.this,
                        "CPF ou Email já cadastrado",
                        Toast.LENGTH_SHORT
                ).show();

            }else{

                Toast.makeText(
                        CadastroActivity.this,
                        "Cadastro realizado com sucesso",
                        Toast.LENGTH_SHORT
                ).show();

                finish();

            }

        });

        btnVoltar.setOnClickListener(v -> {

            finish();

        });

    }
}