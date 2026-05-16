# 🍳 CookAI

API para geração de receitas com inteligência artificial. Projeto educacional built with Spring Boot + PostgreSQL.

## Stack

- **Java 21** + Spring Boot 3
- **PostgreSQL** (banco de dados)
- **JPA/Hibernate** (ORM)

## Roadmap

### Fase 1: Receitas com AI

| Status | Recurso | Descrição |
|--------|---------|-----------|
| ⬜ | Listar receitas | `GET /receipts` - lista paginada |
| ⬜ | Criar receita | `POST /receipts` - envia ingredientes → AI → gera receita com UUID |
| ⬜ | Salvar receita | `PUT /receipts/{id}` - marca `is_saved = true` |
| ⬜ | Aviso de exclusão | Notificar usuário sobre receitas não salvas |
| ⬜ | Cleanup | Job semanal para deletar receitas `is_saved = false` |

### Fase 2: Autenticação

| Status | Recurso |
|--------|---------|
| ⬜ | Cadastro de usuários |
| ⬜ | Autenticação JWT |

## Rodar localmente

```bash
./mvnw spring-boot:run
```

## Variáveis de ambiente

```env
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/cookai
SPRING_DATASOURCE_USERNAME=seu_user
SPRING_DATASOURCE_PASSWORD=sua_senha
OPENAI_API_KEY=sua_chave
```

## Estrutura

```
src/main/java/com/cauanlagrotta/api/cookai/
├── controller/   # Endpoints REST
├── service/     # Lógica de negócio
├── entity/      # Modelos JPA
└── CookaiApplication.java
```