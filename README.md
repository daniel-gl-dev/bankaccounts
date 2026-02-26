# Bank Accounts API (Desafio Cora)

API REST para listar e criar contas bancárias. Backend em **Java 17 + Spring Boot 3.x**, banco **H2** em memória.

## Como rodar

### Com Gradle (local)

```bash
./gradlew bootRun
```

No Windows:

```bash
.\gradlew.bat bootRun
```

### Com Docker

```bash
docker compose up --build
```

Ou apenas construir e rodar a imagem:

```bash
docker build -t bankaccounts .
docker run -p 8080:8080 bankaccounts
```

## Porta

A aplicação sobe em **http://localhost:8080**.

## Endpoints

| Método | URL           | Descrição        |
|--------|----------------|------------------|
| POST   | /accounts      | Criar conta      |
| GET    | /accounts      | Listar contas    |

### Exemplo – Criar conta

**Request**

```http
POST /accounts
Content-Type: application/json

{
  "name": "Nome do Usuário",
  "cpf": "12345678901"
}
```

**Response** – 201 Created

```json
{
  "id": 1,
  "name": "Nome do Usuário",
  "cpf": "12345678901"
}
```

### Exemplo – Listar contas

**Request**

```http
GET /accounts
```

**Response** – 200 OK

```json
[
  {
    "id": 1,
    "name": "Nome do Usuário",
    "cpf": "12345678901"
  }
]
```

## Tratamento de erros

As respostas de erro seguem um formato único (não é o padrão do Spring):

```json
{
  "timestamp": "2025-02-26T12:00:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Mensagem amigável",
  "path": "/accounts",
  "details": []
}
```

- **CPF inválido** (formato ou dígitos): `400 Bad Request`
- **CPF já cadastrado**: `409 Conflict`
- **Validação (nome/CPF obrigatório, etc.)**: `400 Bad Request` com `details` por campo
- **Recurso não encontrado**: `404 Not Found`
- **Erro interno**: `500` com mensagem genérica (detalhes só em log)

## Banco H2 (console)

- URL: http://localhost:8080/h2-console  
- JDBC URL: `jdbc:h2:mem:testdb`  
- Usuário: `sa`  
- Senha: (vazio)

## Observações

- **CORS** está habilitado para integração com frontend (origem livre em desenvolvimento).
- **CPF**: aceita 11 dígitos com ou sem formatação; é validado pelo algoritmo dos dígitos verificadores e não pode repetir entre contas.
- **Logs**: criação/listagem e erros de negócio são registrados em log (INFO/WARN/ERROR).
