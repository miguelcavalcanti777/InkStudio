package com.example.inkstudio;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AgendamentoActivity extends AppCompatActivity {

    // Componentes da tela
    RadioGroup rgEstilo;

    EditText etData;
    EditText etHorario;
    EditText etDescricao;

    Button btnImagem;
    Button btnConfirmar;
    Button btnVoltar;

    ImageView imgTattoo;

    // Banco de dados
    DatabaseHelper dbHelper;

    // Controle da imagem selecionada
    private static final int PICK_IMAGE = 1;
    private Uri imagemSelecionada;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agendamento);

        // Inicializa banco
        dbHelper = new DatabaseHelper(this);

        // RadioGroup
        rgEstilo = findViewById(R.id.rgEstilo);

        // EditTexts
        etData = findViewById(R.id.etData);
        etHorario = findViewById(R.id.etHorario);
        etDescricao = findViewById(R.id.etDescricao);

        // Botões
        btnImagem = findViewById(R.id.btnImagem);
        btnConfirmar = findViewById(R.id.btnConfirmar);
        btnVoltar = findViewById(R.id.btnVoltar);

        // ImageView
        imgTattoo = findViewById(R.id.imgTattoo);

        /*
         * BOTÃO ANEXAR IMAGEM
         */
        btnImagem.setOnClickListener(v -> {

            Intent intent =
                    new Intent(Intent.ACTION_PICK);

            intent.setType("image/*");

            startActivityForResult(
                    intent,
                    PICK_IMAGE
            );

        });

        /*
         * BOTÃO CONFIRMAR AGENDAMENTO
         */
        btnConfirmar.setOnClickListener(v -> {

            int selecionado =
                    rgEstilo.getCheckedRadioButtonId();

            if (selecionado == -1) {

                Toast.makeText(
                        AgendamentoActivity.this,
                        "Escolha um estilo de tatuagem.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            String data =
                    etData.getText()
                            .toString()
                            .trim();

            String horario =
                    etHorario.getText()
                            .toString()
                            .trim();

            String descricao =
                    etDescricao.getText()
                            .toString()
                            .trim();

            if (data.isEmpty()
                    || horario.isEmpty()
                    || descricao.isEmpty()) {

                Toast.makeText(
                        AgendamentoActivity.this,
                        "Preencha todos os campos.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            RadioButton radioSelecionado =
                    findViewById(selecionado);

            String estilo =
                    radioSelecionado.getText()
                            .toString();

            // Verifica se o horário já existe
            if (dbHelper.horarioExiste(horario)) {

                Toast.makeText(
                        AgendamentoActivity.this,
                        "Horário já reservado.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Salva agendamento
            boolean salvou =
                    dbHelper.salvarAgendamento(
                            data,
                            horario,
                            estilo,
                            descricao
                    );

            if (salvou) {

                Toast.makeText(
                        AgendamentoActivity.this,
                        "Agendamento realizado com sucesso!",
                        Toast.LENGTH_LONG
                ).show();

                finish();

            } else {

                Toast.makeText(
                        AgendamentoActivity.this,
                        "Erro ao salvar agendamento.",
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

        /*
         * BOTÃO VOLTAR
         */
        btnVoltar.setOnClickListener(v -> finish());

    }

    /*
     * RETORNO DA GALERIA
     */
    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data) {

        super.onActivityResult(
                requestCode,
                resultCode,
                data
        );

        if (requestCode == PICK_IMAGE
                && resultCode == RESULT_OK
                && data != null) {

            imagemSelecionada =
                    data.getData();

            imgTattoo.setImageURI(
                    imagemSelecionada
            );

            Toast.makeText(
                    this,
                    "Imagem anexada com sucesso!",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}