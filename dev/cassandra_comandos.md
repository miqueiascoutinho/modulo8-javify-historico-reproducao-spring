# Comandos Cassandra

## Conexão no container docker
```shell
docker exec -it javify-cassandra cqlsh
```
---
## KEYSPACE
Criação de Keyspace
```shell
CREATE KEYSPACE javify_analytics
WITH replication = {'class': 'SimpleStrategy', 'replication_factor': 1};
```

Exibir os Keyspaces existentes
```shell
DESCRIBE KEYSPACES
```

Detalhe do Keyspace
```shell
DESCRIBE KEYSPACE javify_analytics
```

Conexão no KEYSPACE
```shell
use javify_analytics
```
---
## Tabelas
Criação de uma tabela
```shell
CREATE TABLE historico_reproducao(
  usuario_id BIGINT,
  data_reproducao TIMESTAMP,
  faixa_id TEXT,
  nome_faixa TEXT,
  PRIMARY KEY ((usuario_id), data_reproducao)
  WITH CLUSTERING ORDER BY (data_reproducao DESC)
);
```

Visualizar as tabelas existentes
```shell
DESCRIBE TABLES
```

Visualizar detalhe da tabela
```shell
DESCRIBE TABLE historico_reproducao
```
---

## Manipulação
Insert 
```shell
INSERT INTO historico_reproducao (usuario_id, data_reproducao, faixa_id, nome_faixa) 
VALUES (1, toTimestamp(now()), '55e21d2d54a42aab', 'Speak to me');
```

Consulta
```shell
SELECT * FROM historico_reproducao 
```

Deleção
```shell
DELETE FROM historico_reproducao WHERE usuario_id = 1 ;
```
>No cassandra não permitie realizar o Delete sem o WHERE 