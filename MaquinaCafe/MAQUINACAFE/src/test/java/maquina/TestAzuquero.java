package maquina;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class TestAzuquero {
    Azucarero azuquero;

    @Before
    public void setUp() {
        azuquero = new Azucarero(10);
    }

    @Test
    public void deberiadevolverVerdaderoSiHaySuficienteAzucarEnElAzuquero() {
        assertEquals(true, azuquero.hasAzucar(5));
        assertEquals(true, azuquero.hasAzucar(10));
    }

    @Test
    public void deberiadevolverFalsoPorqueNoHaySuficienteAzucarEnElAzuquero() {
        assertEquals(false, azuquero.hasAzucar(15));
    }

    @Test
    public void deberiaRestarAzucarAlAzuquero() {
        azuquero.giveAzucar(5);
        assertEquals(5, azuquero.getCantidadAzucar());
        azuquero.giveAzucar(2);
        assertEquals(3, azuquero.getCantidadAzucar());
    }
}
