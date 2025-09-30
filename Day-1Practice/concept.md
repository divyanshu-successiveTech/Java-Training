# Java Basics: JVM, JRE, JDK and Scanner Functions

---

## JVM (Java Virtual Machine)

- JVM is a **virtual machine** that runs Java bytecode.
- It provides a **platform-independent execution environment**.
- When Java code is run, it is first compiled into **bytecode** (`.class` file).
- This bytecode is sent to the JVM, which then compiles or interprets it into **machine-specific instructions** to execute on your hardware.

---

## JRE (Java Runtime Environment)

- JRE is a **package** that provides:
  - The **JVM**
  - Core **libraries**
  - Other components needed to **run Java programs**
- If you want to **run** Java programs but not develop them, you install JRE.

---

## JDK (Java Development Kit)

- JDK is the **complete package** required to **develop and run** Java applications.
- It contains:
  - **JRE** (JVM + libraries)
  - Development tools like the **Java compiler (`javac`)**
- The compiler converts `.java` source files into `.class` bytecode files.

---

## Scanner Functions for Input/Output Operations

The `Scanner` class in Java is used for **reading user input**. It provides multiple methods to read different types of data:

| Method           | Purpose                                      |
|------------------|----------------------------------------------|
| `nextInt()`      | Reads an integer input                        |
| `nextDouble()`   | Reads a double (decimal number) input        |
| `next()`         | Reads the next word (up to whitespace)       |
| `nextLine()`     | Reads the entire line (until the Enter key)  |
| `nextBoolean()`  | Reads a boolean (`true` or `false`) input    |

---