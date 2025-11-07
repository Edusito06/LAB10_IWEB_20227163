<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="com.example.lab6_20227163.dto.EventoListaDto" %>
<!DOCTYPE html>
<html>
<head>
  <title>Crear Tipo de Ticket</title>
  <style>
    body{font-family:Arial,sans-serif;max-width:600px;margin:20px auto;padding:20px}
    .form-group{margin-bottom:15px}
    label{display:block;margin-bottom:5px;font-weight:bold}
    input[type="text"],input[type="number"],select{width:100%;padding:8px;border:1px solid #ddd;border-radius:4px;box-sizing:border-box}
    .btn{background:#1976d2;color:#fff;padding:8px 16px;border-radius:4px;text-decoration:none;border:none;cursor:pointer;margin-right:10px}
    .btn-secondary{background:#757575}
    .error{color:#d32f2f;margin:10px 0}
  </style>
</head>
<body>
<%@ include file="/views/_navbar.jspf" %>

<h2>Crear tipo de ticket</h2>

<% if (request.getAttribute("error") != null) { %>
  <div class="error"><%= request.getAttribute("error") %></div>
<% } %>

<form method="post" action="<%=request.getContextPath()%>/tickets/crear">
  <div class="form-group">
    <label for="id_evento">Evento:</label>
    <select id="id_evento" name="id_evento" required>
      <option value="">Seleccione un evento</option>
      <%
        List<EventoListaDto> eventos = (List<EventoListaDto>) request.getAttribute("eventos");
        if (eventos != null) {
          for(EventoListaDto e : eventos){
      %>
      <option value="<%=e.getIdEvento()%>"><%=e.getTitulo()%></option>
      <% 
          }
        }
      %>
    </select>
  </div>
  
  <div class="form-group">
    <label for="nombre">Nombre:</label>
    <input type="text" id="nombre" name="nombre" required>
  </div>
  
  <div class="form-group">
    <label for="precio">Precio:</label>
    <input type="number" id="precio" name="precio" step="0.01" min="0" required>
  </div>
  
  <div class="form-group">
    <label for="cupo_total">Cupo Total:</label>
    <input type="number" id="cupo_total" name="cupo_total" min="0" required>
  </div>
  
  <div class="form-group">
    <label for="cupo_disponible">Cupo Disponible:</label>
    <input type="number" id="cupo_disponible" name="cupo_disponible" min="0" required>
  </div>
  
  <button type="submit" class="btn">Crear</button>
  <a href="<%=request.getContextPath()%>/tickets" class="btn btn-secondary">Cancelar</a>
</form>

</body>
</html>

