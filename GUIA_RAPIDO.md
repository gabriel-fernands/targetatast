# 🚀 Guia Rápido - Sales Management API

## ⚡ Início Rápido (5 minutos)

### 1. Pré-requisitos

Certifique-se de ter instalado:
- **Java 21** - [Download aqui](https://www.oracle.com/java/technologies/downloads/#java21)
- **Maven 3.8+** - [Download aqui](https://maven.apache.org/download.cgi)

Verifique as instalações:
```bash
java -version   # Deve mostrar Java 21
mvn -version    # Deve mostrar Maven 3.8+
```

### 2. Executar a API

```bash
# Entre no diretório do projeto
cd spring-api

# Execute a aplicação
mvn spring-boot:run
```

Aguarde a mensagem: `Started SalesManagementApiApplication in X seconds`

### 3. Acessar a Documentação Interativa

Abra no navegador: **http://localhost:8080/api/swagger-ui.html**

### 4. Testar os 3 Módulos

#### 📊 Módulo 1: Comissões

**Endpoint**: `POST /api/comissoes/calcular`

Cole este JSON no Swagger:
```json
{
  "vendas": [
    { "vendedor": "João Silva", "valor": 1200.50 },
    { "vendedor": "João Silva", "valor": 950.75 },
    { "vendedor": "Maria Souza", "valor": 2100.40 }
  ]
}
```

**Resultado**: Comissões calculadas por vendedor

---

#### 📦 Módulo 2: Estoque

**Passo 1**: Inicializar estoque - `POST /api/estoque/inicializar`

```json
{
  "estoque": [
    { "codigoProduto": 101, "descricaoProduto": "Caneta Azul", "estoque": 150 },
    { "codigoProduto": 102, "descricaoProduto": "Caderno", "estoque": 75 }
  ]
}
```

**Passo 2**: Registrar movimentação - `POST /api/estoque/movimentacao`

```json
{
  "codigoProduto": 101,
  "tipo": "SAIDA",
  "quantidade": 10,
  "descricao": "Venda para cliente X"
}
```

**Resultado**: Número identificador único + estoque atualizado

---

#### 💰 Módulo 3: Juros

**Endpoint**: `POST /api/juros/calcular`

```json
{
  "valorOriginal": 1000.00,
  "dataVencimento": "2024-01-01"
}
```

**Resultado**: Cálculo de juros de 2,5% ao dia

---

## 📋 Resumo dos Endpoints

| Módulo | Método | Endpoint | Descrição |
|--------|--------|----------|-----------|
| Comissões | POST | `/api/comissoes/calcular` | Calcula comissões de vendedores |
| Comissões | GET | `/api/comissoes/vendas` | Lista todas as vendas |
| Estoque | POST | `/api/estoque/inicializar` | Inicializa produtos |
| Estoque | POST | `/api/estoque/movimentacao` | Registra entrada/saída |
| Estoque | GET | `/api/estoque/produtos` | Lista produtos |
| Estoque | GET | `/api/estoque/movimentacoes` | Lista movimentações |
| Juros | POST | `/api/juros/calcular` | Calcula juros por atraso |
| Juros | POST | `/api/juros/simular` | Simula juros para data futura |

---

## 🔧 Comandos Úteis

```bash
# Compilar o projeto
mvn clean install

# Executar testes
mvn test

# Gerar JAR executável
mvn clean package

# Executar JAR
java -jar target/sales-management-api-1.0.0.jar

# Acessar console H2 (banco de dados)
# URL: http://localhost:8080/api/h2-console
# JDBC URL: jdbc:h2:mem:salesdb
# User: sa
# Password: (vazio)
```

---

## 📝 Regras de Negócio

### Comissões
- Vendas < R$100,00 → **0% de comissão**
- Vendas entre R$100,00 e R$499,99 → **1% de comissão**
- Vendas ≥ R$ 500,00 → **5% de comissão**

### Estoque
- Cada movimentação gera um **número identificador único**
- Movimentações de **ENTRADA** aumentam o estoque
- Movimentações de **SAIDA** diminuem o estoque
- Sistema **valida estoque insuficiente** antes de permitir saída

### Juros
- Taxa fixa de **2,5% ao dia**
- Cálculo baseado em **dias corridos** de atraso
- Fórmula: `Juros = Valor Original × 0,025 × Dias de Atraso`
- Valor Total = Valor Original + Juros

---

## ❓ Solução de Problemas

### Erro: "Java version not supported"
**Solução**: Instale Java 21 e configure a variável `JAVA_HOME`

### Erro: "Port 8080 already in use"
**Solução**: Altere a porta em `src/main/resources/application.properties`:
```properties
server.port=8081
```

### Erro ao compilar
**Solução**: Limpe o cache do Maven:
```bash
mvn clean
mvn install -U
```

---

## 📚 Documentação Completa

Para mais detalhes, consulte:
- **README.md** - Documentação completa da API
- **EXEMPLOS_REQUISICOES.md** - Exemplos detalhados de todas as requisições

---

## 🎯 Próximos Passos

1. ✅ Execute a API
2. ✅ Teste os 3 módulos via Swagger
3. ✅ Explore os exemplos em `EXEMPLOS_REQUISICOES.md`
4. ✅ Personalize conforme suas necessidades

**Dúvidas?** Consulte a documentação completa no README.md
