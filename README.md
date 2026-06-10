# Gestor de Tarefas

Aplicação de linha de comandos em Java para gestão de tarefas pessoais. Permite criar, consultar, atualizar e remover tarefas, com suporte a persistência em XML e geração de relatórios em HTML.

**Autora:** Beatriz Cansado  
**Versão:** 1.0

---

## Funcionalidades

- Adicionar tarefas com título, descrição e prioridade (Alta, Média ou Baixa)
- Listar todas as tarefas registadas
- Remover uma tarefa pelo título
- Alterar o estado de uma tarefa (Pendente, Em Progresso ou Concluída)
- Guardar todas as tarefas num ficheiro XML (`tarefas.xml`)
- Carregar tarefas a partir de um ficheiro XML existente
- Gerar um relatório HTML com as tarefas pendentes, ordenadas por prioridade

---

## Estrutura do Projeto

```
GestorDeTarefas/
├── src/
│   ├── Tarefa.java                       # Modelo de dados da tarefa (enums Prioridade e Estado)
│   ├── GestorDeTarefas.java              # Lógica de negócio (adicionar, remover, XML, HTML)
│   ├── TarefaNaoEncontradaException.java # Exceção personalizada
│   └── Main.java                         # Interface de linha de comandos
├── tarefas.dtd                           # DTD para validação do XML gerado
├── .gitignore
└── README.md
```

---

## Pré-requisitos

- Java 11 ou superior
- JDK instalado e configurado no PATH

---

## Compilação e Execução

**Compilar:**
```bash
javac src/*.java -d out/
```

**Executar:**
```bash
java -cp out Main
```

---

## Utilização

Ao iniciar, é apresentado o seguinte menu:

```
1. Adicionar tarefa
2. Listar tarefas
3. Remover tarefa por título
4. Alterar estado de tarefa
5. Salvar tarefas em XML
6. Carregar tarefas de XML
7. Gerar relatório de tarefas pendentes
8. Sair
```

### Adicionar uma tarefa
Introduz o título, a descrição e seleciona a prioridade (1 = Alta, 2 = Média, 3 = Baixa). Cada tarefa é criada com o estado inicial **Pendente** e a data de criação é registada automaticamente.

### Guardar em XML
As tarefas são guardadas no ficheiro `tarefas.xml` na diretoria de execução. O ficheiro inclui referência ao DTD `tarefas.dtd`.

### Carregar de XML
Indica o caminho completo do ficheiro XML. As tarefas são adicionadas à lista atual sem substituir as existentes.

### Relatório HTML
Indica o caminho do ficheiro de destino (ex: `relatorio.html`). O relatório lista apenas as tarefas com estado **Pendente**, ordenadas da prioridade mais alta para a mais baixa.

---

## Formato do XML

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE tarefas SYSTEM "tarefas.dtd">
<tarefas>
    <tarefa>
        <titulo>Exemplo</titulo>
        <descricao>Descrição da tarefa</descricao>
        <dataCriacao>2025-06-10</dataCriacao>
        <prioridade>ALTA</prioridade>
        <estado>PENDENTE</estado>
    </tarefa>
</tarefas>
```

---

## Tratamento de Erros

- `TarefaNaoEncontradaException` — lançada ao tentar remover ou alterar uma tarefa com título inexistente
- Entradas inválidas no menu são tratadas com `InputMismatchException`
- Erros de leitura/escrita em ficheiros XML e HTML são capturados e apresentados no console
