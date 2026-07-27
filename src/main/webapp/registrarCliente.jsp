<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>Registrar Cliente</title>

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

            background:#3498db;
            color:white;
            border:none;
            cursor:pointer;
            font-size:16px;

        }

        input[type=submit]:hover{

            background:#2980b9;

        }

        a{

            text-decoration:none;

        }

    </style>

</head>

<body>

<div class="contenedor">

<h2>Registrar Cliente</h2>

<form action="ClienteServlet" method="post">

    <input type="hidden" name="accion" value="guardar">

    <label>Nombre</label>

    <input type="text" name="nombre" required>

    <label>Apellido</label>

    <input type="text" name="apellido" required>

    <label>Correo</label>

    <input type="email" name="correo" required>

    <label>Teléfono</label>

    <input type="text" name="telefono" required>

    <input type="submit" value="Guardar Cliente">

</form>

<br>

<center>

<a href="index.jsp">Volver al Inicio</a>

</center>

</div>

</body>
</html>
