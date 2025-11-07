package com.example.lab6_20227163.daos;

import com.example.lab6_20227163.beans.Evento;
import com.example.lab6_20227163.dto.EventoListaDto;

import java.sql.*;
import java.util.ArrayList;

public class EventoDao {
    public ArrayList<EventoListaDto> listar() {
        ArrayList<EventoListaDto> lista = new ArrayList<>();
        String sql = "SELECT id_evento, titulo, descripcion, fecha, lugar FROM evento ORDER BY fecha";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                EventoListaDto dto = new EventoListaDto();
                dto.setIdEvento(rs.getInt("id_evento"));
                dto.setTitulo(rs.getString("titulo"));
                dto.setDescripcion(rs.getString("descripcion"));
                dto.setFecha(rs.getDate("fecha"));
                dto.setLugar(rs.getString("lugar"));
                lista.add(dto);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public void crear(Evento evento) {
        String sql = "INSERT INTO evento (titulo, descripcion, fecha, lugar) VALUES (?, ?, ?, ?)";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, evento.getTitulo());
            ps.setString(2, evento.getDescripcion());
            ps.setDate(3, evento.getFecha());
            ps.setString(4, evento.getLugar());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void eliminar(int idEvento) {
        String sql = "DELETE FROM evento WHERE id_evento = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEvento);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Evento obtenerPorId(int idEvento) {
        String sql = "SELECT id_evento, titulo, descripcion, fecha, lugar, creado_en FROM evento WHERE id_evento = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEvento);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Evento evento = new Evento();
                    evento.setIdEvento(rs.getInt("id_evento"));
                    evento.setTitulo(rs.getString("titulo"));
                    evento.setDescripcion(rs.getString("descripcion"));
                    evento.setFecha(rs.getDate("fecha"));
                    evento.setLugar(rs.getString("lugar"));
                    evento.setCreadoEn(rs.getTimestamp("creado_en"));
                    return evento;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}

