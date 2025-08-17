# ForumHub 🚀

![Java](https://img.shields.io/badge/Java-21-blue)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.4-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-14-blue)
![Maven](https://img.shields.io/badge/Maven-3.9.0-orange)

ForumHub é um projeto de fórum de discussões desenvolvido como desafio da Alura.
Permite registro de usuários, autenticação via JWT e CRUD completo de tópicos.

---

## Tecnologias

* Java 21
* Spring Boot 3.5.4
* Spring Security (JWT)
* Spring Data JPA / Hibernate
* PostgreSQL
* Maven

---

## Estrutura do Projeto

```
br.com.alura.forumhub
│
├── controller    → endpoints REST
├── dto           → objetos de transferência de dados (Request/Response)
├── model         → entidades JPA
├── repository    → interfaces de acesso ao banco de dados
├── security      → configuração de segurança e JWT
└── service       → lógica de negócio
```

---

## Configuração

1. Clone o repositório:

```bash
git clone <URL_DO_REPOSITORIO>
cd forumhub
```

2. Configure o banco PostgreSQL (`forumhub`) e atualize `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/forumhub
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA

server.port=8080
security.jwt.secret=troque-esta-chave-secreta-grande-e-aleatoria
security.jwt.expiration=3600000
```

3. Execute o projeto:

```bash
mvn spring-boot:run
```

Ou execute `ForumHubApplication.java` pelo IDE.

---

## Endpoints

### Autenticação

| Método | Rota             | Descrição              |
| ------ | ---------------- | ---------------------- |
| POST   | `/auth/register` | Cria novo usuário      |
| POST   | `/auth/login`    | Login e retorno do JWT |

**Exemplo `POST /auth/register`:**

```json
{
  "nome": "Ana",
  "email": "ana@alura.com",
  "senha": "123456"
}
```

**Exemplo `POST /auth/login`:**

```json
{
  "email": "ana@alura.com",
  "senha": "123456"
}
```

**Exemplo resposta JWT:**

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tipo": "Bearer"
}
```

> Use o token JWT no header `Authorization: Bearer <TOKEN>` para acessar endpoints protegidos.

---

### Tópicos

| Método | Rota            | Descrição                    |
| ------ | --------------- | ---------------------------- |
| GET    | `/topicos`      | Lista todos os tópicos       |
| GET    | `/topicos/{id}` | Retorna um tópico pelo ID    |
| POST   | `/topicos`      | Cria um novo tópico          |
| PUT    | `/topicos/{id}` | Atualiza um tópico existente |
| DELETE | `/topicos/{id}` | Deleta um tópico             |

**Exemplo `POST /topicos`:**

```json
{
  "titulo": "Dúvida sobre Java",
  "mensagem": "Como funciona o Stream API?",
  "nomeCurso": "Java Básico"
}
```

**Exemplo resposta `TopicResponse`:**

```json
{
  "id": 1,
  "titulo": "Dúvida sobre Java",
  "mensagem": "Como funciona o Stream API?",
  "dataCriacao": "2025-08-16T22:19:43.469Z",
  "status": "ABERTO",
  "autorNome": "Ana",
  "cursoNome": "Java Básico"
}
```

**Exemplo `PUT /topicos/1`:**

```json
{
  "titulo": "Dúvida sobre Streams",
  "mensagem": "Como usar streams em Java 21?"
}
```

**Exemplo `DELETE /topicos/1`:**

* Requisição sem corpo, apenas o token JWT no header `Authorization`.

---

## Testes no Postman

1. Crie uma coleção `ForumHub`.
2. Adicione a requisição `POST /auth/register` e `POST /auth/login`.
3. Copie o token JWT da resposta de login.
4. Para testar endpoints de tópicos, adicione o header:

```
Authorization: Bearer <TOKEN>
Content-Type: application/json
```

5. Teste os endpoints `GET`, `POST`, `PUT` e `DELETE /topicos`.

---

## Funcionalidades

* Registro e autenticação de usuários com JWT
* CRUD completo de tópicos
* Criação automática de cursos se não existirem
* Listagem de tópicos com informações do autor e curso

---

## Licença

MIT License

---

> Feito com ❤️ para aprendizado no desafio ForumHub da Alura
