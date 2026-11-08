package com.example.museudamusica.activity.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.example.museudamusica.R;

public class AgendamentoRealizadoActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        configurarStatusBar();
        setContentView(R.layout.activity_agendamento_realizado);

        configurarCabecalho(findViewById(android.R.id.content), "", ConfirmacaoActivity.class);

        ((TextView) findViewById(R.id.txtCodigo)).setText(
                "Código da reserva: " + DadosAgendamento.codigo);
        ((TextView) findViewById(R.id.txtData)).setText(
                "Data: " + DadosAgendamento.data);
        ((TextView) findViewById(R.id.txtHorario)).setText(
                "Horário: " + DadosAgendamento.horario);
        ((TextView) findViewById(R.id.txtTipo)).setText(
                "Tipo de visita: " + DadosAgendamento.tipoVisita);
        ((TextView) findViewById(R.id.txtGrupo)).setText(
                "Grupo: " + DadosAgendamento.quantidade + " visitantes");
        ((TextView) findViewById(R.id.txtResponsavel)).setText(
                "Responsável: " + DadosAgendamento.nome);
        ((TextView) findViewById(R.id.txtEmail)).setText(
                "E-mail: " + DadosAgendamento.email);

        Button ingresso = findViewById(R.id.btnIngresso);
        Button inicio = findViewById(R.id.btnInicio);

        ingresso.setOnClickListener(v -> abrir(MinhasVisitasActivity.class));
        inicio.setOnClickListener(v -> voltarTela(MainActivity.class));
    }
}
