<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Login</title>
  <style>
    body{font-family:Arial,Helvetica,sans-serif;background:#f6f6f6;margin:0}
    .card{max-width:380px;margin:80px auto;background:#fff;padding:24px;border-radius:8px;box-shadow:0 2px 8px rgba(0,0,0,.1)}
    .row{margin-bottom:12px}
    label{display:block;margin-bottom:6px}
    input{width:100%;padding:10px;border:1px solid #ccc;border-radius:6px}
    .btn{width:100%;background:#1976d2;color:#fff;border:0;padding:10px;border-radius:6px;cursor:pointer}
    .error{color:#c62828;margin-bottom:10px}
  </style>
  <script>
    // Usuario demo: admin@demo.com / 123
  </script>
  </head>
<body>
<div class="card">
  <h2 style="margin-top:0">Iniciar sesión</h2>
  <% String error = (String) request.getAttribute("error"); if (error != null) { %>
    <div class="error"><%= error %></div>
  <% } %>
  <form method="post" action="<%=request.getContextPath()%>/login">
    <div class="row">
      <label for="email">Correo</label>
      <input id="email" name="email" type="email" required value="admin@demo.com"/>
    </div>
    <div class="row">
      <label for="password">Contraseña</label>
      <input id="password" name="password" type="password" required value="123"/>
    </div>
    <button class="btn" type="submit">Entrar</button>
  </form>
</div>
</body>
</html>


