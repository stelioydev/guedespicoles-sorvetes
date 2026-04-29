# Backend – Guedes Picolés & Sorvetes

API REST responsável pela regra de negócio, integração com o banco MySQL e fornecimento dos dados para o frontend.

## Pacotes principais

```text
br.com.guedes
├── config        Configurações globais, como CORS
├── controller    Endpoints REST
├── dto           Objetos de entrada e saída da API
├── entity        Entidades JPA ligadas às tabelas do banco
├── repository    Interfaces de acesso ao banco via Spring Data JPA
└── service       Regras de negócio
```

## Fluxo básico

```text
Frontend -> Controller -> Service -> Repository -> Banco MySQL
```

## Endpoints principais

- `GET /api/produtos`
- `POST /api/produtos`
- `PUT /api/produtos/{id}`
- `DELETE /api/produtos/{id}`
- `GET /api/categorias`
- `POST /api/auth/login`
- `POST /api/pedidos`
- `GET /api/dashboard/resumo`
- `POST /api/produtos/clique/{id}`
- `GET /api/produtos/ranking`

## Configuração do banco

Arquivo:

```text
src/main/resources/application.properties
```

Confirme:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/guedes_db
spring.datasource.username=root
spring.datasource.password=SUA_SENHA
```
