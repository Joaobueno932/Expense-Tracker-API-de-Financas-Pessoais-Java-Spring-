## Expense Tracker – API de Finanças Pessoais (Java + Spring)

## Visão Geral

API para controle de despesas e receitas com categorias e relatórios.

## Funcionalidades

* CRUD de transações e categorias
* Saldo por período
* Relatórios por categoria
* Exportação CSV

## Tecnologias Utilizadas

* Java 21
* Spring Boot 3
* Spring Data JPA
* PostgreSQL
* MapStruct
* OpenAPI

## Pré-requisitos

* JDK 21
* Docker
* Maven

## Como Executar

```bash
git clone https://github.com/seu-usuario/expense-tracker-java.git
cd expense-tracker-java
docker compose up -d
mvn spring-boot:run
```

## Scripts Disponíveis

* `mvn spring-boot:run`
* `mvn test`
* `mvn package`

## Estrutura do Projeto

```
src/main/java/.../transaction/
src/main/java/.../category/
src/main/java/.../report/
```

## Habilidades Demonstradas

* Regras de negócio financeiras
* Agregações e consultas
* Exportação de dados
