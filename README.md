# MS-AV-03 - Microserviços + Kafka

Implementação da atividade **MS-AV-03-Microserviços-Kafka** seguindo o material do professor no repositório `esensato/ms-2026-02`.

## Arquitetura

- `config-server` — Spring Cloud Config Server — porta 8888
- `ticket-service` — abertura, triagem, consulta e histórico — porta 8080
- `technical-service` — consumidor de `chamado-tecnico` — porta 8081
- `financial-service` — consumidor de `chamado-financeiro` — porta 8082
- Kafka — porta 9092
- Cada microsserviço de negócio usa seu próprio banco H2.

## Fluxo

1. `POST /api/chamados` recebe o chamado no `ticket-service`.
2. O chamado é persistido no H2 do `ticket-service`.
3. É criada uma mensagem Kafka contendo somente:
   - `id`
   - `nomeCliente`
   - `descricao`
4. Categoria `TECNICO` publica em `chamado-tecnico`.
5. Categoria `FINANCEIRO` publica em `chamado-financeiro`.
6. `technical-service` e `financial-service` consomem suas filas e persistem os três campos recebidos em seus próprios bancos H2.
7. Os dados específicos de cada setor são preenchidos posteriormente pelos endpoints `PUT`.

## Versões adotadas

Conforme exemplos atuais do professor:

- Java 17
- Spring Boot 4.1.2
- Spring Cloud 2025.1.4
- Spring Cloud Config Server 5.0.3
- Apache Kafka 4.4.0 no `docker-compose.yml`

## Preparação do Config Repository

O Config Server aponta para um repositório Git local em:

`%USERPROFILE%\ms-av-03-config-repo`

Execute na raiz deste projeto:

```cmd
scripts\preparar-config-repo.cmd
```

O script copia os arquivos de `config-repo-template`, cria o repositório Git local e faz o commit inicial.

## Iniciando Kafka

Com Docker Desktop aberto:

```cmd
docker compose up -d
docker ps
```

O container esperado é `ms-av-03-kafka`.

## Ordem de inicialização

Abra um terminal para cada aplicação e execute nesta ordem:

1. `config-server`
2. Kafka
3. `ticket-service`
4. `technical-service`
5. `financial-service`

Em cada pasta Spring:

```cmd
mvn spring-boot:run
```

## Config Server

Após subir o `config-server`, confirme:

- `http://localhost:8888/ticket-service/default`
- `http://localhost:8888/technical-service/default`
- `http://localhost:8888/financial-service/default`

## H2

- Ticket: `jdbc:h2:mem:ticketdb`
- Técnico: `jdbc:h2:mem:technicaldb`
- Financeiro: `jdbc:h2:mem:financialdb`

Os consoles ficam em `/h2-console` nas portas de cada serviço.

## Testes

Consulte `TESTES.md`.
