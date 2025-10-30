package com.example.lab6_20227163.controllers;

import com.example.lab6_20227163.beans.Usuario;
import com.example.lab6_20227163.daos.UsuarioDao;
import com.example.lab6_20227163.utils.HashUtil;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(name = "AuthController", urlPatterns = {"/login", "/logout"})
public class AuthController extends HttpServlet {
    private final UsuarioDao usuarioDao = new UsuarioDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        if ("/logout".equals(path)) {
            HttpSession session = request.getSession(false);
            if (session != null) session.invalidate();
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        RequestDispatcher rd = request.getRequestDispatcher("/views/login.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String hash = HashUtil.sha256(password == null ? "" : password);
        Usuario u = usuarioDao.autenticarPorEmailYHash(email, hash);
        if (u != null) {
            HttpSession session = request.getSession(true);
            session.setAttribute("usuario", u);
            response.sendRedirect(request.getContextPath() + "/productos");
        } else {
            request.setAttribute("error", "Credenciales inválidas o usuario bloqueado");
            RequestDispatcher rd = request.getRequestDispatcher("/views/login.jsp");
            rd.forward(request, response);
        }
    }
}


