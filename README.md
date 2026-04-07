# Sistema de Notificações - Factory Method (Aplicação 1)

Este projeto é a primeira parte de uma implementação em Java que demonstra o uso do padrão de projeto **Factory Method**. O objetivo principal é fornecer uma plataforma flexível para o envio de mensagens (notificações) por diferentes canais.

## 📋 Descrição do Projeto

Uma empresa de notificações precisa enviar mensagens para seus clientes pelos seguintes canais:

- **E-mail**
- **SMS**
- **Push Notification**

Foi utilizado o **Factory Method** para garantir que a criação dos objetos de notificação seja desacoplada e extensível, permitindo que novos canais sejam adicionados no futuro de forma muito mais fácil.

## 🏗️ Estrutura e UML

A estrutura do projeto possui:

- **Notificacao** (Interface base para todos os canais)
- **NotificacaoFactory** (Classe abstrata criadora)
- Classes concretas de notificação e suas respectivas fábricas (ex: `EmailNotificacao`, `EmailNotificacaoFactory`, etc.)

Você pode visualizar a modelagem do diagrama de classes no arquivo [`UML.md`](./UML.md) disponível neste repositório.

## 🚀 Como Executar

1. Certifique-se de ter o **Java (JDK)** instalado.
2. Clone este repositório.
3. Nava até a pasta do projeto (onde está o `src`).
4. Compile e execute a classe principal `App.java`.

```bash
javac -d bin src/App.java src/notification/*.java
java -cp bin App
```
