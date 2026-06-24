# Sistema de Milhas API

Este projeto é uma API RESTful desenvolvida em **Java** utilizando o framework **Spring Boot**. O sistema simula o backend de uma plataforma de emissão de passagens aéreas baseada em milhagem. 

O objetivo principal deste projeto foi aplicar os conceitos de **Programação Orientada a Objetos (POO)** e transicionar a lógica de uma aplicação de console para a arquitetura Web, lidando com requisições HTTP, tráfego de dados em formato JSON e mapeamento de objetos.

## Tecnologias Utilizadas
* **Java 17**
* **Spring Boot** (Spring Web)
* **Maven** (Gerenciamento de dependências)
* **Postman** (Testes de API)

## Funcionalidades Implementadas (Endpoints)

A API possui três rotas principais para gerenciar o fluxo de clientes e viagens:

* `GET /destinos`: Retorna o catálogo completo de viagens disponíveis em formato JSON.
* `POST /cadastrar`: Recebe os dados de um novo cliente (nome e saldo inicial de milhas) e cria a conta no sistema.
* `POST /comprar`: Recebe os dados do cliente, processa a regra de negócio (validação de saldo vs. preço da passagem) e efetua a emissão do bilhete, retornando o recibo e o saldo atualizado.

## Exemplo de Uso (JSON)

Para realizar a compra na rota `/comprar` ou o cadastro na rota `/cadastrar`, o corpo da requisição deve ser enviado no seguinte formato:

{
  "nome": "Kaio",
  "saldoDeMilhas": 100000
}

## 👨‍💻 Desenvolvido por
Kaio Marques
