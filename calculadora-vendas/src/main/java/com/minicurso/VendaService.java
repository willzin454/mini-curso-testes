package com.minicurso;

public class VendaService {
    private final Calculadora calculadora;
    private final DescontoService descontoService;

    public VendaService() {
        this.calculadora = new Calculadora();
        this.descontoService = new DescontoService();
    }

    public double calcularVenda(double valorProduto, int quantidade, double desconto, double frete) {
        double subtotal = calculadora.multiplicar(valorProduto, quantidade);
        double valorComDesconto = descontoService.aplicarDesconto(subtotal, desconto);
        return calculadora.somar(valorComDesconto, frete);
    }
}
