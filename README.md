# To-Do-List-Java
Minha primeira Lista de Tarefas em Java! Aplicação desktop desenvolvida com Swing como prática dos meus estudos em Análise e Desenvolvimento de Sistemas.

O intuito deste projeto foi criar uma lista de tarefas simples, organizada e funcional, enquanto eu praticava conceitos de interface gráfica, manipulação de eventos e salvamento de dados em arquivos locais.

---

Durante o desenvolvimento, aproveitei para praticar:

- Criação de interfaces gráficas com Swing
- Manipulação de eventos com `ActionListener`
- Uso de listas dinâmicas com `JList`
- Salvamento e leitura de arquivos `.txt`
- Organização do código em múltiplas classes
- Atualização da interface em tempo real

---

# Funcionalidades

- Adicionar tarefas
- Marcar tarefas como concluídas
- Remover tarefas
- Filtrar tarefas
- Contador de tarefas
- Salvamento automático local

---

# Tecnologias utilizadas

- Java
- Swing

Não foi utilizada nenhuma biblioteca externa além do próprio Java.

---

# Estrutura do projeto

```
lista-tarefas-visual/
├── src/
│   ├── Main.java
│   ├── TelaPrincipal.java
│   ├── Tarefa.java
│   ├── ArquivoTarefas.java
│   └── RendererTarefa.java
├── .gitignore
└── README.md
```

### Organização dos arquivos

| Arquivo | Responsabilidade |
| --- | --- |
| `Main.java` | Inicializa a aplicação |
| `TelaPrincipal.java` | Interface gráfica e eventos |
| `Tarefa.java` | Representa cada tarefa |
| `ArquivoTarefas.java` | Salvamento e leitura do arquivo |
| `RendererTarefa.java` | Personalização visual da lista |

---

# Como o código foi organizado

Tentei separar cada parte do projeto em arquivos diferentes para deixar tudo mais organizado e fácil de entender.

## Tarefa.java

Representa uma tarefa individual, contendo a descrição e o status de concluída.

## ArquivoTarefas.java

Responsável por salvar e carregar as tarefas do arquivo `.txt`.

## TelaPrincipal.java

Cuida da interface gráfica, dos botões, eventos e atualização da lista na tela.

## RendererTarefa.java

Personaliza a aparência das tarefas concluídas dentro da `JList`.

---

# Como funciona o salvamento

As tarefas são salvas automaticamente em um arquivo `tarefas.txt` criado na pasta do projeto.

Cada linha guarda:

- status da tarefa
- descrição

Exemplo:

```
0|estudar Java
1|fazer atividade
0|organizar código
```

---

# O que aprendi com esse projeto

- Uso de `JList` e `DefaultListModel`
- Manipulação de eventos no Swing
- Leitura e escrita de arquivos
- Organização de projetos Java
- Separação entre lógica e interface gráfica
- Customização visual de componentes

Também aproveitei para praticar uma estrutura mais organizada para projetos no GitHub.

---

# Melhorias futuras

- Editar tarefas
- Adicionar prioridades
- Tema escuro
- Categorias
- Melhorias visuais
- Salvar em JSON
