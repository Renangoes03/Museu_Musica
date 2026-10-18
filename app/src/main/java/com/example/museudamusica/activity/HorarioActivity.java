package com.example.museudamusica.activity;

import android.os.Bundle;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.museudamusica.R;

public class HorarioActivity extends BaseActivity {

    private String horario = "09:00";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        configurarStatusBar();
        setContentView(R.layout.activity_horario);

        configurarCabecalho(findViewById(android.R.id.content), "Escolha o horário", DataActivity.class);

        LinearLayout lista = findViewById(R.id.listaHorarios);
        String[] horarios = {"09:00", "10:00", "11:00", "14:00", "15:00", "16:00"};

        for (String h : horarios) {
            View item = criarHorario(h);
            lista.addView(item);
        }

        Button continuar = findViewById(R.id.btnContinuar);
        continuar.setOnClickListener(v -> {
            DadosAgendamento.horario = horario;
            abrir(DadosGrupoActivity.class);
        });
    }

    private View criarHorario(String h) {
        TextView texto = new TextView(this);
        texto.setText(h);
        texto.setTextSize(16);
        texto.setTextColor(Color.rgb(30, 30, 30));
        texto.setGravity(android.view.Gravity.CENTER_VERTICAL);
        texto.setPadding(18, 0, 18, 0);
        texto.setBackgroundResource(h.equals(horario) ? R.drawable.bg_button_dark : R.drawable.bg_card);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 58);
        params.setMargins(0, 5, 0, 5);
        texto.setLayoutParams(params);

        texto.setOnClickListener(v -> {
            horario = h;
            for (int i = 0; i < ((LinearLayout) texto.getParent()).getChildCount(); i++) {
                View child = ((LinearLayout) texto.getParent()).getChildAt(i);
                child.setBackgroundResource(R.drawable.bg_card);
            }
            texto.setBackgroundResource(R.drawable.bg_selected);
        });

        return texto;
    }
}
