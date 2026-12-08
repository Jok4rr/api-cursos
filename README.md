# API de Cursos

API REST desenvolvida com Java e Spring Boot para gerenciamento de cursos.

## Tecnologias utilizadas

- Java 21 ou superior
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- JUnit 5
- Mockito
- Docker
- Docker Compose
- Spring Boot Actuator

## Funcionalidades

A API permite:

- Cadastrar cursos.
- Listar todos os cursos.
- Buscar um curso pelo ID.
- Atualizar cursos.
- Excluir cursos.

Cada curso possui os seguintes atributos:

- ID
- Nome
- Descrição
- Carga horária
- Modalidade

## Estrutura do projeto

O projeto utiliza a arquitetura em camadas:

- Controller: recebe as requisições HTTP.
- Service: implementa as regras de negócio.
- Repository: realiza o acesso ao banco de dados.
- Entity: representa a entidade Curso.

## Como executar o projeto localmente

É necessário ter Java e PostgreSQL instalados e configurar as variáveis de ambiente do banco de dados.

No PowerShell:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/api_cursos"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="SUA_SENHA"
```

Para executar os testes:

```powershell
.\mvnw.cmd clean test
```

Para gerar o arquivo JAR:

```powershell
.\mvnw.cmd clean package
```

Para executar a aplicação:

```powershell
java -jar .\target\api-cursos-0.0.1-SNAPSHOT.jar
```

## Executar com Docker

Com o Docker Desktop aberto, execute:

```powershell
docker compose up --build -d
```

Para verificar os containers:

```powershell
docker compose ps
```

Para consultar os logs:

```powershell
docker compose logs -f api
```

Para encerrar os containers:

```powershell
docker compose down
```

O projeto utiliza um volume Docker para persistência dos dados do PostgreSQL.

## Endpoints da API

| Método | Endpoint | Descrição |
|---|---|---|
| GET | /cursos | Lista todos os cursos |
| GET | /cursos/{id} | Busca curso por ID |
| POST | /cursos | Cadastra um curso |
| PUT | /cursos/{id} | Atualiza um curso |
| DELETE | /cursos/{id} | Exclui um curso |

### Exemplo de cadastro

Requisição POST para `/cursos`:

```json
{
  "nome": "Java com Spring Boot",
  "descricao": "Curso de desenvolvimento backend",
  "cargaHoraria": 80,
  "modalidade": "EAD"
}
```

## Testes automatizados

Os testes foram desenvolvidos com JUnit 5 e Mockito.

O CursoServiceTest utiliza:

- @Mock para simular o repositório.
- @InjectMocks para injetar a dependência no serviço.
- when().thenReturn() para configurar respostas simuladas.
- assertEquals() e assertThrows() para validar resultados.
- verify() para verificar interações com o repositório.

Os testes contemplam cenários de sucesso e de erro.

Para executar:

```powershell
.\mvnw.cmd clean test
```

## Observabilidade

A aplicação utiliza Spring Boot Actuator para disponibilizar informações sobre a saúde do sistema.

Endpoint:

```text
http://localhost:8080/actuator/health
```

Uma resposta com status UP indica que a verificação de saúde foi aprovada.

## Autor

Projeto acadêmico individual desenvolvido para a atividade das Aulas 10 e 11.
