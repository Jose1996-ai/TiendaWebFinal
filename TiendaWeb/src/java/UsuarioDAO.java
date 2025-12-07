

import java.sql.*;

public class UsuarioDAO {

    public void insertar(Usuario u) {
        String sql = "INSERT INTO usuario (id_usuario, nombre, email, contrasena, tipo_usuario, created_at) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
             
            // Aquí forzamos el ID que le pasemos para asegurarnos que sea el 1
            ps.setInt(1, u.getIdUsuario()); 
            ps.setString(2, u.getNombre());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getContrasena());
            ps.setString(5, u.getTipoUsuario());
            ps.setTimestamp(6, u.getCreatedAt());
            
            ps.executeUpdate();
            System.out.println("Usuario creado: " + u.getNombre());
            
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("El usuario ya existe (No es necesario crearlo de nuevo).");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}