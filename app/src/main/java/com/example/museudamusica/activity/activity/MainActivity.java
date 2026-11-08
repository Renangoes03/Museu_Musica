package com.example.museudamusica.activity.activity;


import android.os.Bundle;
import android.widget.Button;

import com.example.museudamusica.R;

public class MainActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        configurarStatusBar();
        setContentView(R.layout.activity_main);

        Button btnAgendar = findViewById(R.id.btnAgendar);
        Button btnMinhas = findViewById(R.id.btnMinhasVisitas);

        btnAgendar.setOnClickListener(v -> abrir(TipoVisitaActivity.class));
        btnMinhas.setOnClickListener(v -> abrir(MinhasVisitasActivity.class));
    }
}
