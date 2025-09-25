# Estudo de Caso FIESC - API de Produtos e Categorias (por Rodrigo Moreira)

Professor Rodrigo aqui!
Montei esta API REST com **Spring Boot** e **H2 em memória** para resolver o estudo de caso de forma simples, direta e didática, mas já com uma estrutura que eu usaria em sala: camadas separadas, validações, tratamento de erros e **Swagger** para facilitar a navegação.

## Como rodar
1. Ter o **Java 17+** instalado.
2. No terminal, dentro da pasta do projeto, execute:
```bash
mvn spring-boot:run
```
A aplicação sobe em `http://localhost:8080`.

> Se preferir mudar a porta: adicione `server.port=8081` em `src/main/resources/application.properties` ou rode:
> ```bash
> mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Dserver.port=8081"
> ```

## Acesso (autenticação)
Coloquei uma proteção simples para todo o app (API e Swagger), para quem abrir já ver o fluxo de autenticação.

- **Usuário:** `FIESC`
- **Senha:** `123456`

Com isso, você consegue acessar tanto os endpoints quanto a documentação interativa:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

> Dica: os navegadores pedem o login automaticamente ao abrir o Swagger. Se precisar testar via terminal, use `-u FIESC:123456` com `curl`.

## Endpoints principais

### Categorias
- `POST /api/categories` – cria categoria
- `GET /api/categories` – lista categorias
- `GET /api/categories/{id}` – busca por id
- `PUT /api/categories/{id}` – atualiza
- `DELETE /api/categories/{id}` – exclui
- `GET /api/categories/{id}/products` – produtos da categoria

### Produtos
- `POST /api/products` – cria produto (sempre com `categoryId` existente)
- `GET /api/products` – lista produtos
- `GET /api/products/{id}` – busca por id
- `PUT /api/products/{id}` – atualiza
- `DELETE /api/products/{id}` – exclui

## Exemplos rápidos (via `curl`)
Criar uma **Categoria**:
```bash
curl -u FIESC:123456 -X POST http://localhost:8080/api/categories   -H "Content-Type: application/json"   -d '{"name":"Periféricos","description":"Teclados e mouses"}'
```

Criar um **Produto** (considerando `categoryId=1` já existente):
```bash
curl -u FIESC:123456 -X POST http://localhost:8080/api/products   -H "Content-Type: application/json"   -d '{"name":"Teclado Mecânico","description":"Switch azul","price":299.90,"categoryId":1}'
```

Listar **Produtos por Categoria**:
```bash
curl -u FIESC:123456 http://localhost:8080/api/categories/1/products
```

## O que tem por baixo do capô
- **Camadas separadas**: `controller` → `service` → `repository` → `model`
- **DTO + Mapper** para organizar entrada/saída da API
- **Validações** (Bean Validation) com mensagens simples
- **Tratamento global de erros** (ExceptionHandler) para respostas limpas
- **H2 console** (opcional) em `/h2-console`
- **Swagger/OpenAPI** para documentação e teste rápido

## Notas finais
- O projeto já sobe com duas categorias exemplo no import.sql (executado automaticamente pelo Hibernate após criar as tabelas).
- A ideia foi manter o código curto e objetivo, mas pronto pra evoluir (paginação, filtros, etc.).
- Qualquer dúvida sobre as escolhas técnicas, eu explico na aula teste. 
