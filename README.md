# Sistema de Cadastro de Usuários em Java

Projeto simples de **cadastro e autenticação de usuários** desenvolvido em **Java**, com **criptografia de senha** e **integração com banco de dados PostgreSQL**.

Este projeto foi criado com o objetivo de **praticar conceitos fundamentais de desenvolvimento backend**, incluindo arquitetura em camadas, acesso a banco de dados e segurança básica de autenticação.

---

# 🚀 Tecnologias Utilizadas

* Java
* JDBC
* PostgreSQL
* BCrypt (criptografia de senha)
* Git e GitHub

---

# 📁 Estrutura do Projeto

O projeto segue uma organização em camadas para facilitar manutenção e escalabilidade.

```
login-system
│
├── database
│   └── Conexao.java
│
├── model
│   └── Usuario.java
│
├── repository
│   └── UsuarioRepository.java
│
├── service
│   └── AuthService.java
│
└── ui
    ├── TelaCadastro.java
    └── TelaLogin.java
```

### Camadas

**database**

* Responsável pela conexão com o banco de dados.

**model**

* Representa as entidades do sistema.

**repository**

* Responsável pelas operações de banco de dados (CRUD).

**service**

* Contém regras de negócio, como criptografia e verificação de senha.

**ui**

* Interface de interação com o usuário.

---

# 🔐 Segurança

As senhas são armazenadas de forma segura utilizando **BCrypt**, evitando armazenamento de senhas em texto puro.

Exemplo de criptografia:

```java
String hash = BCrypt.hashpw(senha, BCrypt.gensalt());
```

Verificação de senha:

```java
BCrypt.checkpw(senhaDigitada, hash);
```

---

# 🗄️ Configuração do Banco de Dados

Criar o banco de dados:

```sql
CREATE DATABASE conexao;
```

Criar a tabela de usuários:

```sql
CREATE TABLE usuarios (
    id SERIAL PRIMARY KEY,
    email VARCHAR(100) UNIQUE NOT NULL,
    senha VARCHAR(255) NOT NULL
);
```

---

# ⚙️ Configuração da Conexão

Arquivo:

```
Conexao.java
```

Exemplo de configuração:

```java
private static final String URL =
"jdbc:postgresql://localhost:5432/conexao";

private static final String USUARIO = "postgres";
private static final String SENHA = "sua_senha";
```

---

# ▶️ Como Executar o Projeto

1. Clonar o repositório

```
git clone https://github.com/DanloxBR/Cadastro.git
```

2. Abrir o projeto em sua IDE Java.

3. Configurar o banco PostgreSQL.

4. Executar a classe principal do projeto.

---

# 📌 Funcionalidades

✔ Cadastro de usuários
✔ Criptografia de senha
✔ Conexão com banco PostgreSQL
✔ Estrutura em camadas
✔ Separação de responsabilidades

---

# 🎯 Objetivo do Projeto

Este projeto foi desenvolvido com foco em:

* Prática de desenvolvimento backend em Java
* Aplicação de boas práticas de arquitetura
* Integração com banco de dados
* Implementação de autenticação básica

---

# 👨‍💻 Autor

Daniel Oliveira

GitHub:
https://github.com/DanloxBR
