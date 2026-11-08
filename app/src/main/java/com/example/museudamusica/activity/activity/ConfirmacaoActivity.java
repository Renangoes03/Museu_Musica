
package com.example.museudamusica.activity.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.example.museudamusica.R;

public class ConfirmacaoActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        configurarStatusBar();
        setContentView(R.layout.activity_confirmacao);

        TextView txtMusica = findViewById(R.id.txtMusica);

        txtMusica.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ConfirmacaoActivity.this,
                    MainActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
            );

            startActivity(intent);
        });

        configurarCabecalho(
                findViewById(android.R.id.content),
                "Confirmação",
                DadosGrupoActivity.class
        );

        ((TextView) findViewById(R.id.txtTipo))
                .setText(DadosAgendamento.tipoVisita);

        ((TextView) findViewById(R.id.txtData))
                .setText(DadosAgendamento.data);

        ((TextView) findViewById(R.id.txtHorario))
                .setText(DadosAgendamento.horario);

        ((TextView) findViewById(R.id.txtGrupo))
                .setText(
                        DadosAgendamento.quantidade
                                + " visitantes (máx. 30)"
                );

        ((TextView) findViewById(R.id.txtResponsavel))
                .setText(DadosAgendamento.nome);

        ((TextView) findViewById(R.id.txtEmail))
                .setText(DadosAgendamento.email);

        Button confirmar = findViewById(R.id.btnConfirmar);

        confirmar.setOnClickListener(v -> confirmarAgendamento());
    }

    private void confirmarAgendamento() {

        // Gera o código do agendamento.
        DadosAgendamento.codigo = "#MUS20260915";

        // Abre a tela de login ou cadastro.
        Intent intent = new Intent(
                ConfirmacaoActivity.this,
                LoginActivity.class
        );

        intent.putExtra(
                "origem",
                "agendamento_confirmado"
        );

        startActivity(intent);
        finish();
    }
}
//Foi alterado aqui