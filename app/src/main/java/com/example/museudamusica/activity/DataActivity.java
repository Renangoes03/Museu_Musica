package com.example.museudamusica.activity;

import android.content.Intent;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.museudamusica.R;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class DataActivity extends BaseActivity {

    private LinearLayout containerDias;
    private TextView txtMesAno;
    private TextView txtDataSelecionada;
    private TextView btnMesAnterior;
    private TextView btnProximoMes;
    private Button btnContinuar;

    private Calendar mesAtual;
    private Calendar dataSelecionada;

    private final Locale locale = new Locale("pt", "BR");

    private final SimpleDateFormat formatoMes =
            new SimpleDateFormat("MMMM 'de' yyyy", new Locale("pt", "BR"));

    private final SimpleDateFormat formatoData =
            new SimpleDateFormat("dd 'de' MMMM 'de' yyyy",
                    new Locale("pt", "BR"));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        configurarStatusBar();
        setContentView(R.layout.activity_data);

        configurarCabecalho(
                findViewById(android.R.id.content),
                "Escolha a data",
                TipoVisitaActivity.class

        );

        TextView txtMusica = findViewById(R.id.txtMusica);

        txtMusica.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DataActivity.this,
                    MainActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
            );

            startActivity(intent);
        });

        containerDias = findViewById(R.id.containerDias);
        txtMesAno = findViewById(R.id.txtMesAno);
        txtDataSelecionada = findViewById(R.id.txtDataSelecionada);
        btnMesAnterior = findViewById(R.id.btnMesAnterior);
        btnProximoMes = findViewById(R.id.btnProximoMes);
        btnContinuar = findViewById(R.id.btnContinuar);

        // Começa no mês atual
        mesAtual = Calendar.getInstance();
        mesAtual.set(Calendar.DAY_OF_MONTH, 1);

        dataSelecionada = null;

        atualizarCalendario();

        // Mês anterior
        btnMesAnterior.setOnClickListener(v -> {
            Calendar hoje = Calendar.getInstance();

            Calendar mesMinimo = (Calendar) mesAtual.clone();
            mesMinimo.add(Calendar.MONTH, -1);

            if (mesMinimo.get(Calendar.YEAR) < hoje.get(Calendar.YEAR)
                    || (mesMinimo.get(Calendar.YEAR) == hoje.get(Calendar.YEAR)
                    && mesMinimo.get(Calendar.MONTH) < hoje.get(Calendar.MONTH))) {

                Toast.makeText(this,
                        "Não é possível escolher uma data passada.",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            mesAtual.add(Calendar.MONTH, -1);
            dataSelecionada = null;
            atualizarCalendario();
        });

        // Próximo mês
        btnProximoMes.setOnClickListener(v -> {
            mesAtual.add(Calendar.MONTH, 1);
            dataSelecionada = null;
            atualizarCalendario();
        });

        // Confirmar data
        btnContinuar.setOnClickListener(v -> {
            if (dataSelecionada == null) {
                Toast.makeText(this,
                        "Selecione uma data para continuar.",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Calendar hoje = Calendar.getInstance();
            zerarHorario(hoje);

            if (dataSelecionada.before(hoje)) {
                Toast.makeText(this,
                        "Selecione hoje ou uma data futura.",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            DadosAgendamento.data = formatoData.format(
                    dataSelecionada.getTime());

            abrir(HorarioActivity.class);
        });
    }

    private void atualizarCalendario() {
        formatoMes.setCalendar(mesAtual);

        String mes = formatoMes.format(mesAtual.getTime());

        // Primeira letra maiúscula
        mes = mes.substring(0, 1).toUpperCase(locale) + mes.substring(1);

        txtMesAno.setText(mes);

        if (dataSelecionada == null) {
            txtDataSelecionada.setText("Nenhuma data selecionada");
        } else {
            txtDataSelecionada.setText(
                    formatoData.format(dataSelecionada.getTime()));
        }

        containerDias.removeAllViews();

        Calendar calendario = (Calendar) mesAtual.clone();
        calendario.set(Calendar.DAY_OF_MONTH, 1);

        // Calendar.DAY_OF_WEEK: domingo = 1
        int primeiroDiaSemana =
                calendario.get(Calendar.DAY_OF_WEEK) - 1;

        int quantidadeDias =
                calendario.getActualMaximum(Calendar.DAY_OF_MONTH);

        Calendar hoje = Calendar.getInstance();
        zerarHorario(hoje);

        int dia = 1;
        int totalCelulas = primeiroDiaSemana + quantidadeDias;
        int totalLinhas = (int) Math.ceil(totalCelulas / 7.0);

        for (int linha = 0; linha < totalLinhas; linha++) {
            LinearLayout linhaDias = new LinearLayout(this);
            linhaDias.setOrientation(LinearLayout.HORIZONTAL);
            linhaDias.setGravity(Gravity.CENTER);

            for (int coluna = 0; coluna < 7; coluna++) {
                TextView txtDia = new TextView(this);

                LinearLayout.LayoutParams parametros =
                        new LinearLayout.LayoutParams(
                                0,
                                dp(42),
                                1f
                        );

                txtDia.setLayoutParams(parametros);
                txtDia.setGravity(Gravity.CENTER);
                txtDia.setTextSize(14);
                txtDia.setTextColor(Color.parseColor("#263746"));

                int posicao = linha * 7 + coluna;

                if (posicao >= primeiroDiaSemana
                        && dia <= quantidadeDias) {

                    final int diaEscolhido = dia;

                    txtDia.setText(String.valueOf(dia));

                    Calendar dataDoDia =
                            (Calendar) mesAtual.clone();

                    dataDoDia.set(Calendar.DAY_OF_MONTH, diaEscolhido);
                    zerarHorario(dataDoDia);

                    boolean dataPassada = dataDoDia.before(hoje);

                    if (dataPassada) {
                        txtDia.setTextColor(
                                Color.parseColor("#BDBDBD"));
                    } else {
                        txtDia.setOnClickListener(v -> {
                            dataSelecionada =
                                    (Calendar) mesAtual.clone();

                            dataSelecionada.set(
                                    Calendar.DAY_OF_MONTH,
                                    diaEscolhido);

                            zerarHorario(dataSelecionada);
                            atualizarCalendario();
                        });
                    }

                    if (dataSelecionada != null
                            && dataSelecionada.get(Calendar.YEAR)
                            == mesAtual.get(Calendar.YEAR)
                            && dataSelecionada.get(Calendar.MONTH)
                            == mesAtual.get(Calendar.MONTH)
                            && dataSelecionada.get(Calendar.DAY_OF_MONTH)
                            == diaEscolhido) {

                        txtDia.setBackgroundResource(
                                R.drawable.bg_button_dark);

                        txtDia.setTextColor(Color.WHITE);
                        txtDia.setTypeface(null, Typeface.BOLD);
                    }

                    dia++;
                }

                linhaDias.addView(txtDia);
            }

            containerDias.addView(linhaDias);
        }
    }

    private void zerarHorario(Calendar calendario) {
        calendario.set(Calendar.HOUR_OF_DAY, 0);
        calendario.set(Calendar.MINUTE, 0);
        calendario.set(Calendar.SECOND, 0);
        calendario.set(Calendar.MILLISECOND, 0);
    }

    private int dp(int valor) {
        return (int) (valor * getResources()
                .getDisplayMetrics().density + 0.5f);
    }
}