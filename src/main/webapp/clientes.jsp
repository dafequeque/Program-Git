<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.sistemaclientes.modelo.Cliente"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Lista de Clientes</title>

<style>

body{
    font-family: Arial;
    background:#f2f2f2;
}

h2{
    text-align:center;
}

table{

    width:90%;
    margin:auto;
    border-collapse:collapse;
    background:white;

}

th{

    background:#3498db;
    color:white;
    padding:10px;

}

td{

    padding:10px;
    border:1px solid #ccc;
    text-align:center;

}

a{

    text-decoration:none;
    color:blue;

}

.boton{

    display:block;
    width:180px;
    margin:20px auto;
    text-align:center;
    padding:10px;
    background:#2ecc71;
    color:white;
    border-radius:5px;

}

</style>

</head>

<body>

<h2>Listado de Clientes</h2>

<a class="boton" href="registrarCliente.jsp">
Registrar Nuevo Cliente
</a>

<table>

<tr>

<th>ID</th>
<th>Nombre</th>
<th>Apellido</th>
<th>Correo</th>
<th>Teléfono</th>
<th>Editar</th>
<th>Eliminar</th>

</tr>

<%

List<Cliente> lista=(List<Cliente>)request.getAttribute("clientes");

if(lista!=null){

for(Cliente c:lista){

%>

<tr>

<td><%=c.getId()%></td>

<td><%=c.getNombre()%></td>

<td><%=c.getApellido()%></td>

<td><%=c.getCorreo()%></td>

<td><%=c.getTelefono()%></td>

<td>

<a href="ClienteServlet?accion=editar&id=<%=c.getId()%>">

Editar

</a>

</td>

<td>

<a href="ClienteServlet?accion=eliminar&id=<%=c.getId()%>">

Eliminar

</a>

</td>

</tr>

<%

}

}

%>

</table>

<br>

<center>

<a href="index.jsp">

Volver al inicio

</a>

</center>

</body>
</html>