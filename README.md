# Healthcare Design Patterns API

Projeto desenvolvido como desafio prático de **Design Patterns com Java e Spring Boot**.

A aplicação é uma API REST simples de cadastro de pacientes fictícios e demonstra, na prática, padrões de projeto clássicos e abstrações oferecidas pelo Spring Framework.

> Projeto educacional. Não utiliza dados reais de pacientes.

## Tecnologias

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Bean Validation
- H2 Database
- Maven

## Padrões de projeto aplicados

### Strategy
O padrão Strategy foi aplicado na geração de orientações conforme o tipo de plano do paciente.

Implementações:

- `PlanoBasicoStrategy`
- `PlanoPremiumStrategy`
- `PlanoPreventivoStrategy`

Todas implementam:

```java
OrientacaoPlanoStrategy
```

Isso permite adicionar novos tipos de plano sem alterar a lógica principal.

### Facade
A classe:

```java
PacienteFacade
```

centraliza as operações do domínio e simplifica o acesso do Controller às regras de negócio e ao Repository.

### Singleton / Dependency Injection
Os componentes anotados com:

```java
@Service
@Component
@RestController
```

são gerenciados pelo Spring Container. Por padrão, os beans possuem escopo singleton.

### Repository
O acesso aos dados é abstraído pelo Spring Data JPA através de:

```java
PacienteRepository
```

## Estrutura

```text
controller/
facade/
model/
repository/
service/
strategy/
```

## Como executar

Pré-requisitos:

- Java 21
- Maven

No terminal:

```bash
mvn spring-boot:run
```

A API ficará disponível em:

```text
http://localhost:8080
```

## Endpoints

### Criar paciente

`POST /pacientes`

```json
{
  "nome": "Ana",
  "email": "ana@email.com",
  "tipoPlano": "PREMIUM"
}
```

### Listar pacientes

`GET /pacientes`

### Buscar paciente por ID

`GET /pacientes/1`

### Atualizar paciente

`PUT /pacientes/1`

```json
{
  "nome": "Ana Silva",
  "email": "ana.silva@email.com",
  "tipoPlano": "PREVENTIVO"
}
```

### Excluir paciente

`DELETE /pacientes/1`

## Tipos de plano aceitos

- `BASICO`
- `PREMIUM`
- `PREVENTIVO`

## Exemplo de resposta

```json
{
  "id": 1,
  "nome": "Ana",
  "email": "ana@email.com",
  "tipoPlano": "PREMIUM",
  "orientacao": "Paciente Ana: acompanhamento prioritário e retorno programado."
}
```

## H2 Console

Com a aplicação em execução:

```text
http://localhost:8080/h2-console
```

Configuração:

```text
JDBC URL: jdbc:h2:mem:healthcare
User Name: sa
Password:
```

## Objetivo acadêmico

Este projeto demonstra:

- aplicação de padrões GoF;
- baixo acoplamento;
- separação de responsabilidades;
- injeção de dependências;
- criação de API REST;
- persistência com Spring Data JPA;
- validação de dados;
- tratamento centralizado de exceções.

## Autor

Raphael Barreiros
