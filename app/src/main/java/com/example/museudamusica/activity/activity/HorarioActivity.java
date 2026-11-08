package com.example.museudamusica.activity.activity;

import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.museudamusica.R;

public class HorarioActivity extends BaseActivity {

    private LinearLayout listaHorarios;
    private TextView txtDataHorario;
    private Button btnContinuar;

    private String horarioSelecionado = null;

    // Horários de exemplo para o protótipo.
    private final String[] horarios = {
            "09:00",
            "10:00",
            "11:00",
            "13:00",
            "14:00",
            "15:00",
            "16:00"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        configurarStatusBar();
        setContentView(R.layout.activity_horario);

        configurarCabecalho(
                findViewById(android.R.id.content),
                "Escolha o horário",
                DataActivity.class
        );

        listaHorarios = findViewById(R.id.listaHorarios);
        txtDataHorario = findViewById(R.id.txtDataHorario);
        btnContinuar = findViewById(R.id.btnContinuar);

        // Exibe a data escolhida na tela anterior.
        if (DadosAgendamento.data != null
                && !DadosAgendamento.data.trim().isEmpty()) {

            txtDataHorario.setText(DadosAgendamento.data);

        } else {
            txtDataHorario.setText("Data não selecionada");
        }

        // Ícone de música: voltar para a página inicial.
        TextView txtMusica = findViewById(R.id.txtMusica);

        txtMusica.setOnClickListener(v -> {
            Intent intent = new Intent(
                    HorarioActivity.this,
                    MainActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
                            | Intent.FLAG_ACTIVITY_SINGLE_TOP
            );

            startActivity(intent);
        });

        criarListaHorarios();

        btnContinuar.setOnClickListener(v -> {
            if (horarioSelecionado == null) {
                Toast.makeText(
                        HorarioActivity.this,
                        "Selecione um horário para continuar.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            if (DadosAgendamento.data == null
                    || DadosAgendamento.data.trim().isEmpty()) {
                Toast.makeText(
                        HorarioActivity.this,
                        "Selecione primeiro a data da visita.",
                        Toast.LENGTH_SHORT
                ).show();

                abrir(DataActivity.class);
                return;
            }

            // Salva o horário escolhido.
            DadosAgendamento.horario = horarioSelecionado;

            // Avança para os dados do grupo.
            abrir(DadosGrupoActivity.class);
        });
    }

    private void criarListaHorarios() {
        listaHorarios.removeAllViews();

        for (String horario : horarios) {
            LinearLayout cartao = new LinearLayout(this);

            cartao.setOrientation(LinearLayout.HORIZONTAL);
            cartao.setGravity(Gravity.CENTER_VERTICAL);
            cartao.setPadding(dp(14), dp(10), dp(14), dp(10));

            LinearLayout.LayoutParams parametros =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            dp(70)
                    );

            parametros.bottomMargin = dp(10);
            cartao.setLayoutParams(parametros);

            // Ícone do relógio.
            TextView icone = new TextView(this);
            icone.setText("◷");
            icone.setTextSize(27);
            icone.setGravity(Gravity.CENTER);
            icone.setTextColor(
                    android.graphics.Color.rgb(38, 55, 70)
            );

            cartao.addView(icone, new LinearLayout.LayoutParams(
                    dp(42),
                    LinearLayout.LayoutParams.MATCH_PARENT
            ));

            // Informações do horário.
            LinearLayout informacoes = new LinearLayout(this);
            informacoes.setOrientation(LinearLayout.VERTICAL);
            informacoes.setGravity(Gravity.CENTER_VERTICAL);

            LinearLayout.LayoutParams parametrosInfo =
                    new LinearLayout.LayoutParams(
                            0,
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            1f
                    );

            parametrosInfo.setMargins(dp(10), 0, dp(8), 0);

            informacoes.setLayoutParams(parametrosInfo);

            TextView txtHorario = new TextView(this);
            txtHorario.setText(horario);
            txtHorario.setTextSize(17);
            txtHorario.setTypeface(null, Typeface.BOLD);
            txtHorario.setTextColor(
                    android.graphics.Color.rgb(38, 55, 70)
            );

            TextView txtDescricao = new TextView(this);
            txtDescricao.setText("Horário de visita");
            txtDescricao.setTextSize(13);
            txtDescricao.setTextColor(
                    android.graphics.Color.rgb(100, 110, 120)
            );

            informacoes.addView(txtHorario);
            informacoes.addView(txtDescricao);

            cartao.addView(informacoes);

            // Indicador de seleção.
            TextView indicador = new TextView(this);
            indicador.setText("○");
            indicador.setTextSize(23);
            indicador.setGravity(Gravity.CENTER);
            indicador.setTextColor(
                    android.graphics.Color.rgb(38, 55, 70)
            );

            cartao.addView(indicador, new LinearLayout.LayoutParams(
                    dp(32),
                    LinearLayout.LayoutParams.MATCH_PARENT
            ));

            // Armazena o horário associado a este cartão.
            cartao.setTag(horario);
            cartao.setClickable(true);
            cartao.setFocusable(true);

            cartao.setOnClickListener(v -> {
                horarioSelecionado = (String) v.getTag();
                atualizarSelecao();
            });

            listaHorarios.addView(cartao);
        }

        atualizarSelecao();
    }

    private void atualizarSelecao() {
        for (int i = 0; i < listaHorarios.getChildCount(); i++) {
            View view = listaHorarios.getChildAt(i);

            if (!(view instanceof LinearLayout)) {
                continue;
            }

            LinearLayout cartao = (LinearLayout) view;
            String horario = (String) cartao.getTag();

            boolean selecionado =
                    horario.equals(horarioSelecionado);

            GradientDrawable fundo = new GradientDrawable();
            fundo.setShape(GradientDrawable.RECTANGLE);
            fundo.setCornerRadius(dp(12));

            if (selecionado) {
                fundo.setColor(
                        android.graphics.Color.rgb(235, 241, 244)
                );
                fundo.setStroke(
                        dp(2),
                        android.graphics.Color.rgb(38, 55, 70)
                );
            } else {
                fundo.setColor(
                        android.graphics.Color.WHITE
                );
                fundo.setStroke(
                        dp(1),
                        android.graphics.Color.rgb(220, 220, 220)
                );
            }

            cartao.setBackground(fundo);

            // Atualiza o indicador à direita.
            TextView indicador = (TextView)
                    cartao.getChildAt(2);

            indicador.setText(selecionado ? "✓" : "○");
            indicador.setTextColor(
                    android.graphics.Color.rgb(38, 55, 70)
            );
            indicador.setTypeface(
                    null,
                    selecionado ? Typeface.BOLD : Typeface.NORMAL
            );
        }
    }

    private int dp(int valor) {
        return (int) (valor * getResources()
                .getDisplayMetrics().density + 0.5f);
    }
}