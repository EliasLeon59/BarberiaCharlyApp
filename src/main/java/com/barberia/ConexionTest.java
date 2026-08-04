package com.barberia;

import com.barberia.Conexion;
import java.sql.Connection;

public class ConexionTest {

    public static void main(String[] args) {

        Connection conexion = Conexion.conectar();

        if (conexion != null) {
            System.out.println("Prueba correcta");
        } else {
            System.out.println("No se pudo conectar");
        }

    }
}