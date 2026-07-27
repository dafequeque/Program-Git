<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>Sistema de Clientes</title>

    <style>

        body{
            font-family: Arial;
            background:#f4f4f4;
            text-align:center;
            margin-top:100px;
        }

        h1{
            color:#2c3e50;
        }

        a{

            text-decoration:none;
            background:#3498db;
            color:white;
            padding:12px 20px;
            border-radius:5px;
            font-size:18px;

        }

        a:hover{

            background:#2980b9;

        }

    </style>

</head>

<body>

    <h1>Sistema de Gestión de Clientes</h1>

    <p>Bienvenido al sistema.</p>

    <br>

    <a href="registrarCliente.jsp">
        Registrar Cliente
    </a>

    <br><br>

    <a href="ClienteServlet?accion=listar">
        Ver Clientes
    </a>

</body>
</html>
