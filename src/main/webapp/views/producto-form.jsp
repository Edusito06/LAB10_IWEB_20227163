<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="com.example.lab6_20227163.beans.Categoria" %>
<!DOCTYPE html>
<html>
<head>
  <title>Crear producto</title>
  <style>
    .form{max-width:500px;margin:20px auto}
    .row{margin-bottom:10px}
    label{display:block;margin-bottom:6px}
    input,select,textarea{width:100%;padding:8px;border:1px solid #ccc;border-radius:4px}
    .btn{background:#388e3c;color:#fff;border:0;padding:8px 12px;border-radius:4px}
  </style>
</head>
<body>
<%@ include file="/views/_navbar.jspf" %>

<div class="form">
  <h2>Nuevo producto</h2>
  <form method="post" action="<%=request.getContextPath()%>/productos/crear">
    <div class="row">
      <label>Categoría</label>
      <select name="id_categoria" required>
        <%
          List<Categoria> cats = (List<Categoria>) request.getAttribute("categorias");
          for(Categoria c: cats){
        %>
        <option value="<%=c.getIdCategoria()%>"><%=c.getNombre()%></option>
        <% } %>
      </select>
    </div>
    <div class="row">
      <label>Nombre</label>
      <input name="nombre" required/>
    </div>
    <div class="row">
      <label>Descripción</label>
      <textarea name="descripcion"></textarea>
    </div>
    <div class="row">
      <label>Precio</label>
      <input name="precio" type="number" step="0.01" min="0" required/>
    </div>
    <div class="row">
      <label>Stock</label>
      <input name="stock" type="number" min="0" required/>
    </div>
    <button class="btn" type="submit">Guardar</button>
  </form>
  </div>

</body>
</html>


