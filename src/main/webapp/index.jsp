<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Barbería Charly</title>

    <style>

        body{
            font-family: Arial, Helvetica, sans-serif;
            background:#f4f4f4;
            margin:0;
            padding:0;
        }

        header{
            background:#222;
            color:white;
            padding:25px;
            text-align:center;
        }

        .contenedor{
            width:80%;
            margin:auto;
            margin-top:40px;
            text-align:center;
        }

        .tarjeta{
            background:white;
            padding:30px;
            border-radius:10px;
            box-shadow:0px 0px 10px rgba(0,0,0,.2);
        }

        h2{
            color:#333;
        }

        p{
            color:#666;
            font-size:18px;
        }

        .boton{

            display:inline-block;
            margin:10px;
            padding:15px 25px;
            background:#1e88e5;
            color:white;
            text-decoration:none;
            border-radius:5px;
            font-weight:bold;

        }

        .boton:hover{

            background:#1565c0;

        }

    </style>

</head>

<body>

<header>

    <h1>Barbería Charly</h1>
    <p>Sistema de Gestión de Clientes y Citas</p>

</header>

<div class="contenedor">

    <div class="tarjeta">

        <h2>Bienvenido</h2>

        <p>
            Este sistema permite registrar clientes,
            agendar citas y consultar la información
            de la Barbería Charly.
        </p>

        <a href="registro.jsp" class="boton">Registrar Cliente</a>

        <a href="citas.jsp" class="boton">Agendar Cita</a>

        <a href="ConsultaServlet" class="boton">Consultar Citas</a>

    </div>

</div>

</body>
</html>