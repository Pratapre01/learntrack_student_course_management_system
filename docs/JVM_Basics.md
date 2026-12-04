# JVM Basics

## JDK, JRE and JVM

The JVM (Java Virtual Machine) is the thing that actually runs a Java program. It takes the compiled code and executes it on whatever machine you are using.

The JRE (Java Runtime Environment) is the JVM plus the standard library classes (like `String` and `ArrayList`). If you only want to run a Java program, the JRE is enough.

The JDK (Java Development Kit) is the JRE plus the tools for developers, mainly `javac`, the compiler. This is what I installed, because I need to compile my own code.

So roughly: JDK contains JRE, and JRE contains JVM.

## Bytecode

`javac` does not turn my `.java` file into machine code. It produces a `.class` file full of bytecode, which is a lower level format that is the same on every operating system. The JVM reads this bytecode and runs it. You can see this in the project: after compiling, the `out` folder has one `.class` file per class.

## Write once, run anywhere

I compile the code one time and get the same `.class` files. Those files can run on Windows, Linux or Mac as long as a JVM is installed there. Each platform has its own JVM that knows how to run the bytecode on that system, so I don't need to rewrite or recompile the program for each OS.
