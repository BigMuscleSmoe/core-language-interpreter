# Core Language Interpreter

A complete interpreter for the **Core** programming language, written in Java. Core is a simple imperative language with integer variables, arithmetic, conditionals, and loops.

The interpreter runs four phases: **tokenization → parsing → pretty-printing → execution**.

## Quick Start

```bash
cd src
javac *.java
java Main ../tests/<programfile> ../tests/<datafile>
```

The first argument is a Core source file; the second provides integer inputs for `read` statements.

### Example

```bash
cd src
javac *.java
java Main ../tests/test1.txt ../tests/data1.txt
```

## The Core Language

```
program
  int X, Y;
begin
  read X;
  Y = X * 2 + 1;
  if (Y > 10) then
    write Y;
  end;
end
```

**Key rules:**
- Variables are **UPPERCASE** (`X`, `COUNT`, `Y1`)
- Reserved words are lowercase (`program`, `begin`, `end`, `if`, `while`, …)
- Only integer types — no floats, strings, or booleans
- Conditions use `!`, `&&`, `||` with bracket syntax: `[<cond> && <cond>]`

## Architecture

```
Source File ──► Tokenizer ──► Parser ──► AST ──► Pretty-Printer
                                          │
                                          ▼
                               Executor (+ data file)
```

Each grammar non-terminal maps to a Java class with three methods:
- `parse()` — recursive-descent parsing, builds the AST
- `print()` — reconstructs the program with clean indentation
- `exec()` — evaluates the program at runtime

### Key Classes

| File | Role |
|---|---|
| `Main.java` | Entry point — wires the full pipeline |
| `CoreTokenizer.java` | Tokenizer with `ScannerCore` inner class |
| `Parser.java` | Static recursive-descent parser driver |
| `Id.java` | Symbol table for variables (name, value, initialized flag) |
| `Prog.java` | AST root node |
| `Stmt.java` | Statement dispatcher → `Assign`, `If`, `Loop`, `In`, `Out` |
| `Exp.java` / `Fac.java` / `Op.java` | Expression tree |
| `Cond.java` / `Comp.java` | Conditional expressions |
| `DataReader.java` / `DataEnv.java` | Input data handling for `read` statements |

## Grammar (BNF)

```
<prog>     ::= program <decl-seq> begin <stmt-seq> end
<decl-seq> ::= <decl> | <decl> <decl-seq>
<decl>     ::= int <id-list>;
<id-list>  ::= <id> | <id>, <id-list>
<stmt-seq> ::= <stmt> | <stmt> <stmt-seq>
<stmt>     ::= <assign> | <if> | <loop> | <in> | <out>
<assign>   ::= <id> = <exp>;
<if>       ::= if <cond> then <stmt-seq> end;
             | if <cond> then <stmt-seq> else <stmt-seq> end;
<loop>     ::= while <cond> loop <stmt-seq> end;
<in>       ::= read <id-list>;
<out>      ::= write <id-list>;
<exp>      ::= <fac> | <fac> + <exp> | <fac> - <exp>
<fac>      ::= <op> | <op> * <fac>
<op>       ::= <int> | <id> | (<exp>)
<cond>     ::= <comp> | !<cond> | [<cond> && <cond>] | [<cond> || <cond>]
<comp>     ::= (<exp> <comp-op> <exp>)
<comp-op>  ::= != | == | < | > | <= | >=
```

## Test Suite

| Program | Data | Tests |
|---|---|---|
| `test1.txt` | `data1.txt` | Basic read/write/arithmetic |
| `testIf.txt` | `dataIf.txt` | If-then-else branching |
| `testWhile.txt` | `dataWhile.txt` | While loops |
| `testscan3.txt` | `datafib.txt` | Fibonacci sequence |
| `testError*.txt` | `dataError*.txt` | Various error cases |

Run any test:
```bash
cd src && javac *.java
java Main ../tests/testIf.txt ../tests/dataIf.txt
```

## Error Handling

- **Parse-time errors** (undeclared variable, duplicate declaration, syntax error) — halts immediately, no pretty-print or execution.
- **Runtime errors** (uninitialized variable, out of input data) — pretty-print runs first, then error during execution.

## Project Structure

```
├── src/          Java source files (23 classes)
├── tests/        Core programs (test*.txt) and input data (data*.txt)
├── docs/         Documentation (doc.txt, CLAUDE.md)
├── .gitignore
├── LICENSE
└── README.md
```

## Author

**Steven Zhang** — [GitHub](https://github.com/BigMuscleSmoe)

## License

MIT — see [LICENSE](LICENSE) for details.
