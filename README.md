# 💰 Desafio Técnico – Itaú | API de Transações

Este projeto implementa uma **API RESTful em Java (Spring Boot)** que processa e gerencia **transações financeiras**, calculando estatísticas em tempo real das transações recebidas nos últimos 60 segundos.

Desenvolvido como parte do **desafio técnico do Itaú**, o objetivo é demonstrar domínio em arquitetura de APIs, boas práticas de código, testes e documentação.

---

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.x**
- **Maven**
- **Spring Web**
- **Spring Validation (Jakarta)**
- **Swagger / OpenAPI 3**
- **Spring Boot Actuator (para métricas e monitoramento)**
- **JUnit 5 (para testes)**

---

## 🏗️ Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/itau/transactions/
│   │   ├── controller/      → Controladores REST (TransacaoController)
│   │   ├── model/           → Entidades e DTOs (Transacao, Estatisticas)
│   │   └── service/         → Lógica de negócio (TransacaoService)
│   └── resources/
│       └── application.properties
└── test/
    └── java/... (testes unitários opcionais)
```

---

## 🔌 Endpoints Principais

### ➕ Criar Transação
**POST** `/transacao`
**Request Body (JSON):**
```json

{
  "valor": 100.50,
  "dataHora": "2025-11-09T14:35:00Z"
}
```

**Responses:**

| Código | Descrição |
|--------|------------|
| `201 Created` | Transação registrada com sucesso |
| `422 Unprocessable Entity` | Data fora da janela de 60 segundos |

---

### ❌ Deletar Todas as Transações
**DELETE** `/transacao`

**Responses:**

| Código | Descrição |
|--------|-----------|
| `204 No Content`   | 
Todas as transações foram removidas com sucesso |

---

### 📊 Obter Estatísticas
**GET** `/transacao/estatistica`

**Response Example:**
```json
{
  "soma": 1500.75,
  "media": 300.15,
  "max": 900.00,
  "min": 50.00,
  "quantidade": 5
}
```
**Responses:**

| Código | Descrição                        |
|--------|----------------------------------|
| `200 OK` | Estatísticas retornadas com sucesso |

---

## 🧠 Regras de Negócio

- Apenas transações com **timestamp dentro dos últimos 60 segundos** são consideradas válidas.
- O sistema mantém todas as transações em memória, simulando um fluxo em tempo real.
- As estatísticas são calculadas dinamicamente (sem persistência em banco de dados).

---

## 📘 Documentação Swagger

Após rodar o projeto, acesse:
```
http://localhost:8080/swagger-ui/index.html
```

A interface permite testar os endpoints diretamente no navegador.

---

## 🧩 Executando o Projeto

### 1️⃣ Clonar o repositório
```bash
git clone https://github.com/seu-usuario/transactions-api-itau.git
cd transactions-api-itau
```

### 2️⃣ Build e execução
```bash
mvn clean package
java -jar target/transactions-api-1.0.0.jar
```

O servidor estará disponível em:
```
http://localhost:8080
```

---

## ⚙️ Monitoramento e Métricas (Opcional)

Se o **Spring Boot Actuator** estiver habilitado:
```
http://localhost:8080/actuator/health
http://localhost:8080/actuator/metrics
```

---

## ✅ Status Final do Desafio

| Critério | Status |
|-----------|---------|
| API funcional com Spring Boot | ✅ |
| Requisições válidas (POST, GET, DELETE) | ✅ |
| Validações de entrada | ✅ |
| Respostas HTTP corretas | ✅ |
| Swagger documentado | ✅ |
| Boas práticas e camadas limpas | ✅ |
| Testado via Postman | ✅ |
| Métricas e healthcheck | ✅ (opcional) |

---

## 👨‍💻 Autor

**Seu Nome**  
Desenvolvedor Backend Java | Spring Boot  
📧 jjorgefilho@outlook.com  
🔗 [LinkedIn](https://www.linkedin.com/in/mesquitaforall/)  
🔗 [GitHub](https://github.com/Rxmainless)

---

> _"Construído com foco em código limpo, escalabilidade e clareza."_ 🧩
