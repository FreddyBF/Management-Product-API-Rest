# Projecto API RESTful de Produtos - Spring Boot

![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-336791?style=for-the-badge&logo=postgresql&logoColor=white)
![Status](https://img.shields.io/badge/Status-Concluído-brightgreen?style=for-the-badge)


# Projeto API RESTful de Produtos - Spring Boot
Uma API RESTful simples, moderna e robusta para gerenciamento de produtos, desenvolvida com **Spring Boot 4.0.0** (Java 21+).

O projeto segue boas práticas de arquitectura em Camadas, separação de responsabilidades, tratamento de erros padronizado, paginação e validações.

## 🚀 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 4.0.0**
- **Spring Data JPA** (Hibernate)
- **Spring Web**
- **Jakarta Validation**
- **UUID** como ID primário
- **H2 Database** (em memória para desenvolvimento) ou PostgreSQL/MySQL em produção
- **Lombok** (opcional, mas recomendado para reduzir boilerplate)

## 🛠 Funcionalidades Implementadas

- CRUD completo de produtos
- Busca por nome (case-insensitive, com suporte a paginação)
- Listagem paginada
- Validação de entrada (Bean Validation)
- Tratamento global de exceções com respostas padronizadas
- Mapeamento DTO ↔ Entity
- Respostas JSON consistentes e limpas

## 📋 Endpoints da API

Base URL: `/api/v1/products`

| Método | Endpoint              | Descrição                          | Parâmetros / Body                          |
|--------|-----------------------|------------------------------------|--------------------------------------------|
| POST   | `/`                   | Criar novo producto                 | Body: `RequestProductDTO`                  |
| GET    | `/`                   | Listar todos (paginado)            | `?page=0&size=10`                          |
| GET    | `/search`             | Buscar por nome (paginado)         | `?name=termo&page=0&size=10`                |
| GET    | `/{id}`               | Buscar por ID                      | Path: UUID                                 |
| PUT    | `/{id}`               | Actualizar producto (parcial)        | Path: UUID + Body: `RequestProductDTO`     |
| DELETE | `/{id}`               | Excluir producto                    | Path: UUID                                 |

### Exemplo de Request (POST)

```json
{
  "name": "Notebook Dell",
  "price": 4599.90
}

```

### Exemplo de Response (POST)

```json
{
  "idProduct": "3fa85f64-5717-4562-b3fc-2c963f66afa6",
  "name": "Notebook Dell",
  "price": 4599.90
}

```

## 🗂 Estrutura do Projeto


```bash

src/main/java/com.seunome.projeto/
├── config/          → Configurações (BeanConfig)
├── controllers/     → Controllers REST
├── dtos/            → DTOs de request e response
├── exceptions/      → Excepções customizadas e handler global
├── mapper/          → Mapeamento manual (pode ser substituído por MapStruct ou ModelMapper)
├── model/           → Entidade JPA (ProductModel)
├── repositories/    → Repositórios Spring Data JPA
├── services/        → Lógica de negócio
└── ProjetoApplication.java
```



## ⚙ Configuração e Execução

### Pré-requisitos

- JDK 21+
- Maven

### Rodar o projeto

```bash
./mvnw spring-boot:run

```
- A API ficará disponível em: 
```bash
http://localhost:8080/api/v1/products 
``` 
Banco H2 em memória: console disponível em 
```bash 
http://localhost:8080/h2-console

```

## 🤝 Contribuição
- Sinta-se à vontade para abrir issues ou pull requests. Toda contribuição é bem-vinda!

----

### Desenvolvido por Alfredo Baptista © 2025