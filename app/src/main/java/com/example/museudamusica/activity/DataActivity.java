package com.example.museudamusica.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.example.museudamusica.R;

public class DataActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        configurarStatusBar();
        setContentView(R.layout.activity_data);

        configurarCabecalho(findViewById(android.R.id.content), "Escolha a data", TipoVisitaActivity.class);

        TextView dia15 = findViewById(R.id.dia15);
        TextView dataSelecionada = findViewById(R.id.txtDataSelecionada);
        Button continuar = findViewById(R.id.btnContinuar);

        dataSelecionada.setText("15 de setembro de 2026");

        dia15.setOnClickListener(v -> {
            DadosAgendamento.data = "15/09/2026";
            dataSelecionada.setText("15 de setembro de 2026");
            dia15.setBackgroundResource(R.drawable.bg_selected);
        });

        continuar.setOnClickListener(v -> {
            if (DadosAgendamento.data == null) {
                DadosAgendamento.data = "15/09/2026";
            }
            abrir(HorarioActivity.class);
        });
    }
}
