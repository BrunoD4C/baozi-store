# Baozi Store — API REST

Projeto desenvolvido para a atividade prática da disciplina de Desenvolvimento Web Back-End do Centro Universitário Internacional UNINTER.

## Objetivo

Desenvolver uma API REST para uma loja fictícia de pães chineses, permitindo o gerenciamento de clientes, produtos e pedidos.

## Tecnologias utilizadas

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- Banco de dados H2
- Maven
- Eclipse IDE
- Postman

## Funcionalidades

- Cadastro de clientes, produtos e pedidos.
- Listagem geral dos registros.
- Consulta de registros por ID.
- Exclusão de registros.
- Relacionamento entre clientes, produtos e pedidos.

## Endpoints da API

| Método | Endpoint | Funcionalidade |
|---|---|---|
| POST | /clientes | Cadastrar cliente |
| GET | /clientes | Listar clientes |
| GET | /clientes/{id} | Consultar cliente |
| DELETE | /clientes/{id} | Excluir cliente |
| POST | /produtos | Cadastrar produto |
| GET | /produtos | Listar produtos |
| GET | /produtos/{id} | Consultar produto |
| DELETE | /produtos/{id} | Excluir produto |
| POST | /pedidos | Cadastrar pedido |
| GET | /pedidos | Listar pedidos |
| GET | /pedidos/{id} | Consultar pedido |
| DELETE | /pedidos/{id} | Excluir pedido |

## Como executar

1. Possuir o Java JDK 21 instalado.
2. Baixar ou clonar o repositório.
3. Importar o projeto como um projeto Maven na IDE.
4. Executar a classe BaoziStoreApplication.java.
5. Acessar a API pelo endereço http://localhost:8080.

O banco de dados H2 funciona em memória e é configurado automaticamente durante a inicialização da aplicação.

## Testes

Os endpoints foram testados utilizando o Postman, verificando as operações de cadastro, listagem, consulta por ID e exclusão.
