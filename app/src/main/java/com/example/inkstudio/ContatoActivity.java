package com.example.inkstudio;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ContatoActivity extends AppCompatActivity {

    Button btnMensagem;
    Button btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contato);

        btnMensagem =
                findViewById(R.id.btnMensagem);

        btnVoltar =
                findViewById(R.id.btnVoltar);

        btnMensagem.setOnClickListener(v -> {

            Toast.makeText(
                    ContatoActivity.this,
                    "Mensagem enviada!",
                    Toast.LENGTH_SHORT
            ).show();

        });

        btnVoltar.setOnClickListener(v -> {

            finish();

        });

    }
}