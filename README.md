# 💻 FB Store — API REST

**Sistema de gerenciamento de uma loja de produtos de informática**

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)
![Spring Data JPA](https://img.shields.io/badge/Spring%20Data%20JPA-ORM-blue)
![Database](https://img.shields.io/badge/Database-H2-lightgrey)
![Status](https://img.shields.io/badge/Status-Concluído-success)

## 📌 Sobre o projeto

A **FB Store** é uma aplicação desenvolvida como projeto acadêmico do curso de Análise e Desenvolvimento de Sistemas.

O objetivo é implementar uma API REST para o gerenciamento básico de uma loja fictícia especializada em produtos de informática e tecnologia.

A aplicação permite realizar operações de cadastro, consulta, listagem e exclusão de clientes, produtos e pedidos, utilizando Java e Spring Boot.

O projeto segue os princípios de arquitetura MVC e utiliza Spring Data JPA para persistência de dados em um banco relacional H2.

## 🎯 Objetivos

- Desenvolver uma API REST utilizando Java e Spring Boot.
- Implementar operações CRUD básicas.
- Aplicar a arquitetura MVC.
- Utilizar Spring Data JPA para acesso aos dados.
- Realizar testes de requisições HTTP utilizando Postman.

## 🛠️ Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java | Linguagem de programação |
| Spring Boot | Desenvolvimento da API |
| Spring Web | Criação dos endpoints REST |
| Spring Data JPA | Persistência de dados |
| Hibernate | Mapeamento objeto-relacional |
| H2 Database | Banco de dados relacional em memória |
| Maven | Gerenciamento de dependências |
| Eclipse IDE | Ambiente de desenvolvimento |
| Postman | Testes da API |

## 🏗️ Arquitetura do projeto

O projeto foi organizado seguindo uma estrutura baseada no padrão MVC:

```text
fb-store/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/fbstore/
│       │       ├── controller/
│       │       │   ├── ClienteController.java
│       │       │   ├── ProdutoController.java
│       │       │   └── PedidoController.java
│       │       ├── model/
│       │       │   ├── Cliente.java
│       │       │   ├── Produto.java
│       │       │   └── Pedido.java
│       │       ├── repository/
│       │       │   ├── ClienteRepository.java
│       │       │   ├── ProdutoRepository.java
│       │       │   └── PedidoRepository.java
│       │       └── FbStoreApplication.java
│       └── resources/
│           └── application.properties
├── pom.xml
└── README.md
```

## 📦 Entidades

### Cliente

| Atributo | Tipo |
|---|---|
| id | Long |
| nome | String |
| clienteDesde | LocalDate |

### Produto

| Atributo | Tipo |
|---|---|
| id | Long |
| nome | String |
| preco | BigDecimal |
| estoque | Boolean |

### Pedido

| Atributo | Tipo |
|---|---|
| id | Long |
| clienteId | Long |
| produtoId | Long |
| quantidade | Integer |

## 🌐 Endpoints da API

Base URL: `http://localhost:8080`

### Clientes

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/clientes` | Cadastrar cliente |
| GET | `/clientes` | Listar clientes |
| GET | `/clientes/{id}` | Consultar cliente por ID |
| DELETE | `/clientes/{id}` | Excluir cliente |

### Produtos

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/produtos` | Cadastrar produto |
| GET | `/produtos` | Listar produtos |
| GET | `/produtos/{id}` | Consultar produto por ID |
| DELETE | `/produtos/{id}` | Excluir produto |

### Pedidos

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/pedidos` | Registrar pedido |
| GET | `/pedidos` | Listar pedidos |
| GET | `/pedidos/{id}` | Consultar pedido por ID |
| DELETE | `/pedidos/{id}` | Excluir pedido |

## 🧪 Exemplo de requisições

### Cadastro de cliente

`POST /clientes`

```json
{
  "nome": "Filipi Buffalo 5579065",
  "clienteDesde": "2026-11-25"
}
```

### Cadastro de produto

`POST /produtos`

```json
{
  "nome": "SSD Kingston 480GB",
  "preco": 249.90,
  "estoque": true
}
```

### Registro de pedido

`POST /pedidos`

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 2
}
```

O cadastro de pedidos verifica a existência do cliente e do produto, além de validar se a quantidade informada é maior que zero.

## ▶️ Como executar o projeto

**Pré-requisitos:**

- Java JDK 17 ou superior.
- Maven.
- Eclipse IDE ou outra IDE compatível com projetos Spring Boot.

**Passos:**

1. Clone o repositório:

```bash
git clone https://github.com/SEU-USUARIO/fb-store.git
```

2. Entre na pasta do projeto:

```bash
cd fb-store
```

3. Execute a aplicação:

```bash
mvn spring-boot:run
```

4. A API estará disponível em:

```text
http://localhost:8080
```

### Console do banco H2

Após iniciar a aplicação, o console pode ser acessado em:

```text
http://localhost:8080/h2-console
```

Configurações:

- JDBC URL: `jdbc:h2:mem:fbstore`
- User Name: `sa`
- Password: deixar vazio.

**Observação:** o banco H2 está configurado em memória. Os registros são perdidos quando a aplicação é encerrada.

## 👨‍💻 Autor

**Filipi Buffalo**

RU: 5579065

Projeto acadêmico desenvolvido para aplicação prática dos conceitos de desenvolvimento de APIs REST, Java, Spring Boot, Spring Data JPA e arquitetura MVC.

---

⭐ Projeto desenvolvido como parte da formação em Análise e Desenvolvimento de Sistemas.
