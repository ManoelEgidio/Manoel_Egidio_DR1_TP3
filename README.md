# Academia API

API REST para gerenciamento de alunos, planos, instrutores, treinos, avaliações físicas e tokens temporários de acesso.

O projeto utiliza persistência poliglota:

- H2 e Spring Data JPA para os dados relacionais.
- MongoDB para o histórico de avaliações físicas.
- Redis para os tokens temporários da catraca.

## Tecnologias

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Spring Data MongoDB
- Spring Data Redis
- Spring Boot Actuator
- Swagger/OpenAPI
- Maven

## Requisitos

- Java 17 ou superior
- MongoDB disponível em `localhost:27017`
- Redis disponível em `localhost:6379`

O MongoDB é necessário para cadastrar e consultar avaliações físicas. O Redis é necessário para gerar e validar tokens. O H2 não exige instalação, pois é executado em memória.

## Execução

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`.

## Swagger

A documentação interativa da API pode ser acessada em:

```text
http://localhost:8080/swagger-ui.html
```

Para testar um endpoint, abra o grupo desejado, clique no endpoint, selecione `Try it out`, preencha os dados e clique em `Execute`.

## Banco H2

O banco relacional é criado automaticamente durante a inicialização da aplicação.

- Console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:academiadb`
- Usuário: `sa`
- Senha: deixar em branco

## Dados iniciais

Na inicialização, a aplicação cadastra os seguintes dados:

| Tipo | Nome | Informação adicional |
|---|---|---|
| Plano | Básico | R$ 99,90 |
| Plano | Premium | R$ 159,90 |
| Instrutor | Carlos Silva | CREF-0001-G/RJ |
| Instrutor | Mariana Souza | CREF-0002-G/RJ |

Em um banco H2 recém-iniciado, os planos e instrutores recebem normalmente os identificadores `1` e `2`.

## Endpoints JPA

### Cadastrar aluno

`POST /api/alunos`

```json
{
  "nome": "Ana Lima",
  "email": "ana@example.com",
  "dataNascimento": "1998-05-20",
  "status": "ATIVO",
  "planoId": 1
}
```

O campo `status` aceita `ATIVO` ou `INATIVO`. O campo `planoId` deve identificar um plano existente.

### Listar alunos ativos

`GET /api/alunos/ativos`

Exemplo de resposta:

```json
[
  {
    "id": 1,
    "nome": "Ana Lima",
    "email": "ana@example.com",
    "dataNascimento": "1998-05-20",
    "status": "ATIVO",
    "plano": {
      "id": 1,
      "nome": "Básico",
      "valor": 99.90
    }
  }
]
```

### Cadastrar treino

`POST /api/treinos`

```json
{
  "nome": "Treino de membros inferiores",
  "focoPrincipal": "Força",
  "instrutorId": 1
}
```

O campo `instrutorId` deve identificar um instrutor existente.

### Consultar ranking de alunos

`GET /api/alunos/ranking`

O ranking considera somente os registros de `AlunoTreino` marcados como concluídos e ordena os alunos pela quantidade de conclusões, da maior para a menor.

Exemplo de resposta:

```json
[
  {
    "alunoId": 1,
    "nome": "Ana Lima",
    "treinosConcluidos": 4
  }
]
```

## Endpoints MongoDB

### Cadastrar avaliação física

`POST /api/avaliacoes`

```json
{
  "alunoId": 1,
  "peso": 68.5,
  "altura": 1.70,
  "percentualGordura": 22.4,
  "anotacoesMedicas": "Aluno liberado para atividades físicas."
}
```

### Listar avaliações de um aluno

`GET /api/avaliacoes/aluno/{alunoId}`

Exemplo:

```text
GET /api/avaliacoes/aluno/1
```

## Endpoints Redis

### Gerar token de acesso

`POST /api/tokens/aluno/{alunoId}`

Exemplo:

```text
POST /api/tokens/aluno/1
```

Exemplo de resposta:

```json
{
  "alunoId": 1,
  "token": "550e8400-e29b-41d4-a716-446655440000",
  "validadeSegundos": 300
}
```

O token permanece armazenado no Redis por cinco minutos.

### Validar token de acesso

`GET /api/tokens/aluno/{alunoId}/validar?token={token}`

Exemplo:

```text
GET /api/tokens/aluno/1/validar?token=550e8400-e29b-41d4-a716-446655440000
```

Enquanto o token estiver ativo, a resposta será:

```json
{
  "ativo": true
}
```

Depois de cinco minutos, ou quando o token informado for diferente do armazenado, o campo `ativo` será `false`.

## Actuator

O estado da aplicação pode ser consultado em:

```text
GET /actuator/health
```

## Testes

No Windows:

```powershell
.\mvnw.cmd test
```

Para executar os testes e gerar o arquivo `.jar`:

```powershell
.\mvnw.cmd clean package
```

O arquivo será gerado no diretório `target`.

## Relacionamentos

- Um aluno pertence a um plano.
- Um plano pode possuir vários alunos.
- Um instrutor gerencia vários treinos.
- Um treino pertence a um instrutor.
- `AlunoTreino` relaciona alunos e treinos e armazena a data de início e o status de conclusão.
