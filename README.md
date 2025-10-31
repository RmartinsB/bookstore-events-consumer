# 📚 Kafka BookStore Consumer

![Java](https://img.shields.io/badge/Java-17-007396?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-6DB33F?style=flat-square&logo=spring)
![Spring Kafka](https://img.shields.io/badge/Spring%20Kafka-3.6+-6DB33F?style=flat-square&logo=apachekafka)
![Spring Data JPA](https://img.shields.io/badge/Spring%20Data%20JPA-3.5.7-6DB33F?style=flat-square&logo=spring)
![H2 Database](https://img.shields.io/badge/H2-Database-17A2B8?style=flat-square&logo=h2database)
![Lombok](https://img.shields.io/badge/Lombok-1.18.26-FC2F2F?style=flat-square&logo=lombok)

Projeto em **Java Spring Boot** com foco em **Kafka Consumer** e **persistência de eventos** no banco **H2**.  
Este serviço complementa o [Kafka BookStore Producer](https://github.com/raimundofullstack/bookstore-events-producer), consumindo os eventos de livros e armazenando-os via **Spring Data JPA**.

---

## 🧩 Descrição

Este projeto atua como **consumidor** de eventos Kafka, recebendo os dados enviados pelo Producer e gravando-os em um banco **H2 em memória**.  
Ele demonstra um fluxo simples, mas completo, de mensageria assíncrona em microsserviços com **Spring Boot + Kafka**.

**Fluxo:**
1. O Producer publica um evento de livro no tópico Kafka.  
2. O Consumer recebe esse evento automaticamente.  
3. Os dados são convertidos em entidades Java e salvos no banco H2.

---

## 🧭 Fluxo do Sistema

```text
+-------------+        +--------------------+        +---------------------+        +-------------------+
|   PRODUCER  | -----> |   KAFKA BROKER     | -----> |      CONSUMER       | -----> |     DATABASE H2    |
| (Spring App)|         | (Localhost:9092)  |         | (Spring Boot App)   |         | (Persistência via JPA)|
+-------------+        +--------------------+        +---------------------+        +-------------------+
```
## 🚀 Tecnologias e Dependências

- ☕ Java 17
- 🌱 Spring Boot 3.5.7
- 🔄 Spring Kafka 3.6+
- 🗄️ Spring Data JPA
- 💾 H2 Database
- 🧰 Lombok

> Este projeto não possui endpoints REST nem testes, pois o foco é o consumo e a persistência dos eventos.


Este projeto não possui endpoints REST nem testes, pois o foco é o consumo e a persistência dos eventos.

## 🧱 Estrutura do Projeto
```text
src/main/java/com/martins
├── config/ # Configuração do Kafka Consumer e tópicos
├── consumer/ # Listener Kafka para consumo dos eventos
├── entity/ # Entidades persistidas no banco H2
├── repository/ # Interfaces JPA Repository
└── service/ # Regras de negócio e integração com o repositório
```

## 💡 Melhorias Futuras

- ✅ Adicionar testes unitários e integrados.
- ✅ Expor API REST para consultar livros persistidos.
- ✅ Implementar métricas e monitoramento com Spring Actuator.
- ✅ Dockerizar aplicação e integrar com Kafka via docker-compose.

## 👨‍💻 Autor
Raimundo Martins | Desenvolvedor Full Stack
