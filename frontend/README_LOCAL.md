# Frontend – Guedes Picolés & Sorvetes

Interface do cliente e painel administrativo.

## Arquivos principais

```text
index.html          Página inicial
catalogo.html       Catálogo de produtos
sobre.html          Página sobre a empresa
contato.html        Página de contato
admin-login.html    Tela de login administrativo
admin.html          Painel administrativo
css/style.css       Estilos públicos
css/admin.css       Estilos do painel admin
js/config.js        Configurações globais do frontend
js/script.js        Lógica do catálogo e sacola
js/admin.js         Lógica do painel administrativo
js/admin-login.js   Lógica do login admin
```

## Configuração da API

Arquivo:

```text
js/config.js
```

Campo principal:

```javascript
API_BASE_URL: "http://localhost:8080/api"
```

Troque essa URL quando o backend estiver hospedado online.
