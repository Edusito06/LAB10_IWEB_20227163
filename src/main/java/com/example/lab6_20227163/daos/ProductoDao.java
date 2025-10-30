package com.example.lab6_20227163.daos;

import com.example.lab6_20227163.beans.Producto;
import com.example.lab6_20227163.dto.ProductoListaDto;

import java.sql.*;
import java.util.ArrayList;

public class ProductoDao {
    public ArrayList<ProductoListaDto> listarParaUsuario(int idUsuario) {
        ArrayList<ProductoListaDto> lista = new ArrayList<>();
        String sql = "" +
                "SELECT p.id_producto, p.nombre, c.nombre AS categoria, p.precio, " +
                "       p.stock - IFNULL(ci.cant_en_carrito, 0) AS stock_disp " +
                "FROM producto p " +
                "JOIN categoria c ON p.id_categoria = c.id_categoria " +
                "LEFT JOIN (SELECT id_producto, SUM(cantidad) AS cant_en_carrito FROM carrito_item WHERE id_usuario = ? GROUP BY id_producto) ci " +
                "  ON ci.id_producto = p.id_producto " +
                "ORDER BY p.id_producto";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ProductoListaDto dto = new ProductoListaDto();
                    dto.setId(rs.getInt("id_producto"));
                    dto.setNombre(rs.getString("nombre"));
                    dto.setCategoriaNombre(rs.getString("categoria"));
                    dto.setPrecio(rs.getBigDecimal("precio"));
                    dto.setStockDisponible(rs.getInt("stock_disp"));
                    lista.add(dto);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public boolean crear(Producto p) {
        String sql = "INSERT INTO producto (id_categoria, nombre, descripcion, precio, stock) VALUES (?,?,?,?,?)";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getIdCategoria());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getDescripcion());
            ps.setBigDecimal(4, p.getPrecio());
            ps.setInt(5, p.getStock());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}


