package com.example.museudamusica.activity.activity;

import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import android.text.Editable;
import android.text.TextWatcher;

import com.example.museudamusica.R;

public class DadosGrupoActivity extends BaseActivity {

    private int quantidade = 1;
    private TextView txtQuantidade;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        configurarStatusBar();
        setContentView(R.layout.activity_dados_grupo);

        configurarCabecalho(findViewById(android.R.id.content), "Dados do grupo", HorarioActivity.class);

        EditText nome = findViewById(R.id.edtNome);
        EditText email = findViewById(R.id.edtEmail);
        EditText telefone = findViewById(R.id.edtTelefone);

        telefone.setInputType(InputType.TYPE_CLASS_PHONE);

        telefone.addTextChangedListener(new TextWatcher() {

            private boolean editando = false;

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (editando) {
                    return;
                }

                editando = true;

                String numeros = s.toString().replaceAll("[^0-9]", "");

                // Limita o telefone a 11 dígitos.
                if (numeros.length() > 11) {
                    numeros = numeros.substring(0, 11);
                }

                String formatado;

                if (numeros.isEmpty()) {
                    formatado = "";
                } else if (numeros.length() <= 2) {
                    formatado = "(" + numeros;
                } else if (numeros.length() <= 6) {
                    formatado = "(" + numeros.substring(0, 2)
                            + ") " + numeros.substring(2);
                } else if (numeros.length() <= 10) {
                    formatado = "(" + numeros.substring(0, 2)
                            + ") " + numeros.substring(2, 6)
                            + "-" + numeros.substring(6);
                } else {
                    formatado = "(" + numeros.substring(0, 2)
                            + ") " + numeros.substring(2, 7)
                            + "-" + numeros.substring(7);
                }

                telefone.setText(formatado);
                telefone.setSelection(formatado.length());

                editando = false;
            }
        });

        txtQuantidade = findViewById(R.id.txtQuantidade);
        Button menos = findViewById(R.id.btnMenos);
        Button mais = findViewById(R.id.btnMais);
        Button continuar = findViewById(R.id.btnContinuar);

        txtQuantidade.setText(String.valueOf(quantidade));

        menos.setOnClickListener(v -> {
            if (quantidade > 1) {
                quantidade--;
                txtQuantidade.setText(String.valueOf(quantidade));
            }
        });

        mais.setOnClickListener(v -> {
            if (quantidade < 30) {
                quantidade++;
                txtQuantidade.setText(String.valueOf(quantidade));
            }
        });

        continuar.setOnClickListener(v -> {
            if (nome.getText().toString().trim().isEmpty()) {
                nome.setError("Informe o nome");
                return;
            }

            if (email.getText().toString().trim().isEmpty()) {
                email.setError("Informe o e-mail");
                return;
            }

            if (telefone.getText().toString().trim().isEmpty()) {
                telefone.setError("Informe o telefone");
                return;
            }

            DadosAgendamento.nome = nome.getText().toString();
            DadosAgendamento.email = email.getText().toString();
            DadosAgendamento.telefone = telefone.getText().toString();
            DadosAgendamento.quantidade = quantidade;

            abrir(ConfirmacaoActivity.class);
        });
    }
}
