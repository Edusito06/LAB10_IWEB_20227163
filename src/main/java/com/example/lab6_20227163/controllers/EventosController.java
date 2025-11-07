package com.example.lab6_20227163.controllers;

import com.example.lab6_20227163.beans.Evento;
import com.example.lab6_20227163.daos.EventoDao;
import com.example.lab6_20227163.dto.EventoListaDto;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;

@WebServlet(name = "EventosController", urlPatterns = {"/eventos", "/eventos/crear", "/eventos/eliminar"})
public class EventosController extends HttpServlet {
    private final EventoDao eventoDao = new EventoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        
        if ("/eventos/crear".equals(path)) {
            RequestDispatcher rd = request.getRequestDispatcher("/views/evento-form.jsp");
            rd.forward(request, response);
            return;
        }
        
        if ("/eventos/eliminar".equals(path)) {
            int idEvento = Integer.parseInt(request.getParameter("id"));
            eventoDao.eliminar(idEvento);
            response.sendRedirect(request.getContextPath() + "/eventos");
            return;
        }

        ArrayList<EventoListaDto> eventos = eventoDao.listar();
        request.setAttribute("eventos", eventos);
        RequestDispatcher rd = request.getRequestDispatcher("/views/eventos.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String titulo = request.getParameter("titulo");
        String descripcion = request.getParameter("descripcion");
        String fechaStr = request.getParameter("fecha");
        String lugar = request.getParameter("lugar");

        // Validación: fecha evento >= fecha actual
        LocalDate fechaEvento = LocalDate.parse(fechaStr);
        LocalDate fechaActual = LocalDate.now();
        if (fechaEvento.isBefore(fechaActual)) {
            request.setAttribute("error", "La fecha del evento debe ser mayor o igual a la fecha actual");
            RequestDispatcher rd = request.getRequestDispatcher("/views/evento-form.jsp");
            rd.forward(request, response);
            return;
        }

        Evento evento = new Evento();
        evento.setTitulo(titulo);
        evento.setDescripcion(descripcion);
        evento.setFecha(Date.valueOf(fechaEvento));
        evento.setLugar(lugar);

        eventoDao.crear(evento);
        response.sendRedirect(request.getContextPath() + "/eventos");
    }
}

