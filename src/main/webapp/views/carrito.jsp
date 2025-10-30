<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="com.example.lab6_20227163.dto.CarritoItemDto" %>
<!DOCTYPE html>
<html>
<head>
  <title>Carrito</title>
  <style>
    table{border-collapse:collapse;width:100%}
    th,td{padding:8px;border-bottom:1px solid #ddd}
  </style>
</head>
<body>
<%@ include file="/views/_navbar.jspf" %>

<table>
  <thead>
    <tr>
      <th>ID</th><th>Producto</th><th>Usuario</th><th>Precio</th><th>Cantidad</th><th>Subtotal</th>
    </tr>
  </thead>
  <tbody>
  <%
    List<CarritoItemDto> items = (List<CarritoItemDto>) request.getAttribute("items");
    java.math.BigDecimal total = java.math.BigDecimal.ZERO;
    for(CarritoItemDto it : items){
      total = total.add(it.getSubtotal());
  %>
    <tr>
      <td><%=it.getIdItem()%></td>
      <td><%=it.getNombreProducto()%></td>
      <td><%=it.getNombreUsuario()%></td>
      <td>S/ <%=it.getPrecioUnit()%></td>
      <td><%=it.getCantidad()%></td>
      <td>S/ <%=it.getSubtotal()%></td>
    </tr>
  <% } %>
  </tbody>
  <tfoot>
    <tr>
      <td colspan="5" style="text-align:right;font-weight:bold">Total</td>
      <td>S/ <%= total %></td>
    </tr>
  </tfoot>
</table>

</body>
</html>


