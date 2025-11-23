# Sistema de Cadastro de Cursos

Projeto simples em Spring Boot com:
- Camada Web (Thymeleaf) pública e administrativa
- Camada API (REST) pública (consulta) e administrativa (CRUD completo)
- Segurança com Spring Security (login de formulário)
- Persistência em H2 DB (memória)
- Validação com Bean Validation

## Requisitos
- Java 17+
- Maven 3.9+

## Como executar
1. Clonar ou baixar este repositório.
2. Executar: `mvn spring-boot:run`
3. Acessar:
    - Área pública (web): http://localhost:8080/
    - Listagem pública de cursos (web): http://localhost:8080/cursos
    - Área administrativa (web): http://localhost:8080/admin/dashboard (requer login)
    - Console H2: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:cursosdb`, user: `sa`, senha vazia)
4. Credenciais padrão:
    - Usuário: `admin`
    - Senha: `admin123`

## Endpoints Web (Thymeleaf)
- GET `/` Redireciona para listagem de cursos
- GET `/cursos` Lista cursos públicos
- GET `/cursos/{id}` Detalhe do curso
- GET `/login` Página de login
- Área Admin (requere ROLE_ADMIN):
    - GET `/admin/dashboard` Lista cursos (admin)
    - GET `/admin/cursos/novo` Formulário de novo curso
    - POST `/admin/cursos` Cadastrar curso
    - GET `/admin/cursos/{id}/editar` Formulário de edição
    - POST `/admin/cursos/{id}/editar` Atualizar curso
    - POST `/admin/cursos/{id}/remover` Remover curso
    - GET `/logout` (link que aciona logout via POST internamente)

## Endpoints API (JSON)
Público:
- GET `/api/cursos`
- GET `/api/cursos/{id}`

Administrativo (ROLE_ADMIN):
- POST `/api/admin/cursos`
- PUT `/api/admin/cursos/{id}`
- DELETE `/api/admin/cursos/{id}`

## Estrutura de Pastas
```
src/main/java/br/com/cursostore/
  controller/
  dao/
  entity/
  model/
  service/
src/main/resources/
  templates/
    public/
    admin/
  application.properties
```

## Observações
- Métodos e variáveis em português (ex: cadastrarCurso, atualizarCurso, listarCursos).
- Classes de camadas em inglês (Controller, Service, Entity, etc.)
- Projeto simplificado sem testes e sem tratamento de exceções elaborado.