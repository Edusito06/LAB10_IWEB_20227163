package com.example.lab6_20227163.daos;

import com.example.lab6_20227163.beans.ReservaItem;
import com.example.lab6_20227163.dto.ReservaListaDto;

import java.sql.*;
import java.util.ArrayList;

public class ReservaItemDao {
    public ArrayList<ReservaListaDto> listar() {
        ArrayList<ReservaListaDto> lista = new ArrayList<>();
        String sql = "SELECT ri.id_item, e.titulo as titulo_evento, e.fecha as fecha_evento, " +
                     "u.nombres as nombres_usuario, u.apellidos as apellidos_usuario, u.email, " +
                     "tt.nombre as nombre_ticket, ri.cantidad " +
                     "FROM reserva_item ri " +
                     "INNER JOIN usuario u ON ri.id_usuario = u.id_usuario " +
                     "INNER JOIN ticket_tipo tt ON ri.id_ticket_tipo = tt.id_ticket_tipo " +
                     "INNER JOIN evento e ON tt.id_evento = e.id_evento " +
                     "ORDER BY e.fecha, u.nombres";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ReservaListaDto dto = new ReservaListaDto();
                dto.setIdItem(rs.getInt("id_item"));
                dto.setTituloEvento(rs.getString("titulo_evento"));
                dto.setFechaEvento(rs.getDate("fecha_evento"));
                dto.setNombresUsuario(rs.getString("nombres_usuario"));
                dto.setApellidosUsuario(rs.getString("apellidos_usuario"));
                dto.setEmail(rs.getString("email"));
                dto.setNombreTicket(rs.getString("nombre_ticket"));
                dto.setCantidad(rs.getInt("cantidad"));
                lista.add(dto);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public void crear(ReservaItem reservaItem) {
        String sql = "INSERT INTO reserva_item (id_usuario, id_ticket_tipo, cantidad) VALUES (?, ?, ?)";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, reservaItem.getIdUsuario());
            ps.setInt(2, reservaItem.getIdTicketTipo());
            ps.setInt(3, reservaItem.getCantidad());
            ps.executeUpdate();
            
            // Actualizar cupo disponible
            actualizarCupoDisponible(reservaItem.getIdTicketTipo(), reservaItem.getCantidad());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void eliminar(int idItem) {
        // Primero obtener la cantidad y el ticket_tipo para restaurar el cupo
        String sqlSelect = "SELECT id_ticket_tipo, cantidad FROM reserva_item WHERE id_item = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement psSelect = conn.prepareStatement(sqlSelect)) {
            psSelect.setInt(1, idItem);
            try (ResultSet rs = psSelect.executeQuery()) {
                if (rs.next()) {
                    int idTicketTipo = rs.getInt("id_ticket_tipo");
                    int cantidad = rs.getInt("cantidad");
                    
                    // Eliminar la reserva
                    String sqlDelete = "DELETE FROM reserva_item WHERE id_item = ?";
                    try (PreparedStatement psDelete = conn.prepareStatement(sqlDelete)) {
                        psDelete.setInt(1, idItem);
                        psDelete.executeUpdate();
                    }
                    
                    // Restaurar el cupo disponible
                    restaurarCupoDisponible(idTicketTipo, cantidad);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void actualizarCupoDisponible(int idTicketTipo, int cantidad) throws SQLException {
        String sql = "UPDATE ticket_tipo SET cupo_disponible = cupo_disponible - ? WHERE id_ticket_tipo = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cantidad);
            ps.setInt(2, idTicketTipo);
            ps.executeUpdate();
        }
    }

    private void restaurarCupoDisponible(int idTicketTipo, int cantidad) throws SQLException {
        String sql = "UPDATE ticket_tipo SET cupo_disponible = cupo_disponible + ? WHERE id_ticket_tipo = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cantidad);
            ps.setInt(2, idTicketTipo);
            ps.executeUpdate();
        }
    }
}

