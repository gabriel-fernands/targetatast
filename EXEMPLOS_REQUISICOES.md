# Exemplos de Requisições - Sales Management API

Este documento contém exemplos práticos de requisições para testar todos os endpoints da API.

---

## 📌 Configuração Base

**Base URL**: `http://localhost:8080/api`

**Headers necessários**:
```
Content-Type: application/json
```

---

## 1️⃣ Módulo de Comissões

### 1.1 Calcular Comissões (Dados do Desafio)

**Endpoint**: `POST /comissoes/calcular`

```json
{
  "vendas": [
    { "vendedor": "João Silva", "valor": 1200.50 },
    { "vendedor": "João Silva", "valor": 950.75 },
    { "vendedor": "João Silva", "valor": 1800.00 },
    { "vendedor": "João Silva", "valor": 1400.30 },
    { "vendedor": "João Silva", "valor": 1100.90 },
    { "vendedor": "João Silva", "valor": 1550.00 },
    { "vendedor": "João Silva", "valor": 1700.80 },
    { "vendedor": "João Silva", "valor": 250.30 },
    { "vendedor": "João Silva", "valor": 480.75 },
    { "vendedor": "João Silva", "valor": 320.40 },
    
    { "vendedor": "Maria Souza", "valor": 2100.40 },
    { "vendedor": "Maria Souza", "valor": 1350.60 },
    { "vendedor": "Maria Souza", "valor": 950.20 },
    { "vendedor": "Maria Souza", "valor": 1600.75 },
    { "vendedor": "Maria Souza", "valor": 1750.00 },
    { "vendedor": "Maria Souza", "valor": 1450.90 },
    { "vendedor": "Maria Souza", "valor": 400.50 },
    { "vendedor": "Maria Souza", "valor": 180.20 },
    { "vendedor": "Maria Souza", "valor": 90.75 },
    
    { "vendedor": "Carlos Oliveira", "valor": 800.50 },
    { "vendedor": "Carlos Oliveira", "valor": 1200.00 },
    { "vendedor": "Carlos Oliveira", "valor": 1950.30 },
    { "vendedor": "Carlos Oliveira", "valor": 1750.80 },
    { "vendedor": "Carlos Oliveira", "valor": 1300.60 },
    { "vendedor": "Carlos Oliveira", "valor": 300.40 },
    { "vendedor": "Carlos Oliveira", "valor": 500.00 },
    { "vendedor": "Carlos Oliveira", "valor": 125.75 },
    
    { "vendedor": "Ana Lima", "valor": 1000.00 },
    { "vendedor": "Ana Lima", "valor": 1100.50 },
    { "vendedor": "Ana Lima", "valor": 1250.75 },
    { "vendedor": "Ana Lima", "valor": 1400.20 },
    { "vendedor": "Ana Lima", "valor": 1550.90 },
    { "vendedor": "Ana Lima", "valor": 1650.00 },
    { "vendedor": "Ana Lima", "valor": 75.30 },
    { "vendedor": "Ana Lima", "valor": 420.90 },
    { "vendedor": "Ana Lima", "valor": 315.40 }
  ]
}
```

**Resposta Esperada**:
```json
[
  {
    "vendedor": "João Silva",
    "totalVendas": 10754.70,
    "totalComissao": 497.29,
    "quantidadeVendas": 10
  },
  {
    "vendedor": "Maria Souza",
    "totalVendas": 9875.30,
    "totalComissao": 447.78,
    "quantidadeVendas": 9
  },
  {
    "vendedor": "Carlos Oliveira",
    "totalVendas": 7928.35,
    "totalComissao": 371.68,
    "quantidadeVendas": 8
  },
  {
    "vendedor": "Ana Lima",
    "totalVendas": 7763.95,
    "totalComissao": 382.01,
    "quantidadeVendas": 9
  }
]
```

### 1.2 Listar Todas as Vendas

**Endpoint**: `GET /comissoes/vendas`

Sem body. Retorna todas as vendas registradas.

### 1.3 Listar Vendas por Vendedor

**Endpoint**: `GET /comissoes/vendas/João Silva`

Sem body. Retorna apenas as vendas de João Silva.

---

## 2️⃣ Módulo de Estoque

### 2.1 Inicializar Estoque (Dados do Desafio)

