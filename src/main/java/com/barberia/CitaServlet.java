package com.barberia;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet(name = "CitaServlet", urlPatterns = {"/CitaServlet"})
public class CitaServlet extends HttpServlet {


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
request.setCharacterEncoding("UTF-8");

        String cliente = request.getParameter("cliente");
        String fecha = request.getParameter("fecha");
        String hora = request.getParameter("hora");
        String servicio = request.getParameter("servicio");


        response.setContentType("text/html;charset=UTF-8");


        try (PrintWriter out = response.getWriter()) {


            Connection conexion = Conexion.conectar();


            String sql = "INSERT INTO citas(nombre_cliente, fecha, hora, servicio) VALUES (?, ?, ?, ?)";


            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, cliente);
            ps.setString(2, fecha);
            ps.setString(3, hora);
            ps.setString(4, servicio);


            ps.executeUpdate();


            out.println("<h2>Cita registrada correctamente</h2>");
            out.println("<a href='index.jsp'>Volver al inicio</a>");


        } catch(Exception e){

            response.getWriter().println(
                "Error al registrar cita: " + e.getMessage()
            );

        }

    }

}