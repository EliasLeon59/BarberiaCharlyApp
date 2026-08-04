<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Agendar Cita</title>

    <style>

        body{
            font-family: Arial;
            background:#f4f4f4;
        }

        .contenedor{
            width:550px;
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

        input, select{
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

<h2>Agendar Cita</h2>

<form action="CitaServlet" method="post">

<label>Nombre del Cliente:</label>

<input type="text" name="cliente">

<label>Fecha:</label>

<input type="date" name="fecha">

<label>Hora:</label>

<input type="time" name="hora">

<label>Servicio:</label>

<select name="servicio">
    <option>Corte de Cabello</option>
    <option>Arreglo de Barba</option>
    <option>Corte + Barba</option>
</select>

<input type="submit" value="Guardar Cita">

</form>

<br>

<a href="index.jsp">← Regresar al inicio</a>

</div>

</body>
</html>