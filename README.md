# Guedes Picolés & Sorvetes

Sistema web full stack para catálogo digital, pedidos pelo WhatsApp e gestão administrativa de produtos e estoque.

## Visão geral

O projeto oferece uma vitrine digital para clientes e um painel administrativo para manutenção do catálogo. A aplicação integra frontend, API REST e banco de dados relacional.

## Funcionalidades

- Catálogo dinâmico de produtos.
- Sacola com pedido mínimo.
- Finalização de pedidos pelo WhatsApp.
- Painel administrativo.
- Cadastro, edição e exclusão de produtos.
- Controle de estoque.
- Ranking de produtos mais procurados.
- Documentação interativa da API.

## Tecnologias

| Camada | Tecnologias |
|---|---|
| Frontend | HTML5, CSS3, JavaScript, Fetch API e LocalStorage |
| Backend | Java 17, Spring Boot, Spring Web, Spring Data JPA e Bean Validation |
| Banco de dados | MySQL |
| API | REST e Swagger/OpenAPI |

## Estrutura

```text
├── backend/                 API REST e regras de negócio
├── database/database.sql    estrutura do banco de dados
├── frontend/                catálogo e painel administrativo
├── RELATORIO_TECNICO_CODIGO.md
└── README.md
```

## Como executar

### Banco de dados

Abra `database/database.sql` no MySQL Workbench e execute o script completo.

### Backend

```bash
cd backend
mvn spring-boot:run
```

- API: `http://localhost:8080`
- Swagger: `http://localhost:8080/swagger-ui/index.html`

### Frontend

Abra `frontend/index.html` com a extensão Live Server no VS Code.

## Imagens dos produtos

As imagens são referenciadas pelo caminho `frontend/img/nome-da-imagem.jpg`. Caso uma imagem não apareça, verifique se o arquivo correspondente existe nessa pasta.
