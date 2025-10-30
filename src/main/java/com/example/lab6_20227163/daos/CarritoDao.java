package com.example.lab6_20227163.daos;

import com.example.lab6_20227163.dto.CarritoItemDto;

import java.sql.*;
import java.util.ArrayList;

public class CarritoDao {
    public void agregarUno(int idUsuario, int idProducto) {
        String upsert = "INSERT INTO carrito_item (id_usuario, id_producto, cantidad) VALUES (?,?,1) " +
                "ON DUPLICATE KEY UPDATE cantidad = cantidad + 1";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(upsert)) {
            ps.setInt(1, idUsuario);
            ps.setInt(2, idProducto);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<CarritoItemDto> listar(int idUsuario) {
        ArrayList<CarritoItemDto> lista = new ArrayList<>();
        String sql = "" +
                "SELECT ci.id_item, p.id_producto, p.nombre, u.nombres, p.precio, ci.cantidad, (p.precio * ci.cantidad) AS subtotal " +
                "FROM carrito_item ci " +
                "JOIN producto p ON ci.id_producto = p.id_producto " +
                "JOIN usuario u  ON ci.id_usuario  = u.id_usuario " +
                "WHERE ci.id_usuario = ? ORDER BY ci.id_item";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CarritoItemDto dto = new CarritoItemDto();
                    dto.setIdItem(rs.getInt("id_item"));
                    dto.setIdProducto(rs.getInt("id_producto"));
                    dto.setNombreProducto(rs.getString("nombre"));
                    dto.setNombreUsuario(rs.getString("nombres"));
                    dto.setPrecioUnit(rs.getBigDecimal("precio"));
                    dto.setCantidad(rs.getInt("cantidad"));
                    dto.setSubtotal(rs.getBigDecimal("subtotal"));
                    lista.add(dto);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }
}


