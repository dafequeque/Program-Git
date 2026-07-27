<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.sistemaclientes.modelo.Cliente"%>

<%
    Cliente cliente = (Cliente) request.getAttribute("cliente");
%>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>Editar Cliente</title>

    <style>

        body{
            font-family: Arial;
            background:#f2f2f2;
        }

        .contenedor{

            width:450px;
            margin:40px auto;
            background:white;
            padding:20px;
            border-radius:10px;
            box-shadow:0px 0px 10px gray;

        }

        h2{

            text-align:center;
            color:#2c3e50;

        }

        label{

            font-weight:bold;

        }

        input{

            width:100%;
            padding:10px;
            margin-top:5px;
            margin-bottom:15px;

        }

        input[type=submit]{

            background:#27ae60;
            color:white;
            border:none;
            cursor:pointer;
            font-size:16px;

        }

        input[type=submit]:hover{

            background:#1e8449;

        }

        a{

            text-decoration:none;

        }

    </style>

</head>

<body>

<div class="contenedor">

<h2>Editar Cliente</h2>

<form action="ClienteServlet" method="post">

    <input type="hidden" name="accion" value="actualizar">

    <input type="hidden" name="id" value="<%=cliente.getId()%>">

    <label>Nombre</label>

    <input type="text" name="nombre"
           value="<%=cliente.getNombre()%>" required>

    <label>Apellido</label>

    <input type="text" name="apellido"
           value="<%=cliente.getApellido()%>" required>

    <label>Correo</label>

    <input type="email" name="correo"
           value="<%=cliente.getCorreo()%>" required>

    <label>Teléfono</label>

    <input type="text" name="telefono"
           value="<%=cliente.getTelefono()%>" required>

    <input type="submit" value="Actualizar Cliente">

</form>

<br>

<center>

<a href="ClienteServlet?accion=listar">

Volver al listado

</a>

</center>

</div>

</body>
</html>
