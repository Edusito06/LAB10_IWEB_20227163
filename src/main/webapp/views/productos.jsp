<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="com.example.lab6_20227163.dto.ProductoListaDto" %>
<!DOCTYPE html>
<html>
<head>
  <title>Productos</title>
  <style>
    table{border-collapse:collapse;width:100%}
    th,td{padding:8px;border-bottom:1px solid #ddd}
    .btn{background:#1976d2;color:#fff;padding:6px 10px;border-radius:4px;text-decoration:none}
    .toolbar{margin:10px 0}
  </style>
</head>
<body>
<%@ include file="/views/_navbar.jspf" %>

<div class="toolbar">
  <a class="btn" href="<%=request.getContextPath()%>/productos/crear">Crear producto</a>
  <a class="btn" href="<%=request.getContextPath()%>/carrito">Ver carrito</a>
  </div>

<table>
  <thead>
  <tr>
    <th>ID</th><th>Nombre</th><th>Categoría</th><th>Precio</th><th>Stock disp.</th><th></th>
  </tr>
  </thead>
  <tbody>
  <%
    List<ProductoListaDto> productos = (List<ProductoListaDto>) request.getAttribute("productos");
    for(ProductoListaDto p : productos){
  %>
  <tr>
    <td><%=p.getId()%></td>
    <td><%=p.getNombre()%></td>
    <td><%=p.getCategoriaNombre()%></td>
    <td>S/ <%=p.getPrecio()%></td>
    <td><%=p.getStockDisponible()%></td>
    <td>
      <form method="post" action="<%=request.getContextPath()%>/productos/add" style="margin:0">
        <input type="hidden" name="id" value="<%=p.getId()%>"/>
        <button class="btn" type="submit" <%= p.getStockDisponible()<=0?"disabled":"" %>>Añadir</button>
      </form>
    </td>
  </tr>
  <% } %>
  </tbody>
</table>

</body>
</html>


