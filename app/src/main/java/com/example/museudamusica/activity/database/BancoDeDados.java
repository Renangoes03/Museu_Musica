package com.example.museudamusica.activity.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(
        entities = {Usuario.class},
        version = 1,
        exportSchema = false
)
public abstract class BancoDeDados extends RoomDatabase {

    private static volatile BancoDeDados instancia;

    public abstract UsuarioDao usuarioDao();

    public static BancoDeDados getInstance(Context context) {
        if (instancia == null) {
            synchronized (BancoDeDados.class) {
                if (instancia == null) {
                    instancia = Room.databaseBuilder(
                            context.getApplicationContext(),
                            BancoDeDados.class,
                            "museu_da_musica.db"
                    ).build();
                }
            }
        }

        return instancia;
    }
}