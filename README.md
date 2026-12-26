# Dev Task Tracker

Um gerenciador de tarefas simples em linha de comando, criado como projeto de portfólio para praticar fundamentos de Java, organização em camadas e testes automatizados.

## Tecnologias

- Java 25 (LTS)
- Maven
- JUnit 5

## Funcionalidades

- Criar tarefas com título, descrição e prioridade (`LOW`, `MEDIUM` ou `HIGH`)
- Listar todas as tarefas
- Filtrar tarefas por status (`TODO`, `IN_PROGRESS` ou `DONE`)
- Marcar uma tarefa como concluída
- Remover tarefas
- Consultar uma tarefa pelo ID, com exceção específica quando ela não existe

## Como executar os testes

Na raiz do projeto, execute:

```bash
mvn test
```

## Como executar o projeto

Compile o projeto e execute o menu interativo:

```bash
mvn package
java -cp target/classes br.com.vegh.tracker.Main
```

O menu permite criar, listar, filtrar, concluir e remover tarefas. Os dados são mantidos em memória durante a execução e não são salvos após encerrar o programa.
