package com.example.museudamusica.activity.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.example.museudamusica.R;

public class MinhasVisitasActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        configurarStatusBar();
        setContentView(R.layout.activity_minhas_visitas);

        configurarCabecalho(findViewById(android.R.id.content), "Minhas visitas", MainActivity.class);

        ((TextView) findViewById(R.id.txtVisitaData)).setText(
                DadosAgendamento.data + " • " + DadosAgendamento.horario);
        ((TextView) findViewById(R.id.txtVisitaTipo)).setText(
                DadosAgendamento.tipoVisita);
        ((TextView) findViewById(R.id.txtVisitaGrupo)).setText(
                "Grupo de " + DadosAgendamento.quantidade + " visitantes");
        ((TextView) findViewById(R.id.txtVisitaResponsavel)).setText(
                "Responsável: " + DadosAgendamento.nome);

        Button detalhes = findViewById(R.id.btnDetalhes);
        Button ingresso = findViewById(R.id.btnIngresso);

        detalhes.setOnClickListener(v -> abrir(AgendamentoRealizadoActivity.class));
        ingresso.setOnClickListener(v -> abrir(AgendamentoRealizadoActivity.class));
    }
}
