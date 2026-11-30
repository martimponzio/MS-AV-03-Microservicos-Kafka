# Roteiro de testes - MS-AV-03

## 1. Preparar Config Repository

Na raiz do projeto:

```cmd
scripts\preparar-config-repo.cmd
```

## 2. Subir Config Server

```cmd
cd config-server
mvn spring-boot:run
```

Teste:

```cmd
curl.exe http://localhost:8888/ticket-service/default
curl.exe http://localhost:8888/technical-service/default
curl.exe http://localhost:8888/financial-service/default
```

## 3. Subir Kafka

Em outro terminal, na raiz:

```cmd
docker compose up -d
docker ps
```

## 4. Subir ticket-service

```cmd
cd ticket-service
mvn spring-boot:run
```

## 5. Subir technical-service

```cmd
cd technical-service
mvn spring-boot:run
```

## 6. Subir financial-service

```cmd
cd financial-service
mvn spring-boot:run
```

## 7. Abrir chamado técnico

```cmd
curl.exe -i -X POST http://localhost:8080/api/chamados ^
  -H "Content-Type: application/json" ^
  -d "{\"nomeCliente\":\"Martim\",\"email\":\"martim@email.com\",\"telefone\":\"11999999999\",\"categoria\":\"TECNICO\",\"descricao\":\"Internet sem conexao\"}"
```

## 8. Consultar chamado no ticket-service

```cmd
curl.exe http://localhost:8080/api/chamados/1
curl.exe http://localhost:8080/api/chamados
curl.exe http://localhost:8080/api/chamados/1/historico
```

## 9. Confirmar consumo no technical-service

```cmd
curl.exe http://localhost:8081/api/chamados/tecnico/1
curl.exe http://localhost:8081/api/chamados/tecnico
```

## 10. Atualizar chamado técnico

```cmd
curl.exe -i -X PUT http://localhost:8081/api/chamados/tecnico/1 ^
  -H "Content-Type: application/json" ^
  -d "{\"tipoConexao\":\"FIBRA\",\"velocidadeContratada\":500,\"velocidadeInformada\":20,\"possuiSinal\":false,\"enderecoInstalacao\":\"Rua Teste, 100\",\"necessitaVisita\":true}"
```

## 11. Abrir chamado financeiro

```cmd
curl.exe -i -X POST http://localhost:8080/api/chamados ^
  -H "Content-Type: application/json" ^
  -d "{\"nomeCliente\":\"Cliente Financeiro\",\"email\":\"financeiro@email.com\",\"telefone\":\"11888888888\",\"categoria\":\"FINANCEIRO\",\"descricao\":\"Pagamento nao reconhecido\"}"
```

## 12. Confirmar consumo no financial-service

Se o chamado financeiro for o id 2:

```cmd
curl.exe http://localhost:8082/api/chamados/financeiro/2
curl.exe http://localhost:8082/api/chamados/financeiro
```

## 13. Atualizar chamado financeiro

```cmd
curl.exe -i -X PUT http://localhost:8082/api/chamados/financeiro/2 ^
  -H "Content-Type: application/json" ^
  -d "{\"numeroFatura\":\"FAT-2026-001\",\"valorFatura\":199.90,\"dataVencimento\":\"2026-11-20\",\"dataPagamento\":\"2026-11-19\",\"formaPagamento\":\"PIX\"}"
```
