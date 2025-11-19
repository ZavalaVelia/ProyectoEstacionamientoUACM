package dao;

import modelo.Usuario;
import java.sql.*;
import java.security.SecureRandom;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;

public class UsuarioDAO {

    private static final int ITERATIONS = 65536;
    private static final int KEY_LENGTH = 256; // bits

    public boolean crearUsuario(Usuario u) throws Exception {
        String sql = "INSERT INTO usuario (nombre,tipo,correo,contrasena) VALUES (?,?,?,?)";
        try (Connection c = Conexion.getConnection();
             PreparedStatement p = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            p.setString(1, u.getNombre());
            p.setString(2, u.getTipo());
            p.setString(3, u.getCorreo());
            p.setString(4, u.getContrasena()); // salt:hash
            int rows = p.executeUpdate();
            return rows == 1;
        }
    }

    public Usuario findByCorreo(String correo) throws Exception {
        String sql = "SELECT * FROM usuario WHERE correo = ?";
        try (Connection c = Conexion.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, correo);
            try (ResultSet rs = p.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId_usuario(rs.getInt("id_usuario"));
                    u.setNombre(rs.getString("nombre"));
                    u.setTipo(rs.getString("tipo"));
                    u.setCorreo(rs.getString("correo"));
                    u.setContrasena(rs.getString("contrasena"));
                    return u;
                }
            }
        }
        return null;
    }

    // Genera salt + hash, devuelve "saltBase64:hashBase64"
    public static String createHashString(char[] password) throws Exception {
        SecureRandom sr = new SecureRandom();
        byte[] salt = new byte[16];
        sr.nextBytes(salt);

        PBEKeySpec spec = new PBEKeySpec(password, salt, ITERATIONS, KEY_LENGTH);
        SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] hash = skf.generateSecret(spec).getEncoded();

        return Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(hash);
    }

    // Verifica la contraseña contra el stored "salt:hash"
    public static boolean verifyPasswordFromStored(char[] attemptedPassword, String stored) throws Exception {
        if (stored == null || !stored.contains(":")) return false;
        String[] parts = stored.split(":");
        if (parts.length != 2) return false;
        byte[] salt = Base64.getDecoder().decode(parts[0]);
        byte[] expectedHash = Base64.getDecoder().decode(parts[1]);

        PBEKeySpec spec = new PBEKeySpec(attemptedPassword, salt, ITERATIONS, KEY_LENGTH);
        SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] attemptHash = skf.generateSecret(spec).getEncoded();

        if (attemptHash.length != expectedHash.length) return false;
        int diff = 0;
        for (int i = 0; i < attemptHash.length; i++) diff |= attemptHash[i] ^ expectedHash[i];
        return diff == 0;
    }
}
