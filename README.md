# Simulador de Concorrência e Transações em SGBD (2022)

Projeto desenvolvido em **2022** para a disciplina de **Sistemas Operacionais / Bancos de Dados** durante o curso de **Bacharelado em Ciência da Computação**.

A aplicação simula os mecanismos internos de um **Sistema Gerenciador de Banco de Dados (SGBD)** no tratamento de transações concorrentes sobre múltiplas tabelas, aplicando conceitos de *multithreading*, filas FIFO e controle de concorrência com bloqueios de leitura/escrita (*Read/Write Locks*).

---

## 🏛️ Conceitos e Arquitetura

- **Coordenador Central (SGBD)**: Thread dedicada que gerencia a fila global de requisições de chegada e as despacha para as tabelas de destino correspondentes.
- **Pool de Clientes Concorrentes (`Cliente`)**: Threads independentes que geram transações contínuas de leitura (`R`) e escrita (`W`) de forma assíncrona.
- **Workers por Tabela (`Executer`)**: Cada tabela possui seu próprio executor e fila de transações exclusiva.
- **Controle de Bloqueio (*Table Locking*)**: Garantia de exclusão mútua durante a execução de operações na tabela, simulando o custo de I/O (1s para leituras e 2s para escritas).
- **Métricas de Desempenho**: Cálculo de tempo de espera em fila (*wait time*), tempo de atendimento e tempo total de permanência no sistema.

---

## 📁 Estrutura do Projeto

```
simulador-sgbd-concorrencia-java/
├── src/
│   └── com/
│       └── sgbd/
│           └── concorrencia/
│               ├── model/
│               │   ├── Requisicao.java     # Representação da transação e timestamps
│               │   ├── Tabela.java         # Entidade de tabela, fila interna e trava
│               │   └── TipoOperacao.java   # Enum com operações (READ / WRITE) e tempos
│               ├── engine/
│               │   ├── SGBD.java           # Coordenador central e despacho de requisições
│               │   ├── Cliente.java        # Gerador de requisições concorrentes
│               │   └── Executer.java       # Processador das transações de cada tabela
│               └── view/
│                   ├── Main.java           # Ponto de entrada (Console e escolha de modo)
│                   └── Screen.java         # Interface gráfica em Java Swing
├── .gitignore
└── README.md
```

---

## 💻 Como Executar

### Pré-requisitos
- **Java JDK 8** ou superior instalado.

### Executando via Terminal (Modo Console)

1. Navegue até a pasta do projeto:
```bash
cd simulador-sgbd-concorrencia-java
```

2. Compile os arquivos Java:
```bash
javac -d bin src/com/sgbd/concorrencia/*/*.java
```

3. Execute a classe principal:
```bash
java -cp bin com.sgbd.concorrencia.view.Main
```

### Executando em IDE (Eclipse, VS Code ou IntelliJ)
- Abra o projeto na sua IDE.
- Execute a classe `Main.java` para escolher entre o modo Terminal ou a interface gráfica Swing.
