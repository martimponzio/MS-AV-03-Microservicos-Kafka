# Checklist - MS-AV-03

## MS 1 - ticket-service
- [x] POST /api/chamados
- [x] GET /api/chamados/{id}
- [x] GET /api/chamados
- [x] GET /api/chamados/{id}/historico
- [x] H2 próprio
- [x] Categoria TECNICO -> chamado-tecnico
- [x] Categoria FINANCEIRO -> chamado-financeiro
- [x] Kafka envia somente id, nomeCliente e descricao
- [x] Status inicial ABERTO
- [x] Data de abertura automática

## MS 2 - technical-service
- [x] Consome chamado-tecnico
- [x] Persiste id, nomeCliente e descricao ao consumir
- [x] PUT /api/chamados/tecnico/{id}
- [x] GET /api/chamados/tecnico/{id}
- [x] GET /api/chamados/tecnico
- [x] H2 próprio
- [x] tipoConexao: FIBRA, RADIO ou CABO

## MS 3 - financial-service
- [x] Consome chamado-financeiro
- [x] Persiste id, nomeCliente e descricao ao consumir
- [x] PUT /api/chamados/financeiro/{id}
- [x] GET /api/chamados/financeiro/{id}
- [x] GET /api/chamados/financeiro
- [x] H2 próprio
- [x] formaPagamento: PIX, BOLETO ou CARTAO

## MS 4 - config-server
- [x] Porta 8888
- [x] @EnableConfigServer
- [x] Configuração centralizada de server.port
- [x] Configuração centralizada de Kafka
- [x] Configuração centralizada dos H2
- [x] Repositório Git local

## Infraestrutura
- [x] docker-compose.yml para Kafka
- [x] Script Windows para preparar config-repo
- [x] README.md
- [x] TESTES.md
- [x] .gitignore ignorando target/
