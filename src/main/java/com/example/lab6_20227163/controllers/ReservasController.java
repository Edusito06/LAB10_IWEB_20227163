package com.example.lab6_20227163.controllers;

import com.example.lab6_20227163.beans.ReservaItem;
import com.example.lab6_20227163.daos.EventoDao;
import com.example.lab6_20227163.daos.ReservaItemDao;
import com.example.lab6_20227163.daos.TicketTipoDao;
import com.example.lab6_20227163.daos.UsuarioDao;
import com.example.lab6_20227163.dto.ReservaListaDto;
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

@WebServlet(name = "ReservasController", urlPatterns = {"/reservas", "/reservas/crear", "/reservas/eliminar"})
public class ReservasController extends HttpServlet {
    private final ReservaItemDao reservaItemDao = new ReservaItemDao();
    private final UsuarioDao usuarioDao = new UsuarioDao();
    private final EventoDao eventoDao = new EventoDao();
    private final TicketTipoDao ticketTipoDao = new TicketTipoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        
        if ("/reservas/crear".equals(path)) {
            request.setAttribute("usuarios", usuarioDao.listar());
            request.setAttribute("eventos", eventoDao.listar());
            request.setAttribute("tickets", ticketTipoDao.listar());
            RequestDispatcher rd = request.getRequestDispatcher("/views/reserva-form.jsp");
            rd.forward(request, response);
            return;
        }
        
        if ("/reservas/eliminar".equals(path)) {
            int idItem = Integer.parseInt(request.getParameter("id"));
            reservaItemDao.eliminar(idItem);
            response.sendRedirect(request.getContextPath() + "/reservas");
            return;
        }

        ArrayList<ReservaListaDto> reservas = reservaItemDao.listar();
        request.setAttribute("reservas", reservas);
        RequestDispatcher rd = request.getRequestDispatcher("/views/reservas.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int idUsuario = Integer.parseInt(request.getParameter("id_usuario"));
        int idTicketTipo = Integer.parseInt(request.getParameter("id_ticket_tipo"));
        int cantidad = Integer.parseInt(request.getParameter("cantidad"));

        // Obtener información del ticket para validaciones
        var ticketTipo = ticketTipoDao.obtenerPorId(idTicketTipo);
        if (ticketTipo == null) {
            request.setAttribute("error", "Tipo de ticket no encontrado");
            request.setAttribute("usuarios", usuarioDao.listar());
            request.setAttribute("eventos", eventoDao.listar());
            request.setAttribute("tickets", ticketTipoDao.listar());
            RequestDispatcher rd = request.getRequestDispatcher("/views/reserva-form.jsp");
            rd.forward(request, response);
            return;
        }

        // Obtener información del evento para validar fecha
        var evento = eventoDao.obtenerPorId(ticketTipo.getIdEvento());
        if (evento == null) {
            request.setAttribute("error", "Evento no encontrado");
            request.setAttribute("usuarios", usuarioDao.listar());
            request.setAttribute("eventos", eventoDao.listar());
            request.setAttribute("tickets", ticketTipoDao.listar());
            RequestDispatcher rd = request.getRequestDispatcher("/views/reserva-form.jsp");
            rd.forward(request, response);
            return;
        }

        // Validaciones
        if (ticketTipo.getCupoDisponible() < 0) {
            request.setAttribute("error", "El cupo disponible debe ser mayor o igual a 0");
            request.setAttribute("usuarios", usuarioDao.listar());
            request.setAttribute("eventos", eventoDao.listar());
            request.setAttribute("tickets", ticketTipoDao.listar());
            RequestDispatcher rd = request.getRequestDispatcher("/views/reserva-form.jsp");
            rd.forward(request, response);
            return;
        }
        
        if (cantidad > ticketTipo.getCupoDisponible()) {
            request.setAttribute("error", "La cantidad de tickets debe ser menor o igual al cupo disponible");
            request.setAttribute("usuarios", usuarioDao.listar());
            request.setAttribute("eventos", eventoDao.listar());
            request.setAttribute("tickets", ticketTipoDao.listar());
            RequestDispatcher rd = request.getRequestDispatcher("/views/reserva-form.jsp");
            rd.forward(request, response);
            return;
        }
        
        LocalDate fechaEvento = evento.getFecha().toLocalDate();
        LocalDate fechaActual = LocalDate.now();
        if (fechaEvento.isBefore(fechaActual)) {
            request.setAttribute("error", "La fecha del evento debe ser mayor o igual a la fecha actual");
            request.setAttribute("usuarios", usuarioDao.listar());
            request.setAttribute("eventos", eventoDao.listar());
            request.setAttribute("tickets", ticketTipoDao.listar());
            RequestDispatcher rd = request.getRequestDispatcher("/views/reserva-form.jsp");
            rd.forward(request, response);
            return;
        }

        ReservaItem reservaItem = new ReservaItem();
        reservaItem.setIdUsuario(idUsuario);
        reservaItem.setIdTicketTipo(idTicketTipo);
        reservaItem.setCantidad(cantidad);

        reservaItemDao.crear(reservaItem);
        response.sendRedirect(request.getContextPath() + "/reservas");
    }
}

