<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Crear Evento</title>
  <style>
    body{font-family:Arial,sans-serif;max-width:600px;margin:20px auto;padding:20px}
    .form-group{margin-bottom:15px}
    label{display:block;margin-bottom:5px;font-weight:bold}
    input[type="text"],input[type="date"],textarea{width:100%;padding:8px;border:1px solid #ddd;border-radius:4px;box-sizing:border-box}
    textarea{height:100px;resize:vertical}
    .btn{background:#1976d2;color:#fff;padding:8px 16px;border-radius:4px;text-decoration:none;border:none;cursor:pointer;margin-right:10px}
    .btn-secondary{background:#757575}
    .error{color:#d32f2f;margin:10px 0}
  </style>
</head>
<body>
<%@ include file="/views/_navbar.jspf" %>

<h2>Crear Evento</h2>

<% if (request.getAttribute("error") != null) { %>
  <div class="error"><%= request.getAttribute("error") %></div>
<% } %>

<form method="post" action="<%=request.getContextPath()%>/eventos/crear">
  <div class="form-group">
    <label for="titulo">Título:</label>
    <input type="text" id="titulo" name="titulo" required>
  </div>
  
  <div class="form-group">
    <label for="descripcion">Descripción:</label>
    <textarea id="descripcion" name="descripcion"></textarea>
  </div>
  
  <div class="form-group">
    <label for="fecha">Fecha:</label>
    <input type="date" id="fecha" name="fecha" required>
  </div>
  
  <div class="form-group">
    <label for="lugar">Lugar:</label>
    <input type="text" id="lugar" name="lugar" required>
  </div>
  
  <button type="submit" class="btn">Crear</button>
  <a href="<%=request.getContextPath()%>/eventos" class="btn btn-secondary">Cancelar</a>
</form>

</body>
</html>

