package com.example.museudamusica.activity.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.museudamusica.R;
import com.example.museudamusica.activity.database.BancoDeDados;
import com.example.museudamusica.activity.database.SenhaUtils;
import com.example.museudamusica.activity.database.Usuario;

import java.security.GeneralSecurityException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import android.text.method.PasswordTransformationMethod;
import android.text.method.HideReturnsTransformationMethod;

public class LoginActivity extends AppCompatActivity {

    private EditText editLoginEmail;
    private EditText editLoginSenha;
    private ProgressBar progressoLogin;
    private Button botaoContinuar;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editLoginEmail = findViewById(R.id.editLoginEmail);
        editLoginSenha = findViewById(R.id.editLoginSenha);
        progressoLogin = findViewById(R.id.progresso_login);
        botaoContinuar = findViewById(R.id.botao_continuar);

        // Receber o e-mail enviado pela tela de cadastro
        String emailRecebido = getIntent().getStringExtra("email");

        if (emailRecebido != null) {
            editLoginEmail.setText(emailRecebido);
        }

        configurarVisualizacaoSenha();

        progressoLogin.setVisibility(View.GONE);

        botaoContinuar.setOnClickListener(v -> fazerLogin());
    }

    private void fazerLogin() {
        String email = editLoginEmail.getText()
                .toString().trim().toLowerCase(
                        java.util.Locale.ROOT);

        String senha = editLoginSenha.getText()
                .toString();

        if (email.isEmpty() || senha.isEmpty()) {
            Toast.makeText(this,
                    "Preencha o e-mail e a senha.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS
                .matcher(email).matches()) {
            editLoginEmail.setError("Informe um e-mail válido.");
            return;
        }

        botaoContinuar.setEnabled(false);
        progressoLogin.setVisibility(View.VISIBLE);

        executor.execute(() -> {
            boolean autenticado = false;
            boolean erroBanco = false;

            try {
                BancoDeDados banco =
                        BancoDeDados.getInstance(
                                getApplicationContext());

                Usuario usuario = banco.usuarioDao()
                        .buscarPorEmail(email);

                if (usuario != null
                        && usuario.salt != null
                        && usuario.senhaHash != null) {

                    autenticado = SenhaUtils.verificar(
                            senha,
                            usuario.salt,
                            usuario.senhaHash
                    );
                }

            } catch (GeneralSecurityException
                    | RuntimeException e) {
                erroBanco = true;
                android.util.Log.e(
                        "LoginActivity",
                        "Erro ao autenticar usuário",
                        e
                );
            }

            final boolean resultado = autenticado;
            final boolean falha = erroBanco;

            runOnUiThread(() -> {
                progressoLogin.setVisibility(View.GONE);
                botaoContinuar.setEnabled(true);

                if (falha) {
                    Toast.makeText(this,
                            "Não foi possível acessar o banco de dados.",
                            Toast.LENGTH_LONG).show();
                    return;
                }

                if (resultado) {
                    Toast.makeText(this,
                            "Login realizado com sucesso!",
                            Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(
                            LoginActivity.this,
                            MainActivity.class
                    );

                    startActivity(intent);
                    finish();

                } else {
                    Toast.makeText(this,
                            "E-mail ou senha incorretos.",
                            Toast.LENGTH_LONG).show();
                }
            });
        });
    }

    public void abrirCadastro(View view) {
        Intent intent = new Intent(
                LoginActivity.this,
                CadastroActivity.class
        );

        startActivity(intent);
    }

    private void configurarVisualizacaoSenha() {
        EditText editSenha =
                findViewById(R.id.editLoginSenha);

        ImageButton botaoVerSenha =
                findViewById(R.id.botaoVerSenha);

        botaoVerSenha.setOnClickListener(v -> {
            int posicao = editSenha.getSelectionStart();

            if (editSenha.getTransformationMethod()
                    instanceof PasswordTransformationMethod) {

                editSenha.setTransformationMethod(
                        HideReturnsTransformationMethod.getInstance());

                botaoVerSenha.setContentDescription(
                        "Ocultar senha");

            } else {
                editSenha.setTransformationMethod(
                        PasswordTransformationMethod.getInstance());

                botaoVerSenha.setContentDescription(
                        "Mostrar senha");
            }

            if (posicao >= 0) {
                editSenha.setSelection(
                        Math.min(posicao, editSenha.length()));
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}