# 🚀 ZARA Interpreter (Java)

## 📌 Overview

ZARA (Zero-ceremony Arithmetic and Reasoning Assembler) is a custom mini programming language interpreter built in Java.
This project demonstrates how programming languages work internally by implementing a full interpreter pipeline.

The interpreter reads source code, converts it into tokens, parses it into instructions, and executes it.

---

## 🧠 How It Works

The interpreter follows 3 main steps:

1. **Tokenizer**

   * Converts raw source code into tokens

2. **Parser**

   * Converts tokens into instruction objects (AST)

3. **Interpreter / Executor**

   * Executes instructions using a variable environment

---

## ⚙️ Features

✔ Variable assignment
✔ Arithmetic operations (+, -, *, /)
✔ Comparison operators (>, <, ==, !=, >=, <=)
✔ Conditional statements (`when`)
✔ Loop execution (`loop`)
✔ String handling
✔ Output printing (`show`)

---

## 🧪 Sample Program

```zara
set x = 10
set y = 3
set z = x + y * 2
show z

when x > 5: show "big"

loop 3: show x
```

### ✅ Output

```
16.0
big
10.0
10.0
10.0
```

---

## 📂 Project Structure

```
ZARA/
│
├── Tokenizer.java        # Converts source code into tokens
├── Token.java            # Represents a token
├── TokenType.java        # Defines all token types
│
├── Parser.java           # Converts tokens into instructions
│
├── Expression.java       # Interface for expressions
├── NumberNode.java       # Numeric expressions
├── StringNode.java       # String expressions
├── VariableNode.java     # Variable access
├── BinaryOpNode.java     # Arithmetic & comparison logic
│
├── Instruction.java      # Instruction interface
├── AssignInstruction.java
├── PrintInstruction.java
├── IfInstruction.java
├── RepeatInstruction.java
│
├── Environment.java      # Stores variables
├── Interpreter.java      # Main execution engine
```

---

## ▶️ How to Run

### 1. Compile

```bash
javac ZARA/*.java
```

### 2. Run

```bash
java ZARA.Interpreter
```

---

## 🧠 Key Concepts

* **Evaluation Logic**: Implemented in `BinaryOpNode.java`
* **Execution Flow**: Managed by `Interpreter.java`
* **Variable Storage**: Handled using `Environment.java`
* **Parsing Logic**: Implemented in `Parser.java`

---

## ⚠️ Limitations

* Does not support indentation-based blocks
* Supports only single-line `when` and `loop` bodies

---

## 🚀 Future Improvements

* Indentation support (nested blocks)
* Else conditions
* Better error handling
* File input support

---

## 🎓 Learning Outcome

* Understanding of interpreters and compilers
* Object-Oriented Design (OOP)
* Abstract Syntax Trees (AST)
* Execution pipelines in programming languages

---

## 👨‍💻 Author

* Ritesh Jha

---

## ⭐ If you like this project

Give it a star ⭐ on GitHub!
