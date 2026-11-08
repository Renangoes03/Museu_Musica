package com.example.museudamusica.activity.activity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.museudamusica.R;

public abstract class BaseActivity extends AppCompatActivity {

    protected static final int AZUL = Color.rgb(7, 25, 35);
    protected static final int BEGE = Color.rgb(244, 241, 233);
    protected static final int CINZA = Color.rgb(102, 102, 102);
    protected static final int DOURADO = Color.rgb(213, 183, 122);

    protected void configurarStatusBar() {
        getWindow().setStatusBarColor(AZUL);
        getWindow().setNavigationBarColor(AZUL);
    }

    protected void abrir(Class<?> destino) {
        startActivity(new Intent(this, destino));
    }

    protected void voltarTela(Class<?> destino) {
        Intent intent = new Intent(this, destino);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }

    protected void configurarCabecalho(View view, String titulo, Class<?> voltarPara) {
        TextView voltar = view.findViewById(R.id.txtVoltar);
        TextView tituloView = view.findViewById(R.id.txtTituloCabecalho);
        TextView musica = view.findViewById(R.id.txtMusica);

        if (tituloView != null) tituloView.setText(titulo);
        if (musica != null) musica.setText("♫");

        if (voltar != null) {
            voltar.setText("‹");
            voltar.setOnClickListener(v -> voltarTela(voltarPara));
        }
    }
}
