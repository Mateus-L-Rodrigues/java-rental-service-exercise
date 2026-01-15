# 🚗 Java Rental Service Exercise

Este projeto é um **exercício de estudo em Java** utilizando uma arquitetura em camadas, com pacotes `application`, `entities` e `services`.

## 📖 Descrição
O objetivo do exercício é simular um sistema de aluguel de carros, aplicando conceitos de:
- Criação de classes e objetos
- Composição entre entidades
- Serviços para cálculo de impostos e geração de faturas
- Organização do código em pacotes

## 🗂️ Estrutura do projeto
- **Application**
  - `Program.java` → Classe principal para executar o exercício
- **Entities**
  - `CarRental.java` → Representa o aluguel de um carro
  - `Veichle.java` → Representa o veículo alugado
  - `Invoice.java` → Representa a fatura gerada
- **Services**
  - `RentalService.java` → Serviço responsável por processar o aluguel e gerar a fatura
  - `BrasilTaxServices.java` → Serviço de cálculo de impostos

## 🚀 Como executar
1. Compile o projeto:
   javac src/application/Program.java
