# 🚀 AT1 - LDDM | API de Usuários e Tarefas

API REST desenvolvida com **Ktor** para gerenciamento de **Usuários (User)** e **Tarefas (Task)**, com documentação via **Swagger/OpenAPI**, persistência em banco de dados PostgreSQL e migrations com Flyway.

---

## 📌 Tecnologias utilizadas

* Kotlin (JVM - JBR 21)
* Ktor (Server)
* Exposed (ORM)
* PostgreSQL (Docker)
* Flyway (Migrations)
* Swagger / OpenAPI

---

## 📁 Estrutura do Projeto

```
AT1-LDDM/
├── shared/          # Modelos e contratos (KMP)
│   └── model/
│   └── repository/
│
├── server/          # Backend Ktor
│   ├── Application.kt
│   ├── routes/
│   ├── db/
│   │   ├── Tables.kt
│   │   ├── DatabaseFactory.kt
│   │   └── migration/
│   │       ├── FlywayConnection.kt
│   │       ├── V1__Initial_Schema.kt
│   │       └── V3__Seed_Data.kt
│
└── composeApp/      # App Android (Jetpack Compose)
```

---

## ⚙️ Configuração do ambiente

### 1. Criar arquivo `.env`

Baseado no `.env.example`:

```
DB_URL=jdbc:postgresql://localhost:5432/lddm_db
DB_USER=postgres
DB_PASSWORD=postgres
```

---

### 2. Subir banco com Docker

```bash
docker-compose up -d
```

---

### 3. Rodar o projeto

```bash
./gradlew run
```

---

## 🗄️ Banco de dados

* PostgreSQL rodando via Docker
* Migrations com Flyway:

  * `V1__Initial_Schema` → Criação das tabelas
  * `V3__Seed_Data` → Inserção de dados iniciais

---

## 📚 Documentação da API (Swagger)

Após subir a aplicação, acesse:

```
http://localhost:8080/swagger
```

ou

```
http://localhost:8080/openapi
```

---

## 🔗 Endpoints

### 👤 Users

| Método | Endpoint    | Descrição      |
| ------ | ----------- | -------------- |
| GET    | /users      | Lista usuários |
| GET    | /users/{id} | Busca por ID   |
| POST   | /users      | Cria usuário   |
| PUT    | /users/{id} | Atualiza       |
| DELETE | /users/{id} | Remove         |

---

### ✅ Tasks

| Método | Endpoint    | Descrição     |
| ------ | ----------- | ------------- |
| GET    | /tasks      | Lista tarefas |
| GET    | /tasks/{id} | Busca por ID  |
| POST   | /tasks      | Cria tarefa   |
| PUT    | /tasks/{id} | Atualiza      |
| DELETE | /tasks/{id} | Remove        |

---

## 📦 Exemplo de JSON

### Criar usuário

```json
{
  "name": "Eric",
  "email": "eric@email.com"
}
```

---

### Criar tarefa

```json
{
  "title": "Estudar Ktor",
  "description": "Aprender rotas",
  "completed": false,
  "userId": 1
}
```

---

## 🧠 Arquitetura

* **Shared (KMP)** → Models e interfaces de repositório
* **Server (Ktor)** → Implementação da API
* **Repository Pattern** → Separação de responsabilidades
* **Flyway** → Versionamento do banco

---

## 🚀 Status do Projeto

✅ Models
✅ Repositories
✅ Tables (Exposed)
✅ Migrations
✅ Docker (PostgreSQL)
✅ Rotas CRUD (User + Task)
✅ Swagger (OpenAPI)

---

## 👨‍💻 Autor
Éric Pinheiro
Projeto desenvolvido para a disciplina **LDDM**.
