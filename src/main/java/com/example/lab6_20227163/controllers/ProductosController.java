package com.example.lab6_20227163.controllers;

import com.example.lab6_20227163.beans.Producto;
import com.example.lab6_20227163.beans.Usuario;
import com.example.lab6_20227163.daos.CarritoDao;
import com.example.lab6_20227163.daos.CategoriaDao;
import com.example.lab6_20227163.daos.ProductoDao;
import com.example.lab6_20227163.dto.ProductoListaDto;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;

@WebServlet(name = "ProductosController", urlPatterns = {"/productos", "/productos/crear", "/productos/add"})
public class ProductosController extends HttpServlet {
    private final ProductoDao productoDao = new ProductoDao();
    private final CategoriaDao categoriaDao = new CategoriaDao();
    private final CarritoDao carritoDao = new CarritoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Usuario usuario = (session == null) ? null : (Usuario) session.getAttribute("usuario");
        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String path = request.getServletPath();
        if ("/productos/crear".equals(path)) {
            request.setAttribute("categorias", categoriaDao.listar());
            RequestDispatcher rd = request.getRequestDispatcher("/views/producto-form.jsp");
            rd.forward(request, response);
            return;
        }

        ArrayList<ProductoListaDto> productos = productoDao.listarParaUsuario(usuario.getIdUsuario());
        request.setAttribute("productos", productos);
        RequestDispatcher rd = request.getRequestDispatcher("/views/productos.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Usuario usuario = (session == null) ? null : (Usuario) session.getAttribute("usuario");
        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String path = request.getServletPath();
        if ("/productos/add".equals(path)) {
            int idProducto = Integer.parseInt(request.getParameter("id"));
            carritoDao.agregarUno(usuario.getIdUsuario(), idProducto);
            response.sendRedirect(request.getContextPath() + "/productos");
            return;
        }

        // crear producto
        Producto p = new Producto();
        p.setIdCategoria(Integer.parseInt(request.getParameter("id_categoria")));
        p.setNombre(request.getParameter("nombre"));
        p.setDescripcion(request.getParameter("descripcion"));
        p.setPrecio(new BigDecimal(request.getParameter("precio")));
        p.setStock(Integer.parseInt(request.getParameter("stock")));
        productoDao.crear(p);
        response.sendRedirect(request.getContextPath() + "/productos");
    }
}


