
package com.example.museudamusica.activity;//Apagar um .activity

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.museudamusica.R;

public class LoginActivity extends AppCompatActivity {

    private EditText editLoginEmail;
    private EditText editLoginSenha;
    private ProgressBar progressoLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editLoginEmail = findViewById(R.id.editLoginEmail);
        editLoginSenha = findViewById(R.id.editLoginSenha);
        progressoLogin = findViewById(R.id.progresso_login);

        progressoLogin.setVisibility(View.GONE);

        Button botaoContinuar =
                findViewById(R.id.botao_continuar);

        botaoContinuar.setOnClickListener(v -> fazerLogin());
    }

    public void fazerLogin() {
        String email = editLoginEmail.getText()
                .toString().trim();

        String senha = editLoginSenha.getText()
                .toString();

        if (email.isEmpty() || senha.isEmpty()) {
            Toast.makeText(this,
                    "Preencha o e-mail e a senha.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this,
                "Conecte este botão ao sistema de autenticação.",
                Toast.LENGTH_LONG).show();
    }

    public void abrirCadastro(View view) {
        Intent intent = new Intent(
                LoginActivity.this,
                CadastroActivity.class
        );

        startActivity(intent);
    }
}
