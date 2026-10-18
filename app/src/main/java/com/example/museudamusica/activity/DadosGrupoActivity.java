package com.example.museudamusica.activity;

import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.museudamusica.R;

public class DadosGrupoActivity extends BaseActivity {

    private int quantidade = 30;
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
