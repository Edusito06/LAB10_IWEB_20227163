package com.example.lab6_20227163.controllers;

import com.example.lab6_20227163.beans.TicketTipo;
import com.example.lab6_20227163.daos.EventoDao;
import com.example.lab6_20227163.daos.TicketTipoDao;
import com.example.lab6_20227163.dto.TicketListaDto;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;

@WebServlet(name = "TicketsController", urlPatterns = {"/tickets", "/tickets/crear", "/tickets/eliminar"})
public class TicketsController extends HttpServlet {
    private final TicketTipoDao ticketTipoDao = new TicketTipoDao();
    private final EventoDao eventoDao = new EventoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        
        if ("/tickets/crear".equals(path)) {
            request.setAttribute("eventos", eventoDao.listar());
            RequestDispatcher rd = request.getRequestDispatcher("/views/ticket-form.jsp");
            rd.forward(request, response);
            return;
        }
        
        if ("/tickets/eliminar".equals(path)) {
            int idTicketTipo = Integer.parseInt(request.getParameter("id"));
            ticketTipoDao.eliminar(idTicketTipo);
            response.sendRedirect(request.getContextPath() + "/tickets");
            return;
        }

        ArrayList<TicketListaDto> tickets = ticketTipoDao.listar();
        request.setAttribute("tickets", tickets);
        RequestDispatcher rd = request.getRequestDispatcher("/views/tickets.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int idEvento = Integer.parseInt(request.getParameter("id_evento"));
        String nombre = request.getParameter("nombre");
        BigDecimal precio = new BigDecimal(request.getParameter("precio"));
        int cupoTotal = Integer.parseInt(request.getParameter("cupo_total"));
        int cupoDisponible = Integer.parseInt(request.getParameter("cupo_disponible"));

        // Validaciones
        if (precio.compareTo(BigDecimal.ZERO) < 0) {
            request.setAttribute("error", "El precio debe ser mayor o igual a 0");
            request.setAttribute("eventos", eventoDao.listar());
            RequestDispatcher rd = request.getRequestDispatcher("/views/ticket-form.jsp");
            rd.forward(request, response);
            return;
        }
        
        if (cupoTotal < 0) {
            request.setAttribute("error", "El cupo total debe ser mayor o igual a 0");
            request.setAttribute("eventos", eventoDao.listar());
            RequestDispatcher rd = request.getRequestDispatcher("/views/ticket-form.jsp");
            rd.forward(request, response);
            return;
        }
        
        if (cupoDisponible < 0) {
            request.setAttribute("error", "El cupo disponible debe ser mayor o igual a 0");
            request.setAttribute("eventos", eventoDao.listar());
            RequestDispatcher rd = request.getRequestDispatcher("/views/ticket-form.jsp");
            rd.forward(request, response);
            return;
        }
        
        if (cupoDisponible > cupoTotal) {
            request.setAttribute("error", "El cupo disponible debe ser menor o igual al cupo total");
            request.setAttribute("eventos", eventoDao.listar());
            RequestDispatcher rd = request.getRequestDispatcher("/views/ticket-form.jsp");
            rd.forward(request, response);
            return;
        }

        TicketTipo ticketTipo = new TicketTipo();
        ticketTipo.setIdEvento(idEvento);
        ticketTipo.setNombre(nombre);
        ticketTipo.setPrecio(precio);
        ticketTipo.setCupoTotal(cupoTotal);
        ticketTipo.setCupoDisponible(cupoDisponible);

        ticketTipoDao.crear(ticketTipo);
        response.sendRedirect(request.getContextPath() + "/tickets");
    }
}

