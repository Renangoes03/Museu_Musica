package com.example.museudamusica.activity.database;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class SenhaUtils {

    private static final int ITERACOES = 210000;
    private static final int TAMANHO_CHAVE = 256;

    private SenhaUtils() {}

    public static String gerarSalt() {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        return Base64.getEncoder().encodeToString(salt);
    }

    public static String gerarHash(String senha, String salt)
            throws GeneralSecurityException {

        byte[] saltBytes = Base64.getDecoder().decode(salt);

        PBEKeySpec spec = new PBEKeySpec(
                senha.toCharArray(),
                saltBytes,
                ITERACOES,
                TAMANHO_CHAVE
        );

        try {
            byte[] hash = SecretKeyFactory
                    .getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec)
                    .getEncoded();

            return Base64.getEncoder().encodeToString(hash);
        } finally {
            spec.clearPassword();
        }
    }

    public static boolean verificar(
            String senhaDigitada,
            String saltSalvo,
            String hashSalvo
    ) throws GeneralSecurityException {

        String hashDigitado = gerarHash(senhaDigitada, saltSalvo);

        byte[] esperado = Base64.getDecoder().decode(hashSalvo);
        byte[] recebido = Base64.getDecoder().decode(hashDigitado);

        try {
            return java.security.MessageDigest.isEqual(
                    esperado, recebido
            );
        } finally {
            Arrays.fill(esperado, (byte) 0);
            Arrays.fill(recebido, (byte) 0);
        }
    }
}