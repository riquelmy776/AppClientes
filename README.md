# AppClientes — Persistência com SQLite e DAO
Aluno(a): Riquelmy Borges Galvão  
**Turma:** G11662  
**Disciplina:** Desenvolvimento Android (Aula 5 — SQLite e DAO)

---

## Objetivo
Substituir o repositório em memória da atividade anterior por um banco de dados local **SQLite** acessado por meio do padrão **DAO**, garantindo que os clientes cadastrados permaneçam salvos mesmo após girar a tela ou fechar completamente o aplicativo.

## Requisitos Implementados

### Banco de Dados (`DbHelper`)
- Classe estendendo `SQLiteOpenHelper` com nome do banco e versão definidos.
- Criação da tabela no método `onCreate` com chave primária `id INTEGER PRIMARY KEY AUTOINCREMENT` e colunas correspondentes aos atributos do modelo `Cliente` (`nome` e `telefone`)[cite: 10].
- Implementação do método `onUpgrade` para controle de versão do esquema[cite: 10].

### Camada de Acesso a Dados (`ClienteDao`)
- Métodos `adicionar` e `listar` mantendo as assinaturas originais do repositório[cite: 10].
- Inserção segura utilizando `ContentValues` e `insert`, sem concatenação de texto digitado pelo usuário em comandos SQL[cite: 10].
- Consulta utilizando `rawQuery` e `Cursor`, retornando uma `List<Cliente>` ordenada alfabeticamente e fechando o `Cursor` e o banco após o uso[cite: 10].

### Interface e Validação
- `MainActivity` integrada ao `ClienteDao` e exibindo os registros dinamicamente via `RecyclerView` e `ClienteAdapter`[cite: 10].
- Validação de entrada mantida com `ClienteValidador` e `DadosInvalidosException`[cite: 10].

---

## Capturas de Tela

### 1. Cadastro e Listagem de Clientes
![Tela de cadastro](link-ou-caminho-do-print-1.png)

### 2. Persistência após Girar a Tela
![Tela rotacionada](link-ou-caminho-do-print-2.png)

### 3. Persistência após Fechar e Reabrir o Aplicativo
![App reaberto](link-ou-caminho-do-print-3.png)

