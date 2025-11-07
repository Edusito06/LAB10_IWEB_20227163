<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="com.example.lab6_20227163.dto.ReservaListaDto" %>
<!DOCTYPE html>
<html>
<head>
  <title>Reservas</title>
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
  <a class="btn" href="<%=request.getContextPath()%>/reservas/crear">Añadir Reserva</a>
</div>

<% if (request.getAttribute("error") != null) { %>
  <div class="error"><%= request.getAttribute("error") %></div>
<% } %>

<table>
  <thead>
  <tr>
    <th>Título Evento</th><th>Fecha Evento</th><th>Usuario</th><th>Email</th>
    <th>Nombre Ticket</th><th>Cantidad</th><th>Acción</th>
  </tr>
  </thead>
  <tbody>
  <%
    List<ReservaListaDto> reservas = (List<ReservaListaDto>) request.getAttribute("reservas");
    if (reservas != null) {
      for(ReservaListaDto r : reservas){
  %>
  <tr>
    <td><%=r.getTituloEvento()%></td>
    <td><%=r.getFechaEvento()%></td>
    <td><%=r.getNombresUsuario()%> <%=r.getApellidosUsuario()%></td>
    <td><%=r.getEmail()%></td>
    <td><%=r.getNombreTicket()%></td>
    <td><%=r.getCantidad()%></td>
    <td>
      <form method="get" action="<%=request.getContextPath()%>/reservas/eliminar" style="margin:0;display:inline">
        <input type="hidden" name="id" value="<%=r.getIdItem()%>"/>
        <button class="btn btn-danger" type="submit" onclick="return confirm('¿Está seguro de cancelar esta reserva?')">Cancelar</button>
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

