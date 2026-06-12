# Java RMI Calculator

Simple example demonstrating a Java RMI-based calculator service.

## Overview

This small project implements a remote calculator using Java RMI. It includes a server that exposes arithmetic operations and a client that connects to the server to perform calculations.

## Prerequisites

- Java JDK 8 or newer installed and `java`/`javac` on your PATH.
- If `rmiregistry` is not on your PATH, run it from `<java-home>/bin` or add Java's `bin` to PATH.

## Project files

- `Calculator.java` — RMI remote interface defining operations.
- `CalculatorImpl.java` — Server-side implementation of the `Calculator` interface.
- `CalculatorServer.java` — Starts the RMI server and registers the calculator.
- `CalculatorClient.java` — Example client that looks up the remote calculator and invokes methods.

## Build & Run

Open a terminal in the project directory and run the following commands.

On Windows (recommended to use separate command windows):

```
javac *.java
start rmiregistry
java CalculatorServer
java CalculatorClient
```

On macOS / Linux:

```
javac *.java
rmiregistry &
java CalculatorServer
java CalculatorClient
```

Notes:
- Run `rmiregistry` in a separate terminal before starting the server (or use `start rmiregistry` on Windows to open a new window).
- If you see security/permission errors, ensure the policy is permissive for local testing or run without a security manager.

## Usage

The client demonstrates basic operations (add, subtract, multiply, divide). Check console output of the client for results and server log messages.

## Troubleshooting

- "java.rmi.ConnectException": check that `rmiregistry` is running and the server has registered the service.
- "ClassNotFoundException" in the registry: ensure both client and server have access to the same classes (run from same directory or supply classpath).

## License

This example is provided as-is for educational purposes.
