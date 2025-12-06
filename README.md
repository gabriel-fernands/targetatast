# Sales Management API

API REST desenvolvida em **Java 21** com **Spring Boot 3** para gerenciamento de comissões de vendedores, movimentações de estoque e cálculo de juros por atraso.

## 📋 Índice

- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Funcionalidades](#funcionalidades)
- [Requisitos](#requisitos)
- [Instalação e Execução](#instalação-e-execução)
- [Documentação da API](#documentação-da-api)
- [Módulos](#módulos)
  - [1. Comissões](#1-comissões)
  - [2. Estoque](#2-estoque)
  - [3. Juros](#3-juros)
- [Exemplos de Uso](#exemplos-de-uso)
- [Testes](#testes)
- [Estrutura do Projeto](#estrutura-do-projeto)

---

## 🚀 Tecnologias Utilizadas

- **Java 21** - Linguagem de programação
- **Spring Boot 3.2.0** - Framework principal
- **Spring Data JPA** - Persistência de dados
- **H2 Database** - Banco de dados em memória
- **Lombok** - Redução de código boilerplate
- **Springdoc OpenAPI** - Documentação automática (Swagger)
- **Maven** - Gerenciamento de dependências
- **JUnit 5** - Testes unitários

---

## ✨ Funcionalidades

### 1. **Módulo de Comissões**
Calcula comissões de vendedores baseado em regras progressivas:
- Vendas abaixo de R$ 100,00: **sem comissão**
- Vendas entre R$ 100,00 e R$ 499,99: **1% de comissão**
- Vendas a partir de R$ 500,00: **5% de comissão**

### 2. **Módulo de Estoque**
Gerencia produtos e movimentações de estoque:
- Cadastro de produtos com código, descrição e quantidade
- Registro de movimentações (entrada/saída)
- Número identificador único para cada movimentação
- Histórico completo de movimentações por produto
- Validação de estoque insuficiente

### 3. **Módulo de Juros**
Calcula juros por atraso de pagamento:
- Taxa de **2,5% ao dia** sobre o valor original
- Cálculo baseado na data de vencimento
- Simulação de juros para datas futuras

---

## 📦 Requisitos

- **Java 21** ou superior
- **Maven 3.8+**
- **Git** (para clonar o repositório)

---

## 🔧 Instalação e Execução

### 1. Clone ou extraia o projeto

```bash
cd spring-api
```

### 2. Compile o projeto

```bash
mvn clean install
```

### 3. Execute a aplicação

```bash
mvn spring-boot:run
```

A API estará disponível em: **http://localhost:8080/api**

### 4. Acesse a documentação Swagger

Abra o navegador e acesse:

```
http://localhost:8080/api/swagger-ui.html
```

### 5. Console H2 (opcional)

Para visualizar o banco de dados em memória:

```
http://localhost:8080/api/h2-console
```

**Credenciais:**
- JDBC URL: `jdbc:h2:mem:salesdb`
- Username: `sa`
- Password: *(deixe em branco)*

---

## 📚 Documentação da API

A API possui documentação interativa gerada automaticamente com **Swagger/OpenAPI**.

**Acesso:** http://localhost:8080/api/swagger-ui.html

Todos os endpoints possuem:
- Descrição detalhada
- Parâmetros de entrada
- Exemplos de request/response
- Códigos de status HTTP

---

## 🎯 Módulos

### 1. Comissões

#### **POST** `/api/comissoes/calcular`

Calcula comissões de vendedores baseado em uma lista de vendas.

**Request Body:**
```json
{
  "vendas": [
    { "vendedor": "João Silva", "valor": 1200.50 },
    { "vendedor": "João Silva", "valor": 950.75 },
    { "vendedor": "Maria Souza", "valor": 2100.40 }
  ]
}
```

**Response:**
```json
[
  {
    "vendedor": "João Silva",
    "totalVendas": 2151.25,
    "totalComissao": 107.56,
    "quantidadeVendas": 2
  },
  {
    "vendedor": "Maria Souza",
    "totalVendas": 2100.40,
    "totalComissao": 105.02,
    "quantidadeVendas": 1
  }
]
```

#### **GET** `/api/comissoes/vendas`

Lista todas as vendas registradas.

#### **GET** `/api/comissoes/vendas/{vendedor}`

Lista vendas de um vendedor específico.

---

### 2. Estoque

#### **POST** `/api/estoque/inicializar`

Inicializa o estoque com produtos.

**Request Body:**
```json
{
  "estoque": [
    {
      "codigoProduto": 101,
      "descricaoProduto": "Caneta Azul",
      "estoque": 150
    },
    {
      "codigoProduto": 102,
      "descricaoProduto": "Caderno Universitário",
      "estoque": 75
    }
  ]
}
```

#### **POST** `/api/estoque/movimentacao`

Registra uma movimentação de estoque (entrada ou saída).

**Request Body:**
```json
{
  "codigoProduto": 101,
  "tipo": "SAIDA",
  "quantidade": 10,
  "descricao": "Venda para cliente X"
}
```

**Response:**
```json
{
  "numeroIdentificador": "MOV-A3B5C7D9",
  "codigoProduto": 101,
  "descricaoProduto": "Caneta Azul",
  "tipo": "SAIDA",
  "quantidade": 10,
  "descricao": "Venda para cliente X",
  "estoqueAnterior": 150,
  "estoqueAtual": 140,
  "dataHora": "2024-01-15T14:30:00"
}
```

#### **GET** `/api/estoque/produtos`

Lista todos os produtos cadastrados.

#### **GET** `/api/estoque/produtos/{codigoProduto}`

Busca um produto específico pelo código.

#### **GET** `/api/estoque/movimentacoes`

Lista todas as movimentações registradas.

#### **GET** `/api/estoque/movimentacoes/{codigoProduto}`

Lista movimentações de um produto específico.

---

### 3. Juros

#### **POST** `/api/juros/calcular`

Calcula juros baseado na data de vencimento e data atual.

**Request Body:**
```json
{
  "valorOriginal": 1000.00,
  "dataVencimento": "2024-01-01"
}
```

**Response:**
```json
{
  "valorOriginal": 1000.00,
  "dataVencimento": "2024-01-01",
  "dataCalculo": "2024-01-15",
  "diasAtraso": 14,
  "taxaDiaria": 0.025,
  "valorJuros": 350.00,
  "valorTotal": 1350.00,
  "observacao": "Pagamento em atraso. Juros de 2,5% ao dia aplicados sobre 14 dia(s)."
}
```

#### **POST** `/api/juros/simular?dataSimulacao=2024-02-01`

Simula cálculo de juros para uma data específica.

---

## 💡 Exemplos de Uso

### Exemplo 1: Calcular Comissões do Time Comercial

```bash
curl -X POST http://localhost:8080/api/comissoes/calcular \
  -H "Content-Type: application/json" \
  -d '{
    "vendas": [
      { "vendedor": "João Silva", "valor": 1200.50 },
      { "vendedor": "João Silva", "valor": 950.75 },
      { "vendedor": "Maria Souza", "valor": 2100.40 },
      { "vendedor": "Maria Souza", "valor": 1350.60 }
    ]
  }'
```

### Exemplo 2: Inicializar Estoque

```bash
curl -X POST http://localhost:8080/api/estoque/inicializar \
  -H "Content-Type: application/json" \
  -d '{
    "estoque": [
      { "codigoProduto": 101, "descricaoProduto": "Caneta Azul", "estoque": 150 },
      { "codigoProduto": 102, "descricaoProduto": "Caderno Universitário", "estoque": 75 },
      { "codigoProduto": 103, "descricaoProduto": "Borracha Branca", "estoque": 200 }
    ]
  }'
```

### Exemplo 3: Registrar Saída de Estoque

```bash
curl -X POST http://localhost:8080/api/estoque/movimentacao \
  -H "Content-Type: application/json" \
  -d '{
    "codigoProduto": 101,
    "tipo": "SAIDA",
    "quantidade": 25,
    "descricao": "Venda para Escola Municipal"
  }'
```

### Exemplo 4: Calcular Juros de Pagamento Atrasado

```bash
curl -X POST http://localhost:8080/api/juros/calcular \
  -H "Content-Type: application/json" \
  -d '{
    "valorOriginal": 1500.00,
    "dataVencimento": "2024-01-01"
  }'
```

---

## 🧪 Testes

O projeto inclui testes unitários para os serviços principais.

### Executar todos os testes

```bash
mvn test
```

### Testes Implementados

- **ComissaoServiceTest**: Valida cálculo de comissões em diferentes faixas
- **JurosServiceTest**: Valida cálculo de juros e simulações

---

## 📁 Estrutura do Projeto

```
spring-api/
├── src/
│   ├── main/
│   │   ├── java/com/salesmanagement/
│   │   │   ├── SalesManagementApiApplication.java
│   │   │   ├── config/
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── commission/
│   │   │   │   ├── controller/ComissaoController.java
│   │   │   │   ├── service/ComissaoService.java
│   │   │   │   ├── entity/Venda.java
│   │   │   │   ├── repository/VendaRepository.java
│   │   │   │   └── dto/
│   │   │   ├── estoque/
│   │   │   │   ├── controller/EstoqueController.java
│   │   │   │   ├── service/EstoqueService.java
│   │   │   │   ├── entity/
│   │   │   │   ├── repository/
│   │   │   │   └── dto/
│   │   │   └── juros/
│   │   │       ├── controller/JurosController.java
│   │   │       ├── service/JurosService.java
│   │   │       └── dto/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/salesmanagement/
│           ├── commission/service/ComissaoServiceTest.java
│           └── juros/service/JurosServiceTest.java
├── pom.xml
└── README.md
```

---

## 🎨 Padrões e Boas Práticas

- **Arquitetura em Camadas**: Controller → Service → Repository
- **DTOs**: Separação entre entidades de domínio e objetos de transferência
- **Validação**: Uso de Bean Validation (Jakarta Validation)
- **Tratamento Global de Exceções**: `@RestControllerAdvice`
- **Documentação**: Swagger/OpenAPI automático
- **Testes**: Cobertura de testes unitários
- **Logs**: SLF4J com Logback

---

## 📝 Notas Importantes

1. **Banco de Dados**: A aplicação usa H2 em memória, os dados são perdidos ao reiniciar
2. **Configuração**: Todas as configurações estão em `application.properties`
3. **Porta**: A API roda na porta 8080 por padrão
4. **Context Path**: Todos os endpoints têm o prefixo `/api`

---

## 🤝 Contribuindo

Para contribuir com o projeto:

1. Faça um fork do repositório
2. Crie uma branch para sua feature (`git checkout -b feature/nova-funcionalidade`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova funcionalidade'`)
4. Push para a branch (`git push origin feature/nova-funcionalidade`)
5. Abra um Pull Request

---

## 📄 Licença

Este projeto está sob a licença MIT.

---

## 👨‍💻 Autor

**Manus AI**

Para dúvidas ou sugestões, abra uma issue no repositório.
