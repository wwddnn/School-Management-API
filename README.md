# School Management API

## Sobre o projeto

School Management API é uma API REST desenvolvida em Java e Spring Boot para o gerenciamento de alunos, turmas e matrículas escolares.

O projeto encontra-se em desenvolvimento e tem como objetivo aplicar princípios de engenharia de software, orientação a objetos, mapeamento objeto-relacional, arquitetura em camadas, regras de negócio e boas práticas de desenvolvimento backend.

O desenvolvimento é organizado em sprints incrementais, utilizando Git, branches, commits, Pull Requests, revisão de código e testes funcionais.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Bean Validation
- H2 Database
- Maven
- Postman
- Git e GitHub

## Arquitetura

O projeto utiliza uma arquitetura em camadas, promovendo a separação de responsabilidades:

- **Controller:** recebe as requisições HTTP e retorna as respostas da API.
- **Service:** implementa as regras de negócio e gerencia as operações transacionais.
- **Repository:** realiza o acesso e a persistência dos dados.
- **DTO:** representa os dados transferidos entre a aplicação e seus consumidores.
- **Entity:** representa as entidades do domínio e seu mapeamento objeto-relacional (ORM).

## Funcionalidades implementadas

- Endpoint de verificação da disponibilidade da aplicação (Health Check).
- Cadastro de alunos.
- Geração automática de matrículas únicas utilizando UUID.
- Consulta de alunos ativos.
- Consulta de aluno ativo por ID.
- Atualização de dados cadastrais.
- Exclusão lógica (Soft Delete).
- Normalização de endereços de e-mail.
- Validação de unicidade de e-mail.
- Restrições de integridade no banco de dados.
- Validação de dados utilizando Bean Validation.
- Tratamento global e personalizado de exceções.
- Padronização das respostas HTTP.
- Gerenciamento de transações com `@Transactional`.
- Atualização de entidades gerenciadas utilizando Dirty Checking.

## Endpoints da API

| Método | Endpoint | Descrição |
|---|---|---|
| GET | /api/health | Verificar a disponibilidade da aplicação |
| POST | /api/alunos | Cadastrar um novo aluno |
| GET | /api/alunos | Consultar todos os alunos ativos |
| GET | /api/alunos/{id} | Consultar um aluno ativo por ID |
| PUT | /api/alunos/{id} | Atualizar os dados de um aluno ativo |
| DELETE | /api/alunos/{id} | Realizar a exclusão lógica de um aluno |

## Regras de negócio

- A matrícula do aluno é gerada automaticamente durante o cadastro.
- A matrícula deve ser única e não pode ser alterada pelas operações da API.
- O nome e a data de nascimento são obrigatórios.
- A data de nascimento deve ser anterior à data atual.
- O e-mail é opcional, mas deve ser válido e único quando informado.
- O e-mail é normalizado antes da persistência.
- A unicidade do e-mail considera alunos ativos e inativos.
- Todo aluno é cadastrado inicialmente com o status ativo.
- Alunos inativos não são disponibilizados nas consultas de alunos ativos.
- A exclusão lógica preserva o registro no banco de dados.

## Tratamento global de exceções

A API implementa o tratamento centralizado de exceções utilizando as anotações `@ControllerAdvice` e `@ExceptionHandler` do Spring.

### Funcionalidades

- Padronização das respostas de erro em JSON.
- Mensagens personalizadas de Bean Validation.
- Identificação individual dos campos com erros de validação.
- Tratamento de corpos de requisição inválidos ou malformados.
- Tratamento de recursos não encontrados.
- Tratamento de conflitos de e-mails duplicados.
- Tratamento de violações de integridade no banco de dados.
- Uso de mensagens controladas para evitar a exposição de detalhes internos em erros de leitura e integridade.
- Cópia defensiva das coleções de erros de validação.

### Códigos de status HTTP

| Status HTTP | Descrição |
|---|---|
| 200 OK | Consulta ou atualização realizada com sucesso |
| 201 Created | Recurso criado com sucesso |
| 204 No Content | Exclusão lógica realizada com sucesso |
| 400 Bad Request | Corpo da requisição inválido ou malformado |
| 404 Not Found | Aluno não encontrado ou inativo |
| 409 Conflict | E-mail duplicado ou conflito de integridade |
| 422 Unprocessable Content | Falha na validação dos dados |

### Exemplo de resposta de erro de validação

```json
{
    "timestamp": "2026-12-31T12:00:00Z",
    "status": 422,
    "error": "Dados inválidos",
    "path": "/api/alunos",
    "errors": [
        {
            "fieldName": "nome",
            "message": "O nome é obrigatório"
        }
    ]
}
```

## Testes funcionais e de regressão

Os testes manuais são realizados utilizando Postman e H2 Database, com o objetivo de verificar o funcionamento dos endpoints, as regras de negócio, a persistência dos dados e o tratamento de exceções.

Após a integração de novas funcionalidades à branch principal, são realizados testes de regressão para verificar se as funcionalidades anteriormente implementadas continuam funcionando corretamente.

## Executando a aplicação

Pré-requisito: Java 21 instalado.

Acesse o diretório da aplicação:

```bash
cd school
```

Execute a aplicação utilizando o Maven Wrapper:

```bash
./mvnw spring-boot:run
```

Acesse o endpoint de verificação da aplicação:

```text
http://localhost:8080/api/health
```

## Roadmap do projeto

- [x] SCHOOL-001 — Health Check
- [x] SCHOOL-002 — Cadastro de alunos
- [x] SCHOOL-003 — CRUD de alunos e Soft Delete
- [x] SCHOOL-004 — Regras de negócio e unicidade de e-mail
- [x] SCHOOL-005 — Tratamento avançado de exceções
- [ ] SCHOOL-006 — Gerenciamento de turmas
- [ ] SCHOOL-007 — Relacionamentos entre entidades e histórico de matrículas
- [ ] SCHOOL-008 — Consultas JPQL e problema N+1
- [ ] SCHOOL-009 — Paginação e ordenação
- [ ] SCHOOL-010 — Integração com PostgreSQL
- [ ] SCHOOL-011 — Testes automatizados com JUnit e Mockito
- [ ] SCHOOL-012 — Documentação da API

## Autor

Warley Dias

Java Backend Developer | Spring Boot | REST APIs

## Status do projeto

Em desenvolvimento incremental.
