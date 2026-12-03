# LeiloesTDSat - Sistema de Leilões

## Sobre o projeto

O **LeiloesTDSat** é um sistema desktop para uma casa de leilões organizar os produtos que coloca à venda. A implementação já foi iniciada e está em desenvolvimento.

O sistema tem duas telas:

- **Cadastro de produtos:** recebe o nome e o valor de um novo produto para o leilão.
- **Lista de produtos:** mostra os produtos cadastrados (ID, nome, valor e status), permite vender um produto pelo ID e consultar as vendas.

Cada produto tem um status: **A Venda** ou **Vendido**. Os dados ficam na tabela `produtos` do banco MySQL `uc11`.

## Tecnologias utilizadas

- **Java** com interface gráfica **Swing**
- **NetBeans** (projeto Ant)
- **MySQL** (banco `uc11`)
- **JDBC** (driver MySQL Connector/J, na pasta `lib`)
- **Git** e **GitHub** para o versionamento

## Como executar

1. No MySQL, crie o banco `uc11` e importe o script `banco/uc11.sql`.
2. Abra a pasta do projeto no NetBeans (File > Open Project).
3. Confira o usuário e a senha do MySQL em `src/conectaDAO.java` e execute o projeto.

## Desenvolvedora

Jhenifer Christ Souza
