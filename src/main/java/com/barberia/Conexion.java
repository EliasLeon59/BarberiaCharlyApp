package com.barberia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

   private static final String URL = "jdbc:mysql://localhost:3306/barberia_charly?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "Imc@2026";

    public static Connection conectar() {

        Connection conexion = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(URL, USER, PASSWORD);

          System.out.println("Conexion exitosa a la base de datos");
        } catch (Exception e) {

            e.printStackTrace();

        }

        return conexion;
    }
}