# Projeto Spring Boot - Estudos e Prática

## 📚 Sobre o Projeto

Este projeto foi desenvolvido com o objetivo de praticar conceitos de desenvolvimento backend utilizando Java e Spring Boot. Durante o desenvolvimento, foram aplicados conhecimentos relacionados à criação de APIs REST, documentação com Swagger/OpenAPI, integração com banco de dados H2 e organização de camadas da aplicação.

O projeto foi construído como parte dos estudos e replicação de exemplos práticos para reforçar o aprendizado em:

* Java
* Spring Boot
* Maven
* APIs REST
* Swagger / OpenAPI
* Padrões de projeto

---

# 🚀 Tecnologias Utilizadas

* Java 21
* Spring Boot
* Maven
* Spring Web
* Spring Data JPA
* H2 Database
* Swagger / OpenAPI
* IntelliJ IDEA
* Git e GitHub

---

# 📁 Estrutura do Projeto

```bash
src
 ┣ main
 ┃ ┣ java
 ┃ ┃ ┗ com/seuprojeto
 ┃ ┣ resources
 ┃ ┃ ┣ application.properties
 ┃ ┃ ┗ data.sql
 ┃ ┗ test
 ┗ pom.xml
```

---

# ⚙️ Como Executar o Projeto

## 1️⃣ Clonar o repositório

```bash
git clone https://github.com/seu-usuario/seu-repositorio.git
```

## 2️⃣ Abrir no IntelliJ IDEA

* Abra o IntelliJ IDEA
* Clique em **Open**
* Selecione a pasta do projeto
* Aguarde o Maven baixar as dependências

---

## 3️⃣ Executar a aplicação

Execute a classe principal do projeto:

```bash
ProjetoApplication.java
```

Ou utilize o Maven:

```bash
mvn spring-boot:run
```

---

# 🌐 Acessando a API

Após iniciar o projeto:

## Swagger / OpenAPI

```bash
http://localhost:8080/swagger-ui.html
```

ou

```bash
http://localhost:8080/swagger-ui/index.html
```

---

## Banco H2

```bash
http://localhost:8080/h2-console
```

### Configurações do H2

```properties
JDBC URL: jdbc:h2:mem:testdb
User Name: sa
Password:
```

---

# 📌 Funcionalidades

* CRUD de entidades
* API REST
* Documentação automática com Swagger
* Banco de dados em memória com H2
* Tratamento global de exceções
* Organização em camadas

---

# 🧠 Objetivo de Aprendizado

Este projeto foi criado para praticar conceitos fundamentais do ecossistema Spring Boot e melhorar habilidades em desenvolvimento backend.

Além disso, serviu como prática de:

* Estruturação de APIs
* Organização de código
* Integração com banco de dados
* Versionamento com GitHub
* Uso de dependências Maven

---

# 🛠️ Possíveis Melhorias Futuras

* Integração com banco MySQL ou PostgreSQL
* Deploy na nuvem
* Implementação de autenticação JWT
* Testes automatizados
* Dockerização do projeto

---

# 👨‍💻 Autor

Projeto desenvolvido por Francisco Braga como parte dos estudos em Java e Spring Boot.

---

# 📄 Licença

Este projeto é destinado para fins educacionais e de aprendizado.
