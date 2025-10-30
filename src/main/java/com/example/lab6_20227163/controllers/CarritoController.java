package com.example.lab6_20227163.controllers;

import com.example.lab6_20227163.beans.Usuario;
import com.example.lab6_20227163.daos.CarritoDao;
import com.example.lab6_20227163.dto.CarritoItemDto;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet(name = "CarritoController", urlPatterns = {"/carrito"})
public class CarritoController extends HttpServlet {
    private final CarritoDao carritoDao = new CarritoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Usuario usuario = (session == null) ? null : (Usuario) session.getAttribute("usuario");
        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        ArrayList<CarritoItemDto> items = carritoDao.listar(usuario.getIdUsuario());
        request.setAttribute("items", items);
        RequestDispatcher rd = request.getRequestDispatcher("/views/carrito.jsp");
        rd.forward(request, response);
    }
}


