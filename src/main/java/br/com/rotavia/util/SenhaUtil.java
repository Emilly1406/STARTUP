package br.com.rotavia.util;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

public final class SenhaUtil {
    private SenhaUtil() {}
    public static String gerarHash(char[] senha) {
        try {
            byte[] salt = new byte[16]; new SecureRandom().nextBytes(salt);
            PBEKeySpec spec = new PBEKeySpec(senha, salt, 120000, 256);
            byte[] hash = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            spec.clearPassword();
            return Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) { throw new IllegalStateException("Não foi possível proteger a senha.", e); }
    }
    public static boolean verificar(char[] senha, String armazenada) {
        try {
            String[] partes = armazenada.split(":");
            byte[] salt=Base64.getDecoder().decode(partes[0]);
            byte[] esperado=Base64.getDecoder().decode(partes[1]);
            PBEKeySpec spec=new PBEKeySpec(senha,salt,120000,256);
            byte[] atual=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            spec.clearPassword();
            return java.security.MessageDigest.isEqual(esperado,atual);
        } catch(Exception e){ return false; }
    }
}
