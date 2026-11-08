
package com.example.museudamusica.activity.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.Toast;
import android.util.Log;
import android.database.sqlite.SQLiteConstraintException;

import androidx.appcompat.app.AppCompatActivity;

import com.example.museudamusica.R;
import com.example.museudamusica.activity.database.BancoDeDados;
import com.example.museudamusica.activity.database.SenhaUtils;
import com.example.museudamusica.activity.database.Usuario;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CadastroActivity extends AppCompatActivity {

    private EditText editCadastroNome;
    private EditText editCadastroEmail;
    private EditText editCadastroSenha;
    private EditText editCadastroConfirmarSenha;

    private Button btnCadastrar;
    private Button btnVoltarLogin;
    private ProgressBar progressoCadastro;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        // Referências dos componentes do XML
        editCadastroNome = findViewById(R.id.editCadastroNome);
        editCadastroEmail = findViewById(R.id.editCadastroEmail);
        editCadastroSenha = findViewById(R.id.editCadastroSenha);
        editCadastroConfirmarSenha =
                findViewById(R.id.editCadastroConfirmarSenha);

        btnCadastrar = findViewById(R.id.btnCadastrar);
        btnVoltarLogin = findViewById(R.id.btnVoltarLogin);
        progressoCadastro = findViewById(R.id.progresso_cadastro);

        progressoCadastro.setVisibility(View.GONE);

        // Mostrar e ocultar as senhas
        ImageButton botaoVerSenha =
                findViewById(R.id.botaoVerSenhaCadastro);

        ImageButton botaoVerConfirmarSenha =
                findViewById(R.id.botaoVerConfirmarSenha);

        configurarVisualizacaoSenha(
                editCadastroSenha, botaoVerSenha);

        configurarVisualizacaoSenha(
                editCadastroConfirmarSenha,
                botaoVerConfirmarSenha);

        // Botões
        btnCadastrar.setOnClickListener(v -> cadastrarUsuario());
        btnVoltarLogin.setOnClickListener(v -> voltarParaLogin());

        // Preencher o e-mail caso tenha vindo da tela de login
        String emailRecebido = getIntent().getStringExtra("email");

        if (emailRecebido != null) {
            editCadastroEmail.setText(emailRecebido);
        }
    }

    private void cadastrarUsuario() {

        String nome = editCadastroNome.getText()
                .toString().trim();

        String email = editCadastroEmail.getText()
                .toString().trim().toLowerCase(Locale.ROOT);

        String senha = editCadastroSenha.getText()
                .toString();

        String confirmarSenha =
                editCadastroConfirmarSenha.getText().toString();

        // Validar nome
        if (TextUtils.isEmpty(nome)) {
            editCadastroNome.setError("Informe seu nome completo");
            editCadastroNome.requestFocus();
            return;
        }

        // Validar e-mail
        if (TextUtils.isEmpty(email)) {
            editCadastroEmail.setError("Informe seu e-mail");
            editCadastroEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editCadastroEmail.setError("Informe um e-mail válido");
            editCadastroEmail.requestFocus();
            return;
        }

        // Validar senha
        if (senha.length() < 6) {
            editCadastroSenha.setError(
                    "A senha deve ter pelo menos 6 caracteres");
            editCadastroSenha.requestFocus();
            return;
        }

        // Confirmar senha
        if (!senha.equals(confirmarSenha)) {
            editCadastroConfirmarSenha.setError(
                    "As senhas não são iguais");
            editCadastroConfirmarSenha.requestFocus();
            return;
        }

        // Iniciar carregamento
        progressoCadastro.setVisibility(View.VISIBLE);
        btnCadastrar.setEnabled(false);

        // Salvar no Room fora da thread principal
        executor.execute(() -> {

            String mensagem;
            boolean sucesso = false;

            try {
                BancoDeDados banco = BancoDeDados.getInstance(
                        getApplicationContext());

                // Verificar se o e-mail já está cadastrado
                Usuario existente = banco.usuarioDao()
                        .buscarPorEmail(email);

                if (existente != null) {
                    mensagem = "Este e-mail já possui uma conta.";

                } else {
                    // Criar usuário
                    Usuario usuario = new Usuario();
                    usuario.nome = nome;
                    usuario.email = email;

                    // Gerar salt e hash da senha
                    usuario.salt = SenhaUtils.gerarSalt();

                    usuario.senhaHash = SenhaUtils.gerarHash(
                            senha, usuario.salt);

                    // Gravar no banco de dados
                    banco.usuarioDao().cadastrar(usuario);

                    mensagem = "Conta criada com sucesso!";
                    sucesso = true;
                }

            } catch (SQLiteConstraintException e) {
                // Proteção contra e-mail duplicado
                mensagem = "Este e-mail já possui uma conta.";

            } catch (Exception e) {
                Log.e("CadastroActivity",
                        "Erro ao cadastrar usuário", e);

                mensagem = "Não foi possível criar a conta. Tente novamente.";
            }

            final String resultadoMensagem = mensagem;
            final boolean cadastroSucesso = sucesso;

            runOnUiThread(() -> {

                progressoCadastro.setVisibility(View.GONE);
                btnCadastrar.setEnabled(true);

                Toast.makeText(
                        CadastroActivity.this,
                        resultadoMensagem,
                        Toast.LENGTH_LONG
                ).show();

                if (cadastroSucesso) {

                    // Voltar ao login preenchendo o e-mail
                    Intent intent = new Intent(
                            CadastroActivity.this,
                            LoginActivity.class
                    );

                    intent.putExtra("email", email);

                    startActivity(intent);
                    finish();
                }
            });
        });
    }

    private void voltarParaLogin() {
        Intent intent = new Intent(
                CadastroActivity.this,
                LoginActivity.class
        );

        startActivity(intent);
        finish();
    }

    // Mostrar e ocultar a senha
    private void configurarVisualizacaoSenha(
            final EditText campoSenha,
            final ImageButton botaoVerSenha) {

        botaoVerSenha.setOnClickListener(v -> {

            int posicao = campoSenha.getSelectionStart();

            if (campoSenha.getTransformationMethod()
                    instanceof PasswordTransformationMethod) {

                campoSenha.setTransformationMethod(
                        HideReturnsTransformationMethod.getInstance());

                botaoVerSenha.setContentDescription("Ocultar senha");

            } else {

                campoSenha.setTransformationMethod(
                        PasswordTransformationMethod.getInstance());

                botaoVerSenha.setContentDescription("Mostrar senha");
            }

            if (posicao >= 0) {
                campoSenha.setSelection(
                        Math.min(posicao, campoSenha.length()));
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
