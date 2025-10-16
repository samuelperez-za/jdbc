package repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Usuario;

public class UsuarioRepository {

    public void insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nombre, edad) VALUES (?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNombre());
            stmt.setLong(2, usuario.getEdad());
            stmt.executeUpdate();

            System.out.println("ingresado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Usuario usuario = new Usuario(
                        rs.getLong("id"),
                        rs.getString("nombre"),
                        rs.getLong("edad")
                );
                lista.add(usuario);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public Usuario buscarUsuarioPorNombre(String nombre) {
    Usuario usuario = null;
    String sql = "SELECT * FROM usuarios WHERE LOWER(nombre) = LOWER(?)";

    try (Connection conn = Conexion.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, nombre);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            usuario = new Usuario(
                    rs.getLong("id"),
                    rs.getString("nombre"),
                    rs.getLong("edad")
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return usuario;
}

    public Usuario buscarUsuarioPorId(Long id) {
        Usuario usuario = null;
        String sql = "SELECT * FROM usuarios WHERE id = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                usuario = new Usuario(
                        rs.getLong("id"),
                        rs.getString("nombre"),
                        rs.getLong("edad")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return usuario;
    }

    public void actualizarUsuario(Usuario usuario) {
        String sql = "UPDATE usuarios SET nombre = ?, edad = ? WHERE id = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNombre());
            stmt.setLong(2, usuario.getEdad());
            stmt.setLong(3, usuario.getId());
            stmt.executeUpdate();

            System.out.println("actualizado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminarUsuario(Long id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();

            System.out.println("eliminado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
