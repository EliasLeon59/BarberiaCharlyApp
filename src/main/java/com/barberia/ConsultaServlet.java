package com.barberia;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet(name = "ConsultaServlet", urlPatterns = {"/ConsultaServlet"})
public class ConsultaServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        response.setContentType("text/html;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");


        try (PrintWriter out = response.getWriter()) {


            Connection conexion = Conexion.conectar();


            String sql = "SELECT * FROM citas";


            PreparedStatement ps = conexion.prepareStatement(sql);


            ResultSet rs = ps.executeQuery();


            out.println("<html>");
            out.println("<head>");
            out.println("<title>Consulta de Citas</title>");


            out.println("<style>");

            out.println("body{");
            out.println("font-family:Arial;");
            out.println("background:#f4f4f4;");
            out.println("}");

            out.println(".contenedor{");
            out.println("width:700px;");
            out.println("margin:auto;");
            out.println("margin-top:40px;");
            out.println("background:white;");
            out.println("padding:25px;");
            out.println("border-radius:10px;");
            out.println("box-shadow:0 0 10px gray;");
            out.println("}");

            out.println("h2{");
            out.println("text-align:center;");
            out.println("}");

            out.println("table{");
            out.println("width:100%;");
            out.println("border-collapse:collapse;");
            out.println("margin-top:20px;");
            out.println("}");

            out.println("th,td{");
            out.println("border:1px solid #ccc;");
            out.println("padding:10px;");
            out.println("text-align:center;");
            out.println("}");

            out.println("th{");
            out.println("background:#1e88e5;");
            out.println("color:white;");
            out.println("}");

            out.println("a{");
            out.println("text-decoration:none;");
            out.println("}");

            out.println("</style>");


            out.println("</head>");


            out.println("<body>");


            out.println("<div class='contenedor'>");


            out.println("<h2>Citas Programadas</h2>");


            out.println("<table>");


            out.println("<tr>");
            out.println("<th>Cliente</th>");
            out.println("<th>Fecha</th>");
            out.println("<th>Hora</th>");
            out.println("<th>Servicio</th>");
            out.println("</tr>");



            while(rs.next()){


                out.println("<tr>");

                out.println("<td>" + rs.getString("nombre_cliente") + "</td>");

                out.println("<td>" + rs.getString("fecha") + "</td>");

                out.println("<td>" + rs.getString("hora") + "</td>");

                out.println("<td>" + rs.getString("servicio") + "</td>");

                out.println("</tr>");

            }



            out.println("</table>");


            out.println("<br>");


            out.println("<a href='index.jsp'>← Regresar al inicio</a>");


            out.println("</div>");


            out.println("</body>");


            out.println("</html>");



        } catch(Exception e){

            response.getWriter().println(
                "Error al consultar citas: " + e.getMessage()
            );

        }


    }

}