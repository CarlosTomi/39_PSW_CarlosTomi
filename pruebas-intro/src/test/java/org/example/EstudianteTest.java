package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EstudianteTest {

    private final Estudiante estudiante = new Estudiante();

    // pruebas para calcularPromedio()

    @Test
    void debeCalcularPromedioCorrectamenteCaso1() {
        double promedio = estudiante.calcularPromedio(15, 14, 16);
        System.out.println("Caso 1 - Promedio obtenido: " + promedio);
        assertEquals(15.0, promedio, "El promedio de 15, 14 y 16 debe ser exactamente 15.0");
    }

    @Test
    void debeCalcularPromedioCorrectamenteCaso2() {
        double promedio = estudiante.calcularPromedio(10, 12, 14);
        System.out.println("Caso 2 - Promedio obtenido: " + promedio);
        assertEquals(12.0, promedio, "El promedio de 10, 12 y 14 debe ser exactamente 12.0");
    }

    @Test
    void debeCalcularPromedioCorrectamenteCaso3() {
        double promedio = estudiante.calcularPromedio(20, 18, 16);
        System.out.println("Casso 3 - Promedio obtenido: " + promedio);
        assertEquals(18.0, promedio, "El promedio de 20, 18 y 16 debe ser exactamente 18.0");
    }

    // PRUEBAS PARA estaAprobado()

    @Test
    void debeEstarAprobadoConPromedioAlto() {
        boolean aprobado = estudiante.estaAprobado(15);
        System.out.println("Validando nota 15 -> ¿Aprobado?: " + aprobado);
        assertTrue(aprobado, "Un promedio de 15 debería resultar en aprobado (true)");
    }

    @Test
    void debeEstarAprobadoEnElLimite() {
        boolean aprobado = estudiante.estaAprobado(13);
        System.out.println("Validando nota límite 13 -> ¿Aprobado?: " + aprobado);
        assertTrue(aprobado, "El límite exacto de 13 debería resultar en aprobado (true)");
    }

    @Test
    void debeEstarDesaprobadoPorDebajoDelLimite() {
        boolean aprobado = estudiante.estaAprobado(10);
        System.out.println("Validando nota 10 -> ¿Aprobado?: " + aprobado);
        assertFalse(aprobado, "Un promedio de 10 debería resultar en desaprobado (false)");
    }

    @Test
    void debeEstarDesaprobadoConNotaBaja() {
        boolean aprobado = estudiante.estaAprobado(5);
        System.out.println("Validando nota 5 -> ¿Aprobado?: " + aprobado);
        assertFalse(aprobado, "Un promedio de 5 debería resultar en desaprobado (false)");
    }

    // ovtavo caso: pruebas con lso decimales periodicos (10, 10, 11  PROMEDIO -> 10.3333...)
    @Test
    void debeManejarCorrectamentePromediosConDecimalesPeriodicos() {
        double promedioCalculado = estudiante.calcularPromedio(10, 10, 11);
        System.out.println("Validando octavo caso - Promedio periódico: " + promedioCalculado);

        // el '0.01' es el minimo de tolerancia necesario al comparar decimales en junit
        assertEquals(10.33, promedioCalculado, 0.01, "El promedio periódico de 10, 10 y 11 debe ser aprox 10.33");

        boolean aprobado = estudiante.estaAprobado(promedioCalculado);
        assertFalse(aprobado, "Un promedio periódico de 10.33 debe dar desaprobado (false)");
    }
}