# LeiloesTDSat - Sistema de Leilões

## Sobre o projeto

O **LeiloesTDSat** é um sistema desktop para uma casa de leilões organizar os produtos que coloca à venda. O projeto está em desenvolvimento.

O sistema tem três telas:

- **Cadastro de produtos** (tela principal): recebe o nome e o valor de um novo produto para o leilão.
- **Lista de produtos:** mostra os produtos cadastrados (ID, nome, valor e status), permite vender um produto pelo ID e consultar as vendas.
- **Vendas:** mostra apenas os produtos vendidos.

Cada produto tem um status: **A Venda** ou **Vendido**. Os dados ficam na tabela `produtos` do banco MySQL `uc11`.

## Funcionalidades

| Funcionalidade | Situação |
|---|---|
| Tela de cadastro (`cadastroVIEW`) abre como tela principal | Pronta |
| Salvar: o botão Cadastrar grava o produto no banco, com status "A Venda" | Pronta |
| Mensagem informando se o cadastro foi realizado com sucesso ou não | Pronta |
| Validação do nome e do valor antes de salvar | Pronta |
| Listagem de todos os produtos cadastrados na tela de listagem | Pronta |
| Vender: o botão Vender da listagem muda o status do produto para "Vendido" | Pronta |
| Tela de Vendas (`vendasVIEW`), aberta pelo botão Consultar Vendas, com apenas os itens vendidos | Pronta |

## Tecnologias utilizadas

- **Java 17** com interface gráfica **Swing**
- **NetBeans** (projeto Ant)
- **MySQL 8** (banco `uc11`)
- **JDBC** (driver MySQL Connector/J 8.0.21, na pasta `lib`)
- **Git** e **GitHub** para o versionamento

## Como executar

1. No MySQL, conectado como root, execute os scripts da pasta `banco`:
   - `uc11_atualizado.sql`: cria o banco `uc11` e a tabela `produtos`, com os produtos já cadastrados (o script original da atividade é o `uc11.sql`);
   - `criar_usuario.sql`: cria o usuário `leiloes` (senha `leiloes123`), usado pelo sistema para acessar o banco.
2. Abra a pasta do projeto no NetBeans (File > Open Project) e execute (F6). A tela de cadastro abre primeiro.

A conexão fica em `src/conectaDAO.java` (MySQL em `localhost:3306`).

## Desenvolvedora

Jhenifer Christ Souza
