package com.example.museudamusica.activity.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import com.example.museudamusica.R;

import android.content.Intent;
import android.widget.TextView;

public class TipoVisitaActivity extends BaseActivity {

    private String tipoSelecionado = "Visita guiada";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        configurarStatusBar();
        setContentView(R.layout.activity_tipo_visita);


        TextView txtMusica = findViewById(R.id.txtMusica);

        txtMusica.setOnClickListener(v -> {
            Intent intent = new Intent(
                    TipoVisitaActivity.this,
                    MainActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
            );

            startActivity(intent);
        });


        configurarCabecalho(findViewById(android.R.id.content), "Tipo de visita", MainActivity.class);

        LinearLayout opcaoExposicao = findViewById(R.id.opcaoExposicao);
        LinearLayout opcaoGuiada = findViewById(R.id.opcaoGuiada);
        LinearLayout opcaoEvento = findViewById(R.id.opcaoEvento);
        LinearLayout opcaoOutra = findViewById(R.id.opcaoOutra);
        Button continuar = findViewById(R.id.btnContinuar);

        atualizarSelecao();

        opcaoExposicao.setOnClickListener(v -> {
            tipoSelecionado = "Exposição";
            atualizarSelecao();
        });

        opcaoGuiada.setOnClickListener(v -> {
            tipoSelecionado = "Visita guiada";
            atualizarSelecao();
        });

        opcaoEvento.setOnClickListener(v -> {
            tipoSelecionado = "Evento especial";
            atualizarSelecao();
        });

        opcaoOutra.setOnClickListener(v -> {
            tipoSelecionado = "Outra";
            atualizarSelecao();
        });

        continuar.setOnClickListener(v -> {
            DadosAgendamento.tipoVisita = tipoSelecionado;
            abrir(DataActivity.class);
        });
    }

    private void atualizarSelecao() {
        findViewById(R.id.opcaoExposicao).setBackgroundResource(
                tipoSelecionado.equals("Exposição") ? R.drawable.bg_selected : R.drawable.bg_card);
        findViewById(R.id.opcaoGuiada).setBackgroundResource(
                tipoSelecionado.equals("Visita guiada") ? R.drawable.bg_selected : R.drawable.bg_card);
        findViewById(R.id.opcaoEvento).setBackgroundResource(
                tipoSelecionado.equals("Evento especial") ? R.drawable.bg_selected : R.drawable.bg_card);
        findViewById(R.id.opcaoOutra).setBackgroundResource(
                tipoSelecionado.equals("Outra") ? R.drawable.bg_selected : R.drawable.bg_card);
    }
}
