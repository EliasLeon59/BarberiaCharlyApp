<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Consulta de Citas</title>

    <style>

        body{
            font-family: Arial;
            background:#f4f4f4;
        }

        .contenedor{
            width:700px;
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

        table{
            width:100%;
            border-collapse:collapse;
            margin-top:20px;
        }

        th, td{
            border:1px solid #ccc;
            padding:10px;
            text-align:center;
        }

        th{
            background:#222;
            color:white;
        }

        a{
            text-decoration:none;
        }

    </style>

</head>

<body>

<div class="contenedor">

<h2>Citas Programadas</h2>

<table>

<tr>
    <th>Cliente</th>
    <th>Fecha</th>
    <th>Hora</th>
    <th>Servicio</th>
</tr>

<tr>
    <td>Ejemplo</td>
    <td>2026-08-05</td>
    <td>10:00</td>
    <td>Corte de Cabello</td>
</tr>

</table>

<br>

<a href="index.jsp">← Regresar al inicio</a>

</div>

</body>
</html>