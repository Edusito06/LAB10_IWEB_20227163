<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="com.example.lab6_20227163.dto.EventoListaDto" %>
<!DOCTYPE html>
<html>
<head>
  <title>Eventos</title>
  <style>
    table{border-collapse:collapse;width:100%}
    th,td{padding:8px;border-bottom:1px solid #ddd;text-align:center}
    .btn{background:#1976d2;color:#fff;padding:6px 10px;border-radius:4px;text-decoration:none;border:none;cursor:pointer}
    .btn-danger{background:#d32f2f}
    .toolbar{margin:10px 0}
    .error{color:#d32f2f;margin:10px 0}
  </style>
</head>
<body>
<%@ include file="/views/_navbar.jspf" %>

<div class="toolbar">
  <a class="btn" href="<%=request.getContextPath()%>/eventos/crear">Añadir Evento</a>
</div>

<% if (request.getAttribute("error") != null) { %>
  <div class="error"><%= request.getAttribute("error") %></div>
<% } %>

<table>
  <thead>
  <tr>
    <th>Título</th><th>Descripción</th><th>Fecha</th><th>Lugar</th><th>Acción</th>
  </tr>
  </thead>
  <tbody>
  <%
    List<EventoListaDto> eventos = (List<EventoListaDto>) request.getAttribute("eventos");
    if (eventos != null) {
      for(EventoListaDto e : eventos){
  %>
  <tr>
    <td><%=e.getTitulo()%></td>
    <td><%=e.getDescripcion() != null ? e.getDescripcion() : ""%></td>
    <td><%=e.getFecha()%></td>
    <td><%=e.getLugar()%></td>
    <td>
      <form method="get" action="<%=request.getContextPath()%>/eventos/eliminar" style="margin:0;display:inline">
        <input type="hidden" name="id" value="<%=e.getIdEvento()%>"/>
        <button class="btn btn-danger" type="submit" onclick="return confirm('¿Está seguro de eliminar este evento?')">Eliminar</button>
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

