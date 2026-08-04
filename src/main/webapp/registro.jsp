<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registro de Clientes</title>

    <style>

        body{
            font-family: Arial;
            background:#f4f4f4;
        }

        .contenedor{
            width:500px;
            margin:auto;
            margin-top:40px;
            background:white;
            padding:25px;
            border-radius:10px;
            box-shadow:0 0 10px gray;
        }

        h2{
            text-align:center;
        }

        input{
            width:100%;
            padding:10px;
            margin-top:10px;
            margin-bottom:15px;
        }

        input[type=submit]{

            background:#1e88e5;
            color:white;
            border:none;
            cursor:pointer;

        }

        a{

            text-decoration:none;

        }

    </style>

</head>

<body>

<div class="contenedor">

<h2>Registrar Cliente</h2>

<form action="RegistroServlet" method="post">

<label>Nombre:</label>

<input type="text" name="nombre">

<label>Teléfono:</label>

<input type="text" name="telefono">

<input type="submit" value="Guardar">

</form>

<br>

<a href="index.jsp">← Regresar al inicio</a>

</div>

</body>
</html>