package com.example.lab6_20227163.daos;

import com.example.lab6_20227163.beans.Usuario;

import java.sql.*;
import java.util.ArrayList;

public class UsuarioDao {
    public ArrayList<Usuario> listar() {
        ArrayList<Usuario> lista = new ArrayList<>();
        String sql = "SELECT id_usuario, nombres, apellidos, email, creado_en, actualizado_en FROM usuario ORDER BY nombres";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setNombres(rs.getString("nombres"));
                usuario.setApellidos(rs.getString("apellidos"));
                usuario.setEmail(rs.getString("email"));
                usuario.setCreadoEn(rs.getTimestamp("creado_en"));
                usuario.setActualizadoEn(rs.getTimestamp("actualizado_en"));
                lista.add(usuario);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public Usuario obtenerPorId(int idUsuario) {
        String sql = "SELECT id_usuario, nombres, apellidos, email, creado_en, actualizado_en FROM usuario WHERE id_usuario = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario usuario = new Usuario();
                    usuario.setIdUsuario(rs.getInt("id_usuario"));
                    usuario.setNombres(rs.getString("nombres"));
                    usuario.setApellidos(rs.getString("apellidos"));
                    usuario.setEmail(rs.getString("email"));
                    usuario.setCreadoEn(rs.getTimestamp("creado_en"));
                    usuario.setActualizadoEn(rs.getTimestamp("actualizado_en"));
                    return usuario;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
