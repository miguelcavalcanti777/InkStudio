package com.example.inkstudio;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConsultaAgendamentoActivity
        extends AppCompatActivity {

    Button btnVoltar;

    TextView txtAgendamento;

    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_consulta_agendamento
        );

        btnVoltar =
                findViewById(R.id.btnVoltar);

        txtAgendamento =
                findViewById(
                        R.id.txtAgendamento
                );

        dbHelper =
                new DatabaseHelper(this);

        String dados =
                dbHelper.listarAgendamentos();

        if(dados.isEmpty()){

            txtAgendamento.setText(
                    "Nenhum agendamento encontrado."
            );

        }else{

            txtAgendamento.setText(
                    dados
            );

        }

        btnVoltar.setOnClickListener(v -> {

            finish();

        });

    }
}