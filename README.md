# 📩 Message Server

API desenvolvida em **Spring Boot** para processamento de mensagens a partir de arquivos Excel (.xlsx), com persistência em banco de dados H2.

---

## 🚀 Funcionalidades

* 📥 Upload de planilha Excel
* 📊 Leitura e processamento de dados
* 💾 Persistência em banco de dados (H2)
* 📄 Estrutura baseada em boas práticas (Controller, Service, Repository, DTO)
* ⚡ Processamento em lote de mensagens

---

## 🧱 Tecnologias utilizadas

* Java 17+
* Spring Boot
* Spring Data JPA
* H2 Database
* Apache POI (leitura de Excel)
* Maven

---

## 📁 Estrutura do projeto

```
src/main/java/com/example/demo
 ├── controller      → Camada de entrada (API REST)
 ├── service         → Regras de negócio
 ├── repository      → Acesso ao banco (JPA)
 ├── entity          → Entidades do banco
 ├── dto             → Objetos de transferência
 ├── exception       → Tratamento de erros
 └── DemoApplication → Classe principal
```

---

## 📊 Formato da planilha (Excel)

A planilha deve conter exatamente as seguintes colunas:

| mensagem | remetente | destinatario |
| -------- | --------- | ------------ |
| Olá      | Leo       | João         |
| Teste    | Maria     | Carlos       |

### 📌 Regras importantes:

* A primeira linha deve ser o cabeçalho
* Os dados começam na segunda linha
* As colunas devem estar na ordem correta:

    1. mensagem
    2. remetente
    3. destinatario
* Todas as células devem estar preenchidas
* O tipo das células deve ser **texto**

---

## ⚙️ Como rodar o projeto localmente

### ✅ Pré-requisitos

* Java 17 ou superior
* Maven instalado
* Git instalado
* IDE recomendada: IntelliJ

---

### ▶️ Passo a passo

#### 1. Clone o repositório

```bash
git clone https://github.com/leonardogit/MessageServer.git
```

#### 2. Acesse o projeto

```bash
cd MessageServer
```

#### 3. Acesse a branch correta

```bash
git checkout feature/implement-consume-excel
```

#### 4. Execute a aplicação

Via Maven:

```bash
mvn spring-boot:run
```

Ou rodando a classe principal:

```
DemoApplication.java
```

---

## 🌐 Acessando a aplicação

Após iniciar, a aplicação estará disponível em:

```
http://localhost:8080
```

---

## 🧪 Testando a API

### 📤 Upload de Excel

**Endpoint:**

```
POST /mensagens/upload-excel
```

### 📌 Como testar no Postman

1. Vá em **Body**
2. Selecione **form-data**
3. Configure:

| KEY  | TYPE | VALUE               |
| ---- | ---- | ------------------- |
| file | File | (seu arquivo .xlsx) |

4. Clique em **Send**

---

## 🗄️ Banco de dados H2

### 🔗 Acesse o console:

```
http://localhost:8080/h2-console
```

### ⚙️ Configuração:

* JDBC URL: `jdbc:h2:mem:testdb`
* User: `sa`
* Password: (vazio)

---

## 🔄 Fluxo da aplicação

```
Excel (.xlsx)
     ↓
Upload via API
     ↓
Service processa linha a linha
     ↓
Conversão para entidade
     ↓
Persistência no banco (H2)
```

---

## ⚠️ Possíveis erros e soluções

### ❌ Erro ao ler Excel

* Verifique se o arquivo é `.xlsx`
* Verifique se as colunas estão corretas

---

### ❌ NullPointerException

* Pode haver células vazias
* Verifique se todas as colunas estão preenchidas

---

### ❌ Cannot get STRING from NUMERIC cell

* Formate as células como **Texto** no Excel

---

## 🚀 Melhorias futuras

* 🔄 Integração com AWS SQS (processamento assíncrono)
* 📲 Envio de mensagens via API (WhatsApp)
* 📊 Relatório de sucesso/erro por linha
* ✅ Validação com Bean Validation (`@Valid`)
* 🧪 Testes automatizados (JUnit + Mockito)
* 🐳 Dockerização da aplicação
* ☁️ Deploy na AWS (EC2 ou ECS)

---

## 💡 Arquitetura (nível profissional)

O projeto segue o padrão em camadas:

```
Controller → Service → Repository → Banco
```

Separando responsabilidades:

* Controller → entrada HTTP
* Service → regras de negócio
* Repository → acesso a dados

---

## 👨‍💻 Autor

**Leonardo Camargos**

---

## 📄 Licença

Este projeto foi desenvolvido para fins de estudo e aprendizado.
