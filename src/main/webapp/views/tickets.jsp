<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="com.example.lab6_20227163.dto.TicketListaDto" %>
<!DOCTYPE html>
<html>
<head>
  <title>Tickets</title>
  <style>
    table{border-collapse:collapse;width:100%}
    th,td{padding:8px;border-bottom:1px solid #ddd}
    .btn{background:#1976d2;color:#fff;padding:6px 10px;border-radius:4px;text-decoration:none;border:none;cursor:pointer}
    .btn-danger{background:#d32f2f}
    .toolbar{margin:10px 0}
    .error{color:#d32f2f;margin:10px 0}
  </style>
</head>
<body>
<%@ include file="/views/_navbar.jspf" %>

<div class="toolbar">
  <a class="btn" href="<%=request.getContextPath()%>/tickets/crear">Crear tipo de ticket</a>
</div>

<% if (request.getAttribute("error") != null) { %>
  <div class="error"><%= request.getAttribute("error") %></div>
<% } %>

<table>
  <thead>
  <tr>
    <th>Título Evento</th><th>Descripción Evento</th><th>Fecha Evento</th><th>Lugar Evento</th>
    <th>Nombre Ticket</th><th>Precio</th><th>Cupo Disponible</th><th>Acción</th>
  </tr>
  </thead>
  <tbody>
  <%
    List<TicketListaDto> tickets = (List<TicketListaDto>) request.getAttribute("tickets");
    if (tickets != null) {
      for(TicketListaDto t : tickets){
  %>
  <tr>
    <td><%=t.getTituloEvento()%></td>
    <td><%=t.getDescripcionEvento() != null ? t.getDescripcionEvento() : ""%></td>
    <td><%=t.getFechaEvento()%></td>
    <td><%=t.getLugarEvento()%></td>
    <td><%=t.getNombreTicket()%></td>
    <td>S/ <%=t.getPrecio()%></td>
    <td><%=t.getCupoDisponible()%></td>
    <td>
      <form method="get" action="<%=request.getContextPath()%>/tickets/eliminar" style="margin:0;display:inline">
        <input type="hidden" name="id" value="<%=t.getIdTicketTipo()%>"/>
        <button class="btn btn-danger" type="submit" onclick="return confirm('¿Está seguro de eliminar este ticket?')">Eliminar</button>
      </form>
    </td>
  </tr>
  <% 
      }
    }
  %>
  </tbody>
</table>

</body>
</html>

