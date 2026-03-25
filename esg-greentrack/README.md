# ESG GreenTrack - Plataforma de Viabilidade Financeira ESG

> **FIAP** | 2TDS | Fase 05 - Validando a Solucao
> Projeto: Cidades ESG Inteligentes

## Descricao

API REST desenvolvida em Java/Spring Boot para gestao de servicos, vendas e projecoes financeiras da plataforma **ESG GreenTrack**. O sistema gerencia 6 servicos ESG com receita projetada de **R$ 365.610** no primeiro ano, crescendo ate **R$ 1.583.548** no quinto ano, com TIR de **328% a.a.**

---

## Como executar localmente com Docker

### Pre-requisitos
- Docker Desktop instalado e rodando
- Git

### Passo a passo

```bash
git clone https://github.com/seu-usuario/esg-greentrack.git
cd esg-greentrack

cp .env.example .env

docker compose up -d --build

docker compose ps
curl http://localhost:8080/actuator/health
```

### Endpoints principais

| Metodo | Endpoint                          | Descricao                          |
|--------|-----------------------------------|------------------------------------|
| GET    | /api/v1/servicos                  | Lista todos os servicos            |
| POST   | /api/v1/servicos                  | Cadastra novo servico              |
| GET    | /api/v1/vendas?ano=1              | Lista vendas por ano               |
| GET    | /api/v1/vendas/total?ano=1        | Total de vendas por ano            |
| GET    | /api/v1/projecoes/resumo          | Resumo financeiro 5 anos + TIR     |
| GET    | /actuator/health                  | Health check da aplicacao          |

### Parar a aplicacao

```bash
docker compose down
docker compose down -v
```

---

## Pipeline CI/CD

### Ferramenta utilizada: **GitHub Actions**

O pipeline esta definido em `.github/workflows/ci-cd.yml` e possui **4 etapas**:

```
Push/PR
  │
  ├── [JOB 1] Build & Testes
  │       mvn clean verify
  │       Executa todos os testes unitarios e de integracao
  │
  ├── [JOB 2] Docker Build & Push
  │       docker build + push para Docker Hub
  │       Somente em pushes (nao em PRs)
  │
  ├── [JOB 3] Deploy Staging
  │       Branches: develop ou main
  │       docker-compose.staging.yml na porta 8081
  │       URL: http://staging.esg-greentrack.com.br
  │
  └── [JOB 4] Deploy Producao
          Branch: main (somente apos staging)
          docker-compose.prod.yml na porta 80
          URL: http://esg-greentrack.com.br
```

### Secrets necessarios no GitHub

| Secret               | Descricao                          |
|----------------------|------------------------------------|
| DOCKERHUB_USERNAME   | Usuario do Docker Hub              |
| DOCKERHUB_TOKEN      | Token de acesso do Docker Hub      |
| STAGING_HOST         | IP/hostname do servidor staging    |
| STAGING_USER         | Usuario SSH staging                |
| STAGING_SSH_KEY      | Chave SSH privada staging          |
| PROD_HOST            | IP/hostname do servidor producao   |
| PROD_USER            | Usuario SSH producao               |
| PROD_SSH_KEY         | Chave SSH privada producao         |
| DB_USER              | Usuario do banco de dados          |
| DB_PASS              | Senha do banco de dados            |

---

## Containerizacao

### Dockerfile - Multi-stage build

```dockerfile
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests -B

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
COPY --from=build /app/target/esg-greentrack-*.jar app.jar
USER appuser
EXPOSE 8080
ENTRYPOINT ["java", "-XX:+UseContainerSupport", ...]
```

**Estrategias adotadas:**
- Multi-stage build: imagem final ~150MB (vs ~500MB com JDK completo)
- Cache de dependencias Maven separado
- Usuario nao-root por seguranca
- `UseContainerSupport` para respeitar limites de CPU/RAM do container
- Health check via `/actuator/health`

### Construir e rodar manualmente

```bash
docker build -t esg-greentrack:local .

docker run -d \
  -p 8080:8080 \
  -e DB_URL=jdbc:postgresql://host:5432/esgdb \
  -e DB_USER=esguser \
  -e DB_PASS=senha \
  esg-greentrack:local
```

---

## Prints do funcionamento

> **Nota:** Adicione aqui os prints apos executar o projeto.

### Sugestao de prints a incluir:
1. `docker compose up --build` - saida do build
2. `docker compose ps` - containers rodando
3. `curl http://localhost:8080/actuator/health` - health check
4. `GET /api/v1/projecoes/resumo` - resumo financeiro retornado
5. GitHub Actions - pipeline verde com os 4 jobs
6. Docker Hub - imagem publicada

---

## Tecnologias utilizadas

| Tecnologia         | Versao   | Uso                              |
|--------------------|----------|----------------------------------|
| Java               | 17 LTS   | Linguagem principal              |
| Spring Boot        | 3.2.5    | Framework web                    |
| Spring Data JPA    | 3.2.5    | ORM / acesso ao banco            |
| PostgreSQL         | 15       | Banco de dados relacional        |
| Maven              | 3.9.6    | Build e gerenciamento de deps    |
| Docker             | 24+      | Containerizacao                  |
| Docker Compose     | v2       | Orquestracao local               |
| Kubernetes         | 1.28+    | Orquestracao producao (opcional) |
| GitHub Actions     | -        | Pipeline CI/CD                   |
| H2                 | 2.x      | Banco em memoria para testes     |
| Lombok             | 1.18+    | Reducao de boilerplate           |
| JUnit 5            | 5.10     | Testes unitarios                 |
| Mockito            | 5.x      | Mock em testes                   |

---

## Checklist de Entrega

| Item                                                              | Status |
|-------------------------------------------------------------------|--------|
| Projeto compactado em .ZIP com estrutura organizada               | [x]    |
| Dockerfile funcional (multi-stage build)                          | [x]    |
| docker-compose.yml (local), staging e prod + arquivos Kubernetes  | [x]    |
| Pipeline com etapas de build, teste e deploy (GitHub Actions)     | [x]    |
| README.md com instrucoes e prints                                  | [x]    |
| Documentacao tecnica com evidencias (PDF ou PPT)                  | [ ]    |
| Deploy realizado nos ambientes staging e producao                  | [ ]    |

---

## Estrutura do projeto

```
esg-greentrack/
├── .github/
│   └── workflows/
│       └── ci-cd.yml
├── kubernetes/
│   ├── deployment.yml
│   └── postgres.yml
├── src/
│   ├── main/
│   │   ├── java/br/com/fiap/esgreentrack/
│   │   │   ├── EsgGreentrackApplication.java
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── repository/
│   │   │   ├── model/
│   │   │   ├── dto/
│   │   │   └── exception/
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-staging.properties
│   │       ├── application-prod.properties
│   │       └── data.sql
│   └── test/
│       └── java/br/com/fiap/esgreentrack/
│           ├── service/
│           └── controller/
├── Dockerfile
├── docker-compose.yml
├── docker-compose.staging.yml
├── docker-compose.prod.yml
├── .env.example
├── .gitignore
├── pom.xml
└── README.md
```
