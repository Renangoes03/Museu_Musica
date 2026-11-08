package com.example.museudamusica.activity.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "usuarios")
public class Usuario {

    @PrimaryKey
    @NonNull
    public String email = "";

    public String nome;
    public String senhaHash;
    public String salt;
}