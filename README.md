# QuickShop Ecommerce

## Sobre o projeto

O QuickShop Ecommerce é uma API REST para consulta de produtos e gerenciamento de carrinhos de compras.

O projeto foi desenvolvido com foco na integração com APIs externas utilizando OpenFeign, persistência de dados com MongoDB e implementação de cache distribuído com Redis.

Os produtos são obtidos através da Fake Store API, enquanto os carrinhos de compras são gerenciados e armazenados pela própria aplicação.

## Funcionalidades

- Listagem de produtos de uma API externa.
- Consulta de produtos por ID.
- Criação e consulta de carrinhos de compras.
- Adição e remoção de produtos do carrinho.
- Atualização da quantidade de produtos.
- Exclusão de carrinhos.
- Persistência de carrinhos no MongoDB.
- Cache de produtos com Redis.
- Validação de dados e regras de negócio.
- Tratamento de falhas na integração externa.

## Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação |
| Spring Boot | Desenvolvimento da aplicação |
| Spring Web MVC | API REST |
| Spring Cloud OpenFeign | Integração com API externa |
| Spring Data MongoDB | Persistência de documentos |
| MongoDB | Armazenamento dos carrinhos |
| Spring Cache | Abstração de cache |
| Redis | Cache distribuído |
| Fake Store API | Catálogo externo de produtos |
| Docker Compose | Infraestrutura local |
| Maven | Gerenciamento de dependências |

## Arquitetura

O projeto possui uma organização de pacotes por funcionalidade, separando o gerenciamento de produtos, carrinhos e integrações externas.

## Estrutura do projeto

```text
src/main/java/br/com/felipe/quickshopeecommerce/
├── carrinho/
│   ├── controller/
│   ├── entity/
│   ├── repository/
│   └── service/
├── config/
├── exception/
├── integration/
│   └── fakestore/
└── produto/
```

## Diferenciais técnicos

### Integração com API externa

A comunicação com a Fake Store API é realizada utilizando Spring Cloud OpenFeign.

A integração utiliza uma interface declarativa para realizar requisições HTTP, com configurações de timeout de conexão e leitura.

### Cache com Redis

As consultas de produtos utilizam Spring Cache com Redis para evitar requisições externas repetidas enquanto os dados estiverem disponíveis no cache.

São utilizadas duas estruturas de cache:

| Cache | Finalidade |
|---|---|
| produtos | Armazenamento de produtos individuais por ID |
| listaProdutos | Armazenamento da listagem de produtos |

Os dados possuem um TTL (Time To Live) de 10 minutos.

Após a expiração, uma nova consulta à API externa é realizada quando o recurso for solicitado novamente.

### Persistência com MongoDB

Os carrinhos são armazenados como documentos no MongoDB.

Cada documento contém uma lista de itens com informações como identificador do produto, título, preço unitário e quantidade.

### Regras de negócio

- Validação dos identificadores e quantidades dos produtos.
- Verificação da existência do produto antes da adição ao carrinho.
- Atualização da quantidade quando um produto já existente é adicionado.
- Preservação do preço unitário registrado no item do carrinho.
- Tratamento de produtos e carrinhos inexistentes.
- Validação do limite de quantidade de itens.

## Endpoints

### Produtos

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/api/produtos` | Listar produtos |
| GET | `/api/produtos/{id}` | Consultar produto por ID |

### Carrinhos

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/carrinhos` | Criar carrinho |
| GET | `/api/carrinhos/{id}` | Consultar carrinho |
| POST | `/api/carrinhos/{id}/itens` | Adicionar produto |
| PATCH | `/api/carrinhos/{id}/itens/{produtoId}` | Atualizar quantidade |
| DELETE | `/api/carrinhos/{id}/itens/{produtoId}` | Remover produto |
| DELETE | `/api/carrinhos/{id}` | Excluir carrinho |

### Exemplo de requisição

Adicionar um produto ao carrinho:

POST `/api/carrinhos/{id}/itens`

```json
{
  "produtoId": 1,
  "quantidade": 2
}
```

Atualizar a quantidade de um produto:

PATCH `/api/carrinhos/{id}/itens/{produtoId}`

```json
{
  "quantidade": 5
}
```

## Como executar

### Pré-requisitos

- Java 21
- Docker e Docker Compose
- Git
- Conexão com a internet para consulta à API externa

O projeto utiliza Maven Wrapper.

### 1. Clonar o repositório

```bash
git clone https://github.com/FelipeBernall/QuickShopEcommerce.git
cd QuickShopEcommerce
```

### 2. Configurar as variáveis de ambiente

```bash
cp .env.example .env
```

Preencha as variáveis conforme seu ambiente local.

| Variável | Descrição |
|---|---|
| MONGO_USER | Usuário do MongoDB |
| MONGO_PASSWORD | Senha do MongoDB |
| MONGO_DATABASE | Nome do banco de dados |
| MONGO_PORT | Porta local do MongoDB |
| REDIS_PORT | Porta local do Redis |
| FAKE_STORE_BASE_URL | URL da API externa |

A URL utilizada para integração é:

https://fakestoreapi.com

O arquivo .env não deve ser versionado.

### 3. Iniciar a infraestrutura

```bash
docker compose up -d
```

O Docker Compose será responsável por iniciar o MongoDB e o Redis.

### 4. Executar a aplicação

```bash
./mvnw spring-boot:run
```

A API estará disponível em:

http://localhost:8080

### 5. Testar a aplicação

Realize uma consulta à listagem de produtos:

```bash
curl http://localhost:8080/api/produtos
```

Crie um carrinho de compras:

```bash
curl -X POST http://localhost:8080/api/carrinhos
```

Utilize o identificador retornado para adicionar, atualizar ou remover produtos do carrinho.

## Escopo do projeto

Projeto educacional com foco na integração entre sistemas, bancos de dados NoSQL e estratégias de cache.

Não contempla processamento de pagamentos ou gerenciamento de pedidos.

## Créditos

Projeto desenvolvido a partir dos estudos de Java e Spring Boot no curso Java10x, com adaptações na implementação e organização do código.

## Autor

**Felipe Bernal**

[GitHub](https://github.com/FelipeBernall)