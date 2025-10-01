# Projeto Gestão de Alunos e Cursos

## 📖 Descrição do projeto

Esta API REST desenvolvida em **Spring Boot** permite gerenciar alunos e cursos.  
Funcionalidades principais:
- Criar, atualizar e listar alunos.
- Alterar curso de um aluno.
- Filtrar alunos ativos.
- Consultar cursos cadastrados.

A aplicação usa **Spring Data JPA** para persistência em banco de dados relacional.

---

## 🚀 Instruções para executar a aplicação

### Pré-requisitos

- Java 17+
- Maven
- Banco de dados configurado MySQL
- IDE (IntelliJ, Eclipse, VS Code) ou terminal


### Passos

- Clonar esse repositório e importar em alguma IDE
- Pegar o arquivo spring_db.sql na pasta /Database e importar em algum SGBD
- Rodar o projeto na IDE

### ENDPOINTS
### **Aluno**

| Método | Endpoint                      | Descrição                                 |
|--------|-------------------------------|-------------------------------------------|
| GET    | `/alunos`                     | Lista todos os alunos.                    |
| GET    | `/alunos/{id}`                | Busca um aluno específico pelo ID.        |
| POST   | `/alunos`                     | Cria um novo aluno.                       |
| PUT    | `/alunos/{id}`                | Atualiza dados de um aluno existente.     |
| DELETE | `/alunos/{id}`                | Remove um aluno pelo ID.                  |
| PATCH  | `/alunos/{id}/curso/{cursoId}` | Altera o curso de um aluno específico.    |
| GET    | `/alunos/ativos`              | Lista todos os alunos ativos.             |
| GET    | `/alunos/ordenar/nome`        | Lista todos os alunos ordenados por nome. |

---

### **Curso**

| Método | Endpoint                       | Descrição |
|--------|--------------------------------|-----------|
| GET    | `/cursos`                      | Lista todos os cursos. |
| GET    | `/cursos/{id}`                 | Busca um curso específico pelo ID. |
| POST   | `/cursos`                      | Cria um novo curso. |
| PUT    | `/cursos/{id}`                 | Atualiza dados de um curso existente. |
| DELETE | `/cursos/{id}`                 | Remove um curso pelo ID. |