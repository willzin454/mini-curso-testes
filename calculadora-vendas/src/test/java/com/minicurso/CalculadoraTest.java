package com.minicurso;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class CalculadoraTest {

    @Test
    void deveSomarCorretamente() {
        Calculadora calc = new Calculadora();
        assertEquals(10.0, calc.somar(7, 3));
    }

    @Test
    void deveLancarErroDivisaoPorZero() {
        Calculadora calc = new Calculadora();
        assertThrows(IllegalArgumentException.class, () -> calc.dividir(5, 0));
    }
}
