package com.example.lab6_20227163.daos;

import com.example.lab6_20227163.beans.TicketTipo;
import com.example.lab6_20227163.dto.TicketListaDto;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;

public class TicketTipoDao {
    public ArrayList<TicketListaDto> listar() {
        ArrayList<TicketListaDto> lista = new ArrayList<>();
        String sql = "SELECT tt.id_ticket_tipo, e.titulo as titulo_evento, e.descripcion as descripcion_evento, " +
                     "e.fecha as fecha_evento, e.lugar as lugar_evento, tt.nombre as nombre_ticket, " +
                     "tt.precio, tt.cupo_disponible " +
                     "FROM ticket_tipo tt " +
                     "INNER JOIN evento e ON tt.id_evento = e.id_evento " +
                     "ORDER BY e.fecha, tt.nombre";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                TicketListaDto dto = new TicketListaDto();
                dto.setIdTicketTipo(rs.getInt("id_ticket_tipo"));
                dto.setTituloEvento(rs.getString("titulo_evento"));
                dto.setDescripcionEvento(rs.getString("descripcion_evento"));
                dto.setFechaEvento(rs.getDate("fecha_evento"));
                dto.setLugarEvento(rs.getString("lugar_evento"));
                dto.setNombreTicket(rs.getString("nombre_ticket"));
                dto.setPrecio(rs.getBigDecimal("precio"));
                dto.setCupoDisponible(rs.getInt("cupo_disponible"));
                lista.add(dto);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public void crear(TicketTipo ticketTipo) {
        String sql = "INSERT INTO ticket_tipo (id_evento, nombre, precio, cupo_total, cupo_disponible) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ticketTipo.getIdEvento());
            ps.setString(2, ticketTipo.getNombre());
            ps.setBigDecimal(3, ticketTipo.getPrecio());
            ps.setInt(4, ticketTipo.getCupoTotal());
            ps.setInt(5, ticketTipo.getCupoDisponible());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void eliminar(int idTicketTipo) {
        String sql = "DELETE FROM ticket_tipo WHERE id_ticket_tipo = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idTicketTipo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public TicketTipo obtenerPorId(int idTicketTipo) {
        String sql = "SELECT id_ticket_tipo, id_evento, nombre, precio, cupo_total, cupo_disponible FROM ticket_tipo WHERE id_ticket_tipo = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idTicketTipo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    TicketTipo ticket = new TicketTipo();
                    ticket.setIdTicketTipo(rs.getInt("id_ticket_tipo"));
                    ticket.setIdEvento(rs.getInt("id_evento"));
                    ticket.setNombre(rs.getString("nombre"));
                    ticket.setPrecio(rs.getBigDecimal("precio"));
                    ticket.setCupoTotal(rs.getInt("cupo_total"));
                    ticket.setCupoDisponible(rs.getInt("cupo_disponible"));
                    return ticket;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}

