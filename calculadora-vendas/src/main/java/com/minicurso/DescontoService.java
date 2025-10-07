package com.minicurso;

public class DescontoService {

    public double aplicarDesconto(double valor, double percentual) {
        if (percentual < 0 || percentual > 100)
            throw new IllegalArgumentException("Percentual inválido");
        return valor - (valor * percentual / 100);
    }
}
