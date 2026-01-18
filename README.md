# 🛠️ Sistema de Suporte Técnico em Java

## 📌 Sobre o Projeto

Este projeto consiste em um **Sistema de Suporte Técnico** desenvolvido em **Java**, com persistência de dados em **MySQL** utilizando **JDBC**. A aplicação funciona via **terminal (console)** e simula o fluxo básico de um sistema real de atendimento técnico, permitindo o gerenciamento de usuários e chamados.

O objetivo principal é a **prática de conceitos fundamentais** de programação, organização de código e integração com banco de dados, sendo ideal para fins acadêmicos e portfólio.

<img width="1321" height="878" alt="image" src="https://github.com/user-attachments/assets/6276a765-1782-4d1b-9d6f-14441b00308a" />
---

## ⚙️ Funcionalidades

* Cadastro de usuários
* Abertura de chamados de suporte
* Listagem de chamados
* Encerramento de chamados com registro de solução

---

## 🧱 Estrutura do Projeto

O projeto está organizado seguindo boas práticas de separação de responsabilidades:

```
src/
├── app
│   └── Main.java
├── util
│   └── Menu.java
├── dao
│   ├── Conexao.java
│   ├── UsuarioDAO.java
│   └── ChamadoDAO.java
├── model
│   ├── Usuario.java
│   └── Chamado.java
```

* **app**: classe principal do sistema
* **util**: controle do menu e interação com o usuário
* **dao**: acesso ao banco de dados (padrão DAO)
* **model**: entidades do sistema

---

## 🗄️ Banco de Dados

O sistema utiliza **MySQL** com as principais tabelas:

### Usuários

* id
* nome
* email

### Chamados

* id
* titulo
* descricao
* status
* id_usuario
* data_abertura

---

## ▶️ Como Rodar o Projeto

### Pré-requisitos

* Java JDK 8 ou superior
* MySQL instalado e em execução
* MySQL Connector/J (driver JDBC)

### Passos para execução

1. Clone o repositório:

```bash
git clone https://github.com/seu-usuario/seu-repositorio.git
```

2. Crie o banco de dados e as tabelas no MySQL conforme a documentação do projeto.

3. Configure as credenciais do banco em `Conexao.java`:

* URL do banco
* Usuário
* Senha

4. Compile o projeto (a partir da raiz):

```bash
javac -cp ".:lib/mysql-connector-j-8.3.0.jar" src/app/Main.java src/util/Menu.java src/dao/*.java src/model/*.java
```

5. Execute o sistema:

```bash
java -cp ".:lib/mysql-connector-j-8.3.0.jar:src" app.Main
```

O sistema será iniciado no terminal com o menu interativo.

---

## 🚀 Tecnologias Utilizadas

* Java
* MySQL
* JDBC
* VS Code
* Git/GitHub

---

## 🎯 Objetivo Educacional

Este projeto foi desenvolvido com foco em:

* Programação Orientada a Objetos (POO)
* Operações CRUD
* Conexão Java + Banco de Dados
* Organização em camadas
* Simulação de um sistema real de suporte técnico

---

## 📈 Possíveis Melhorias Futuras

* Interface gráfica
* Autenticação de usuários
* Níveis de prioridade de chamados
* Histórico detalhado de atendimentos

---

## 👤 Autor

Projeto desenvolvido por **Gustavo**, com foco em aprendizado, prática e evolução na área de desenvolvimento de software.
