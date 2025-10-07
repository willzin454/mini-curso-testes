package com.minicurso;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class E2EVendaTest {

    @Test
    void deveSimularVendaCompleta() {
        VendaService venda = new VendaService();

        double total = venda.calcularVenda(50.0, 3, 10.0, 20.0);
        // 50 * 3 = 150
        // -10% = 135
        // + 20 frete = 155

        assertEquals(155.0, total);
    }
}
