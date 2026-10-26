
package com.example.museudamusica.activity;

import android.text.method.PasswordTransformationMethod;
import android.text.method.HideReturnsTransformationMethod;
import android.widget.ImageButton;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.museudamusica.R;

public class CadastroActivity extends AppCompatActivity {

    private EditText editCadastroNome;
    private EditText editCadastroEmail;
    private EditText editCadastroSenha;
    private EditText editCadastroConfirmarSenha;

    private Button btnCadastrar;
    private Button btnVoltarLogin;
    private ProgressBar progressoCadastro;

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

        // Botões para mostrar e ocultar as senhas
        ImageButton botaoVerSenha =
                findViewById(R.id.botaoVerSenhaCadastro);

        ImageButton botaoVerConfirmarSenha =
                findViewById(R.id.botaoVerConfirmarSenha);

        configurarVisualizacaoSenha(
                editCadastroSenha, botaoVerSenha);

        configurarVisualizacaoSenha(
                editCadastroConfirmarSenha,
                botaoVerConfirmarSenha);

        // Botão para cadastrar
        btnCadastrar.setOnClickListener(v -> cadastrarUsuario());

        // Botão para voltar ao login
        btnVoltarLogin.setOnClickListener(v -> voltarParaLogin());
    }

    private void cadastrarUsuario() {

        String nome = editCadastroNome.getText().toString().trim();
        String email = editCadastroEmail.getText()
                .toString().trim().toLowerCase();
        String senha = editCadastroSenha.getText().toString();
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

        // Mostrar carregamento
        progressoCadastro.setVisibility(View.VISIBLE);
        btnCadastrar.setEnabled(false);

        // Armazenamento local simples
        SharedPreferences preferencias =
                getSharedPreferences("UsuariosMuseu", MODE_PRIVATE);

        String emailCadastrado =
                preferencias.getString("email", "");

        if (email.equals(emailCadastrado)) {
            progressoCadastro.setVisibility(View.GONE);
            btnCadastrar.setEnabled(true);

            editCadastroEmail.setError(
                    "Este e-mail já possui uma conta");
            editCadastroEmail.requestFocus();
            return;
        }

        // Salvar os dados do usuário
        preferencias.edit()
                .putString("nome", nome)
                .putString("email", email)
                .putString("senha", senha)
                .apply();

        progressoCadastro.setVisibility(View.GONE);
        btnCadastrar.setEnabled(true);

        Toast.makeText(
                CadastroActivity.this,
                "Conta criada com sucesso!",
                Toast.LENGTH_LONG
        ).show();

        // Abrir a tela de login
        Intent intent = new Intent(
                CadastroActivity.this,
                LoginActivity.class
        );

        intent.putExtra("email", email);

        startActivity(intent);
        finish();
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

        botaoVerSenha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int posicao = campoSenha.getSelectionStart();

                if (campoSenha.getTransformationMethod()
                        instanceof PasswordTransformationMethod) {

                    // Mostrar senha
                    campoSenha.setTransformationMethod(
                            HideReturnsTransformationMethod.getInstance());

                    botaoVerSenha.setContentDescription("Ocultar senha");

                } else {

                    // Ocultar senha
                    campoSenha.setTransformationMethod(
                            PasswordTransformationMethod.getInstance());

                    botaoVerSenha.setContentDescription("Mostrar senha");
                }

                // Manter a posição do cursor
                if (posicao >= 0) {
                    campoSenha.setSelection(
                            Math.min(posicao, campoSenha.length()));
                }
            }
        });
    }
}
