package com.minicurso;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class IntegracaoDescontoTest {

    @Test
    void deveAplicarDescontoNaIntegracao() {
        Calculadora calc = new Calculadora();
        DescontoService desconto = new DescontoService();

        double subtotal = calc.multiplicar(100.0, 2); // 200
        double valorFinal = desconto.aplicarDesconto(subtotal, 10); // -10%

        assertEquals(180.0, valorFinal);
    }
}