**Endpoint**: `POST /estoque/inicializar`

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
    },
    {
      "codigoProduto": 103,
      "descricaoProduto": "Borracha Branca",
      "estoque": 200
    },
    {
      "codigoProduto": 104,
      "descricaoProduto": "Lápis Preto HB",
      "estoque": 320
    },
    {
      "codigoProduto": 105,
      "descricaoProduto": "Marcador de Texto Amarelo",
      "estoque": 90
    }
  ]
}
```

### 2.2 Registrar Entrada de Estoque

**Endpoint**: `POST /estoque/movimentacao`

```json
{
  "codigoProduto": 101,
  "tipo": "ENTRADA",
  "quantidade": 50,
  "descricao": "Compra de fornecedor - Nota Fiscal 12345"
}
```

**Resposta Esperada**:
```json
{
  "numeroIdentificador": "MOV-A3B5C7D9",
  "codigoProduto": 101,
  "descricaoProduto": "Caneta Azul",
  "tipo": "ENTRADA",
  "quantidade": 50,
  "descricao": "Compra de fornecedor - Nota Fiscal 12345",
  "estoqueAnterior": 150,
  "estoqueAtual": 200,
  "dataHora": "2024-01-15T14:30:00"
}
```

### 2.3 Registrar Saída de Estoque

**Endpoint**: `POST /estoque/movimentacao`

```json
{
  "codigoProduto": 102,
  "tipo": "SAIDA",
  "quantidade": 25,
  "descricao": "Venda para Escola Municipal - Pedido 789"
}
```

**Resposta Esperada**:
```json
{
  "numeroIdentificador": "MOV-F8E2D1A4",
  "codigoProduto": 102,
  "descricaoProduto": "Caderno Universitário",
  "tipo": "SAIDA",
  "quantidade": 25,
  "descricao": "Venda para Escola Municipal - Pedido 789",
  "estoqueAnterior": 75,
  "estoqueAtual": 50,
  "dataHora": "2024-01-15T14:35:00"
}
```

### 2.4 Tentativa de Saída com Estoque Insuficiente (Erro)

**Endpoint**: `POST /estoque/movimentacao`

```json
{
  "codigoProduto": 105,
  "tipo": "SAIDA",
  "quantidade": 150,
  "descricao": "Tentativa de venda grande"
}
```

**Resposta de Erro**:
```json
{
  "timestamp": "2024-01-15T14:40:00",
  "status": 400,
  "message": "Estoque insuficiente. Disponível: 90, Solicitado: 150"
}
```

### 2.5 Listar Todos os Produtos

**Endpoint**: `GET /estoque/produtos`

Sem body. Retorna todos os produtos com estoque atual.

### 2.6 Buscar Produto Específico

**Endpoint**: `GET /estoque/produtos/101`

Sem body. Retorna apenas o produto com código 101.

### 2.7 Listar Todas as Movimentações

**Endpoint**: `GET /estoque/movimentacoes`

Sem body. Retorna todas as movimentações registradas.

### 2.8 Listar Movimentações por Produto

**Endpoint**: `GET /estoque/movimentacoes/101`

Sem body. Retorna apenas movimentações do produto 101.

---

## 3️⃣ Módulo de Juros

### 3.1 Calcular Juros (Pagamento Atrasado)

**Endpoint**: `POST /juros/calcular`

```json
{
  "valorOriginal": 1000.00,
  "dataVencimento": "2024-01-01"
}
```

**Resposta Esperada** (considerando data atual 15/01/2024):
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

### 3.2 Calcular Juros (Pagamento no Prazo)

**Endpoint**: `POST /juros/calcular`

```json
{
  "valorOriginal": 500.00,
  "dataVencimento": "2024-12-31"
}
```

**Resposta Esperada**:
```json
{
  "valorOriginal": 500.00,
  "dataVencimento": "2024-12-31",
  "dataCalculo": "2024-01-15",
  "diasAtraso": 0,
  "taxaDiaria": 0.025,
  "valorJuros": 0.00,
  "valorTotal": 500.00,
  "observacao": "Pagamento dentro do prazo. Sem juros."
}
```

### 3.3 Simular Juros para Data Futura

**Endpoint**: `POST /juros/simular?dataSimulacao=2024-02-01`

```json
{
  "valorOriginal": 1500.00,
  "dataVencimento": "2024-01-01"
}
```

**Resposta Esperada**:
```json
{
  "valorOriginal": 1500.00,
  "dataVencimento": "2024-01-01",
  "dataCalculo": "2024-02-01",
  "diasAtraso": 31,
  "taxaDiaria": 0.025,
  "valorJuros": 1162.50,
  "valorTotal": 2662.50,
  "observacao": "Simulação: Juros de 2,5% ao dia aplicados sobre 31 dia(s)."
}
```

---

## 🧪 Testando com cURL

### Exemplo 1: Calcular Comissões

```bash
curl -X POST http://localhost:8080/api/comissoes/calcular \
  -H "Content-Type: application/json" \
  -d '{
    "vendas": [
      { "vendedor": "João Silva", "valor": 1200.50 },
      { "vendedor": "Maria Souza", "valor": 2100.40 }
    ]
  }'
```

### Exemplo 2: Inicializar Estoque

```bash
curl -X POST http://localhost:8080/api/estoque/inicializar \
  -H "Content-Type: application/json" \
  -d '{
    "estoque": [
      { "codigoProduto": 101, "descricaoProduto": "Caneta Azul", "estoque": 150 }
    ]
  }'
```

### Exemplo 3: Registrar Movimentação

```bash
curl -X POST http://localhost:8080/api/estoque/movimentacao \
  -H "Content-Type: application/json" \
  -d '{
    "codigoProduto": 101,
    "tipo": "SAIDA",
    "quantidade": 10,
    "descricao": "Venda teste"
  }'
```

### Exemplo 4: Calcular Juros

```bash
curl -X POST http://localhost:8080/api/juros/calcular \
  -H "Content-Type: application/json" \
  -d '{
    "valorOriginal": 1000.00,
    "dataVencimento": "2024-01-01"
  }'
```

---

## 📝 Notas Importantes

1. **Ordem de Execução**: Para testar o módulo de estoque, primeiro execute a inicialização antes de registrar movimentações
2. **Datas**: Use o formato ISO 8601 para datas: `YYYY-MM-DD`
3. **Valores Decimais**: Use ponto (.) como separador decimal
4. **Tipos de Movimentação**: Apenas `ENTRADA` ou `SAIDA` são aceitos
5. **Validações**: A API valida todos os campos obrigatórios e retorna mensagens de erro descritivas

---

## 🔍 Testando via Swagger

A forma mais fácil de testar é usando a interface Swagger:

1. Acesse: http://localhost:8080/api/swagger-ui.html
2. Escolha o endpoint desejado
3. Clique em "Try it out"
4. Preencha os dados
5. Clique em "Execute"

A interface Swagger mostra exemplos, validações e permite testar todos os endpoints de forma interativa.
