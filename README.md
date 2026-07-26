# 🩺 SUS Educa API

A **SUS Educa API** é um MVP desenvolvido em **Java 21** e **Spring Boot 3** com o objetivo de promover a educação em saúde e incentivar a prevenção de doenças por meio do acesso a informações confiáveis.

A aplicação disponibiliza uma API REST que consulta uma API pública da Wikipédia para obter informações sobre doenças e as disponibiliza em um formato padronizado, servindo como base para aplicações voltadas ao Sistema Único de Saúde (SUS).

O projeto foi desenvolvido seguindo uma arquitetura em camadas, com separação de responsabilidades entre controllers, services, clients, DTOs, configurações e tratamento de exceções, facilitando a manutenção, evolução e integração com novas fontes de dados.

---

# 📌 Objetivo

Desenvolver uma API REST que facilite o acesso a informações confiáveis sobre doenças, contribuindo para ações de educação em saúde e prevenção, além de servir como base para futuras soluções voltadas ao SUS.

---

# 🚀 Tecnologias Utilizadas

* Java 21
* Spring Boot 3
* Spring Web
* Spring Validation
* Springdoc OpenAPI (Swagger)
* Lombok
* Maven
* RestClient (Spring Framework 6)
* API REST da Wikipédia

---

# 📂 Arquitetura

O projeto segue uma arquitetura em camadas, separando claramente as responsabilidades da aplicação.

```text
src
└── main
    └── java
        └── sus_consult_api.project
            ├── controller
            ├── service
            ├── client
            ├── dto
            ├── config
            ├── exception
            │
            └── ProjectApplication.java
```

### Camadas

| Camada     | Responsabilidade                              |
| ---------- | --------------------------------------------- |
| Controller | Receber requisições HTTP e retornar respostas |
| Service    | Implementar as regras de negócio              |
| Client     | Consumir APIs externas                        |
| DTO        | Transporte de dados                           |
| Config     | Configurações da aplicação                    |
| Exception  | Tratamento global de exceções                 |

---

# ⚙️ Como executar

## Pré-requisitos

* Java 21
* Maven 3.9+

Clone o projeto:

```bash
git clone https://github.com/seu-usuario/sus-educa-api.git
```

Entre na pasta:

```bash
cd <nome-da-pasta>
```

Execute:

```bash
mvn spring-boot:run
```

Ou execute a classe:

```text
ProjectApplication.java
```

---

# 🌐 Endpoints

## Consultar doença

```http
GET /api/diseases/{name}
```

### Exemplo

```http
GET /api/diseases/Diabetes
```

### Resposta

```json
{
    "disease": "Diabetes mellitus",
    "description": "Diabetes mellitus é um grupo de doenças metabólicas caracterizadas por níveis elevados de glicose no sangue...",
    "source": "https://pt.wikipedia.org/wiki/Diabetes_mellitus"
}
```

---

## Possíveis respostas

| Status | Descrição                      |
| ------ | ------------------------------ |
| 200    | Consulta realizada com sucesso |
| 404    | Doença não encontrada          |
| 500    | Erro interno da aplicação      |

---

# ❌ Exemplo de erro

```json
{
    "timestamp": "2026-07-25T10:31:06",
    "status": 404,
    "error": "Not Found",
    "message": "Não foi possível localizar informações para a doença: exemplo"
}
```

---

# 📖 Documentação da API

Após iniciar a aplicação, a documentação poderá ser acessada em:

```text
http://localhost:8080/swagger-ui/index.html
```

---

# 🌍 API Pública Utilizada

Este projeto utiliza a API pública da Wikipédia para consulta de informações sobre doenças.

Exemplo de consulta:

```text
https://pt.wikipedia.org/api/rest_v1/page/summary/Diabetes
```

Para respeitar a política da Wikimedia, a aplicação envia um cabeçalho **User-Agent** configurável.

---

# 🔧 Variáveis de Ambiente

As principais configurações da aplicação podem ser sobrescritas por variáveis de ambiente.

| Variável             | Valor padrão                                      | Descrição                     |
| -------------------- |---------------------------------------------------| ----------------------------- |
| WIKIPEDIA_URL        | https://pt.wikipedia.org/api/rest_v1/page/summary | URL base da API da Wikipédia  |
| WIKIPEDIA_USER_AGENT | SUS Educa API                                     | User-Agent enviado para a API |
| APP_TITLE            | xxx                                               | Nome da API                   |
| APP_DESCRIPTION      | xxx                                               | Descrição da API              |
| APP_VERSION          | xxx                                               | Versão da aplicação           |
| APP_CONTACT_NAME     | xxx                                               | Nome da equipe                |
| APP_CONTACT_EMAIL    | xxx                                               | E-mail de contato             |

---

# ⚙️ application.yml

```yaml
spring:
  application:
    name: sus-project-api

server:
  port: 8080

wikipedia:
  url: ${WIKIPEDIA_URL:https://pt.wikipedia.org/api/rest_v1/page/summary}
  user-agent: ${WIKIPEDIA_USER_AGENT:SUS Educa API}

app:
  info:
    title: ${APP_TITLE:title}
    description: ${APP_DESCRIPTION:description}
    version: ${APP_VERSION:1.0.0}

  contact:
    name: ${APP_CONTACT_NAME:equipe}
    email: ${APP_CONTACT_EMAIL:email}
```

---

# 📌 Funcionalidades implementadas

* Consulta de doenças utilizando API pública.
* Consumo de API externa utilizando RestClient.
* Arquitetura em camadas.
* DTOs para isolamento da camada externa.
* Tratamento global de exceções.
* Configurações externalizadas.
* Documentação automática com Swagger/OpenAPI.

---

# 🚀 Próximas evoluções

* Recomendações de prevenção por doença.
* Dicas de promoção da saúde.
* Integração com bases oficiais do Ministério da Saúde.
* Novos endpoints voltados à educação em saúde.
* Testes unitários e de integração.

---

### 🪄 Desenvolvido por [Beatriz Ribeiro](https://github.com/Biiars00)

