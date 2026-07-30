# Microsserviços Cliente e Telefone

Projeto Java 21 + Spring Boot + MySQL com dois microsserviços:

- `cliente-service` — cadastro, consulta, atualização e exclusão de clientes.
- `telefone-service` — cadastro e consulta de telefones associados ao `clienteId`.

O `cliente-service` consulta o `telefone-service` via HTTP para montar a resposta completa do cliente.

## Executar com Docker

```bash
docker compose up --build
```

- Cliente API: `http://localhost:8081/api/clientes`
- Telefone API: `http://localhost:8082/api/telefones`
- MySQL clientes: porta `3307`
- MySQL telefones: porta `3308`

## Executar os testes

```bash
mvn test
```

## Exemplo de cadastro

```http
POST http://localhost:8081/api/clientes
Content-Type: application/json

{
  "nome": "Maria Silva",
  "cpf": "12345678901",
  "email": "maria@email.com",
  "telefones": [
    { "numero": "11999999999", "tipo": "CELULAR" },
    { "numero": "1133334444", "tipo": "FIXO" }
  ]
}
```

## Endpoints principais

### Cliente
- `POST /api/clientes`
- `GET /api/clientes`
- `GET /api/clientes/{id}`
- `PUT /api/clientes/{id}`
- `DELETE /api/clientes/{id}`

### Telefone
- `POST /api/telefones`
- `GET /api/telefones/cliente/{clienteId}`
- `DELETE /api/telefones/cliente/{clienteId}`
