# Relatório Técnico do Código – Guedes Picolés & Sorvetes

## 1. Objetivo

Este projeto foi organizado para facilitar o entendimento por outro programador.  
A estrutura separa claramente frontend, backend e banco de dados.

## 2. Backend

O backend usa Java com Spring Boot e segue uma arquitetura em camadas:

```text
Controller -> Service -> Repository -> Banco de Dados
```

### Controllers
Recebem as requisições HTTP e expõem os endpoints REST.

### Services
Concentram a regra de negócio, validações e cálculos.

### Repositories
Fazem o acesso ao banco usando Spring Data JPA.

### DTOs
Definem os dados de entrada e saída da API, evitando expor diretamente as entidades.

### Entities
Representam as tabelas do banco de dados.

## 3. Frontend

O frontend usa HTML, CSS e JavaScript puro.

- `script.js`: catálogo público e sacola.
- `admin.js`: painel administrativo.
- `admin-login.js`: login administrativo.
- `config.js`: URL da API e regras do pedido.

## 4. Banco de Dados

O banco `guedes_db` usa MySQL.

### Tabelas principais

- `categorias`: grupos de produtos.
- `produtos`: catálogo principal.
- `usuarios`: administrador do sistema.
- `pedidos`: resumo do pedido.
- `pedido_itens`: produtos vinculados ao pedido.

## 5. APIs principais

- `GET /api/produtos`: lista produtos.
- `POST /api/produtos`: cria produto.
- `PUT /api/produtos/{id}`: atualiza produto.
- `DELETE /api/produtos/{id}`: exclui produto.
- `GET /api/categorias`: lista categorias.
- `POST /api/pedidos`: registra pedido.
- `POST /api/auth/login`: login admin.
- `GET /api/dashboard/resumo`: indicadores do painel.
- `POST /api/produtos/clique/{id}`: registra clique.
- `GET /api/produtos/ranking`: ranking de produtos.

## 6. Melhorias sugeridas

- Implementar autenticação JWT para proteger rotas administrativas.
- Usar BCrypt para salvar senhas.
- Criar upload de imagens com Cloudinary ou armazenamento próprio.
- Criar testes automatizados com JUnit e MockMvc.
- Publicar backend em Render e banco em Railway ou outro serviço.
