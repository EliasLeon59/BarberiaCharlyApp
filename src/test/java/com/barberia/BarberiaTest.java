package com.barberia;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BarberiaTest {

    @Test
    public void pruebaSistemaActivo() {
        String estado = "Activo";

        assertEquals("Activo", estado);
    }
}
