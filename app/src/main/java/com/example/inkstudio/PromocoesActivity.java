package com.example.inkstudio;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PromocoesActivity extends AppCompatActivity {

    Button btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_promocoes);

        btnVoltar =
                findViewById(R.id.btnVoltar);
        btnVoltar.setOnClickListener(v -> {

            finish();

        });
    }
}