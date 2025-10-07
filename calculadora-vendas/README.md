# 🧩 Mini-Curso: Testes Unitários, de Integração e E2E com Java e JUnit

Este projeto demonstra a aplicação prática dos três níveis de testes de software usando **Java + JUnit 5**, em um sistema simples de **calculadora de vendas**.

## ⚙️ Tecnologias
- Java 17+
- Maven
- JUnit 5

## 📁 Estrutura
- `Calculadora.java` → operações básicas (teste unitário)
- `DescontoService.java` → aplica desconto (teste de integração)
- `VendaService.java` → simula venda completa (teste E2E)

## 🧪 Tipos de Teste

| Tipo | Verifica | Exemplo |
|------|-----------|----------|
| **Unitário** | Funções isoladas | `CalculadoraTest` |
| **Integração** | Comunicação entre classes | `IntegracaoDescontoTest` |
| **E2E (ponta a ponta)** | Todo o fluxo da venda | `E2EVendaTest` |

## ▶️ Executar os testes
```bash
mvn test