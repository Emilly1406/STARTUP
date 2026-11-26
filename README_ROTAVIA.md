# RotaVia — versão Java

Aplicação desktop de planejamento de viagens desenvolvida em **Java 17**, Swing, Maven, JDBC e MySQL.

## Funcionalidades
- Cadastro e login de usuários (senha protegida com PBKDF2 + salt).
- Dashboard de navegação.
- Cadastro de roteiros com destino, dias, orçamento, estilo e observações.
- Consulta, edição e exclusão de roteiros do usuário logado.
- Histórico: a lista de roteiros mostra os registros salvos, do mais recente ao mais antigo.
- Consulta e edição do perfil.
- Tela demonstrativa de benefícios Premium.

> A sugestão de roteiro gerada nesta versão é uma organização textual genérica. Não representa integração com IA, mapas, previsão do tempo ou disponibilidade em tempo real.

## Requisitos
- JDK 17 ou superior
- Maven
- MySQL 8 ou XAMPP com MySQL ativo
- VS Code com Extension Pack for Java (ou outra IDE Java)

## 1. Preparar o banco
1. Abra o XAMPP e inicie o MySQL.
2. Acesse `http://localhost/phpmyadmin`.
3. Importe o arquivo `database/rotavia.sql`.
4. O script cria o banco `rotavia` e as tabelas `usuarios` e `roteiros`.

## 2. Configurar a conexão
Abra `src/main/java/br/com/rotavia/config/BancoDados.java` e confira:
- endereço/porta: `localhost:3306`
- usuário: `root`
- senha: vazia por padrão no XAMPP.

Se seu MySQL usa outra senha ou porta, altere os valores nessa classe.

## 3. Executar pelo terminal do VS Code
Abra a pasta do projeto e rode:

```bash
mvn clean compile
mvn exec:java
```

O Maven baixa automaticamente o driver JDBC na primeira execução.

## Organização
- `model`: entidades Usuario e Roteiro.
- `dao`: operações SQL (PreparedStatement).
- `config`: conexão JDBC.
- `util`: proteção e verificação de senha.
- `view`: telas Swing.
- `database`: script SQL.

## Observações
- Cada roteiro pertence ao usuário que o criou; a listagem, edição e exclusão são filtradas pelo ID do usuário.
- O banco armazena hash e salt da senha, nunca a senha digitada em texto puro.
- Este projeto é uma base acadêmica funcional, não uma plataforma de produção. Antes de publicar, implemente recuperação de senha, validação de e-mail, logs, testes automatizados e gestão segura de credenciais.
