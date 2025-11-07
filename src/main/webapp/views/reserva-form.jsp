<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="com.example.lab6_20227163.beans.Usuario" %>
<%@ page import="com.example.lab6_20227163.dto.EventoListaDto" %>
<%@ page import="com.example.lab6_20227163.dto.TicketListaDto" %>
<!DOCTYPE html>
<html>
<head>
  <title>Añadir Reserva</title>
  <style>
    body{font-family:Arial,sans-serif;max-width:600px;margin:20px auto;padding:20px}
    .form-group{margin-bottom:15px}
    label{display:block;margin-bottom:5px;font-weight:bold}
    input[type="number"],select{width:100%;padding:8px;border:1px solid #ddd;border-radius:4px;box-sizing:border-box}
    .btn{background:#1976d2;color:#fff;padding:8px 16px;border-radius:4px;text-decoration:none;border:none;cursor:pointer;margin-right:10px}
    .btn-secondary{background:#757575}
    .error{color:#d32f2f;margin:10px 0}
  </style>
</head>
<body>
<%@ include file="/views/_navbar.jspf" %>

<h2>Añadir Reserva</h2>

<% if (request.getAttribute("error") != null) { %>
  <div class="error"><%= request.getAttribute("error") %></div>
<% } %>

<form method="post" action="<%=request.getContextPath()%>/reservas/crear">
  <div class="form-group">
    <label for="id_usuario">Usuario:</label>
    <select id="id_usuario" name="id_usuario" required>
      <option value="">Seleccione un usuario</option>
      <%
        List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");
        if (usuarios != null) {
          for(Usuario u : usuarios){
      %>
      <option value="<%=u.getIdUsuario()%>"><%=u.getNombres()%> <%=u.getApellidos()%> (<%=u.getEmail()%>)</option>
      <% 
          }
        }
      %>
    </select>
  </div>
  
  <div class="form-group">
    <label for="id_ticket_tipo">Tipo de Ticket:</label>
    <select id="id_ticket_tipo" name="id_ticket_tipo" required>
      <option value="">Seleccione un tipo de ticket</option>
      <%
        List<TicketListaDto> tickets = (List<TicketListaDto>) request.getAttribute("tickets");
        if (tickets != null) {
          for(TicketListaDto t : tickets){
      %>
      <option value="<%=t.getIdTicketTipo()%>"><%=t.getNombreTicket()%> - <%=t.getTituloEvento()%> (Cupo: <%=t.getCupoDisponible()%>)</option>
      <% 
          }
        }
      %>
    </select>
  </div>
  
  <div class="form-group">
    <label for="cantidad">Cantidad:</label>
    <input type="number" id="cantidad" name="cantidad" min="1" required>
  </div>
  
  <button type="submit" class="btn">Crear</button>
  <a href="<%=request.getContextPath()%>/reservas" class="btn btn-secondary">Cancelar</a>
</form>

</body>
</html>

