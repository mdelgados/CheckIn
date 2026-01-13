# CheckIn
Sistema de microsserviços com Angular e Spring Boot que realiza cadastro/login seguro (BCrypt) e auditoria assíncrona via RabbitMQ, tudo orquestrado em Docker.

# 🛡️Sistema de Autenticação e Auditoria Distribuída

**CheckIn** é uma solução robusta de login e monitoramento construída sob a arquitetura de microsserviços. O sistema integra segurança de dados, mensageria assíncrona e persistência isolada para garantir um fluxo de acesso rápido e auditável.

## 🚀 Tecnologias Utilizadas

* **Frontend:** Angular (TypeScript)
* **Backend:** Java Spring Boot
* **Segurança:** Spring Security & BCrypt (Criptografia de senhas)
* **Mensageria:** RabbitMQ (Comunicação assíncrona entre serviços)
* **Banco de Dados:** MariaDB
* **Infraestrutura:** Docker & Docker Compose (Containerização completa)



---

## 🛠️ O que o projeto faz?

### 1. Gestão de Usuários (Auth Service)
* **Cadastro:** Interface em Angular para coleta de dados (CPF, nome, sobrenome, sexo e senha).
* **Persistência Segura:** O backend recebe os dados via REST e utiliza **BCrypt** para transformar a senha em um *hash* seguro antes de salvar no MariaDB.
* **Validação:** Sistema de login que valida as credenciais criptografadas e redireciona o usuário após o sucesso.

### 2. Auditoria em Tempo Real (Log Service)
* **Evento de Login:** No instante em que um login é efetuado, o serviço de autenticação publica um evento no **RabbitMQ**.
* **Consumo Assíncrono:** Um segundo microsserviço (**LogService**) observa a fila, captura os dados e registra o histórico (data, hora, nome e CPF) no banco de dados sem impactar a performance do usuário.

---

## 📦 Como rodar o projeto

Certifique-se de ter o **Docker** instalado e execute o comando abaixo na raiz do projeto:

```bash
docker-compose up -d --build
