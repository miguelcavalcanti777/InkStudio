package com.example.inkstudio;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    TextView txtBoasVindas;

    Button btnAgendar;
    Button btnPromocoes;
    Button btnContato;
    Button btnMeusAgendamentos;
    Button btnSair;
    Button btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        txtBoasVindas = findViewById(R.id.txtBoasVindas);

        btnAgendar = findViewById(R.id.btnAgendar);
        btnPromocoes = findViewById(R.id.btnPromocoes);
        btnContato = findViewById(R.id.btnContato);
        btnMeusAgendamentos = findViewById(R.id.btnMeusAgendamentos);
        btnSair = findViewById(R.id.btnSair);
        btnVoltar =
                findViewById(R.id.btnVoltar);

        String usuario =
                getIntent().getStringExtra("nomeUsuario");

        txtBoasVindas.setText(
                "Bem-vindo, " + usuario
        );

        btnAgendar.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            AgendamentoActivity.class
                    );

            startActivity(intent);

        });

        btnPromocoes.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            PromocoesActivity.class
                    );

            startActivity(intent);

        });

        btnContato.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            ContatoActivity.class
                    );

            startActivity(intent);

        });

        btnMeusAgendamentos.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            ConsultaAgendamentoActivity.class
                    );

            startActivity(intent);

        });

        btnSair.setOnClickListener(v -> {

            finish();

        });

        btnVoltar.setOnClickListener(v -> {

            finish();

        });

    }

}