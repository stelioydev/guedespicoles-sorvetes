# Guedes Picolés & Sorvetes

Sistema web full stack para catálogo digital, sacola de pedidos via WhatsApp e painel administrativo de produtos.

## Estrutura do projeto

```text
guedes-picoles/
├── backend/       API REST em Java Spring Boot
├── frontend/      Interface pública e painel admin em HTML, CSS e JavaScript
├── database/      Script SQL do banco MySQL
└── README.md      Documentação geral do projeto
```

## Tecnologias utilizadas

### Backend
- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Bean Validation
- MySQL Connector
- Swagger / OpenAPI

### Frontend
- HTML5
- CSS3
- JavaScript puro
- Fetch API
- LocalStorage para sacola

### Banco de Dados
- MySQL
- Modelo relacional com chaves estrangeiras

## Como rodar localmente

### 1. Banco de dados
Abra o MySQL Workbench e execute:

```sql
SOURCE database/database.sql;
```

Ou abra o arquivo `database/database.sql` e execute o script completo.

### 2. Backend
No Eclipse:

```text
File > Import > Maven > Existing Maven Projects
```

Selecione a pasta `backend`.

Depois:

```text
Maven > Update Project
Run As > Java Application
```

API local:

```text
http://localhost:8080
```

Swagger:

```text
http://localhost:8080/swagger-ui/index.html
```

### 3. Frontend
Abra a pasta `frontend` no VS Code e use Live Server no arquivo `index.html`.

## Principais funcionalidades

- Listagem de produtos no catálogo.
- Sacola com pedido mínimo.
- Finalização pelo WhatsApp.
- Painel administrativo.
- Cadastro, edição e exclusão de produtos.
- Controle de estoque.
- Ranking de produtos mais procurados.
- API documentada com Swagger.

## Observação sobre imagens
As imagens são referenciadas no frontend e no banco pelo caminho `img/nome-da-imagem.jpg`.
Caso uma imagem não apareça, confira se o arquivo existe dentro de `frontend/img`.
