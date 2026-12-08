# PolyglotMesh
### GraalVM Multi-Language Runtime Sandbox

PolyglotMesh is a multi-language code execution platform built using **Java, Spring Boot, and GraalVM Polyglot**. It allows users to write and execute code in multiple programming languages through a browser-based interface.

The application currently supports **JavaScript and Python**, with a React frontend featuring the Monaco code editor and a Spring Boot backend responsible for code execution.

## Features

- **Multi-language execution:** Execute JavaScript and Python code.
- **Monaco code editor:** Write and edit code in a browser-based editor.
- **REST API:** Communicate with the execution engine through Spring Boot.
- **Execution timeout:** Stop programs that run beyond the configured time limit.
- **Error handling:** Display syntax errors and execution failures.
- **Restricted execution contexts:** Apply GraalVM access restrictions to limit access to host resources.
- **Java–Python interoperability:** Demonstrate sharing and modifying Java objects from Python through GraalVM Polyglot bindings.
- **Execution results:** Display execution status, output, errors, and execution time.

## Technologies Used

| Component | Technology |
|---|---|
| Backend | Java, Spring Boot |
| Polyglot Runtime | GraalVM Polyglot |
| Supported Languages | JavaScript, Python |
| Frontend | React, JavaScript |
| Code Editor | Monaco Editor |
| Build Tool | Maven |
| Frontend Tooling | Node.js, npm, Vite |
| Testing | JUnit, Spring Boot Test |
| Version Control | Git, GitHub |

## System Architecture

```text
                User
                 |
                 v
       React Frontend (Vite)
                 |
                 v
          Monaco Editor
                 |
                 v
          REST API Request
                 |
                 v
       Spring Boot Controller
                 |
                 v
       Polyglot Execution Engine
                 |
          +------+------+
          |             |
          v             v
     JavaScript       Python
       Runtime        Runtime
          |             |
          +------+------+
                 |
                 v
       Execution Result
                 |
                 v
       React Output Panel
```

## Project Structure

```text
PolyglotMesh/
│
├── src/
│   ├── main/
│   │   └── java/com/project/polyglotmesh/
│   │       ├── controller/
│   │       └── engine/
│   │
│   └── test/
│       └── java/com/project/polyglotmesh/
│
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── assets/
│   │   ├── App.jsx
│   │   ├── App.css
│   │   └── index.css
│   ├── package.json
│   └── vite.config.js
│
├── pom.xml
└── README.md
```

## Prerequisites

Install the following before running the project:

- GraalVM JDK 25.0.4 or a compatible JDK.
- Maven.
- Node.js and npm.
- IntelliJ IDEA or another Java IDE.
- Git.

## Installation and Setup

### 1. Clone the repository

```bash
git clone https://github.com/manjarikv19-star/PolyglotMesh.git
cd PolyglotMesh
```

### 2. Start the backend

Open the project in IntelliJ IDEA and run the Spring Boot main application class.

Alternatively, execute:

```bash
mvn clean install
mvn spring-boot:run
```

The backend runs at:

`http://localhost:8080`

### 3. Start the frontend

Open a separate terminal:

```bash
cd frontend
npm install
npm run dev
```

Open the frontend in your browser:

`http://localhost:5173`

Keep both backend and frontend running while using the application.

## API Documentation

### Execute Code

**Endpoint:**

```http
POST http://localhost:8080/api/execute
```

**Content-Type:**

```http
application/json
```

**JavaScript request:**

```json
{
  "language": "js",
  "code": "console.log('Hello PolyglotMesh!');"
}
```

**Python request:**

```json
{
  "language": "python",
  "code": "print('Hello PolyglotMesh!')"
}
```

The API returns execution information, including:

- Language
- Execution status
- Program output
- Error details
- Execution time in milliseconds

## Execution Timeout

The current execution configuration uses the following timeout values:

| Language | Timeout |
|---|---:|
| JavaScript | 2 seconds |
| Python | 15 seconds |

Programs exceeding their configured execution time are reported with a `TIMEOUT` status.

## Testing and Validation

The project has been tested for:

- Successful JavaScript execution.
- Successful Python execution.
- Java–Python interoperability.
- JavaScript syntax error handling.
- JavaScript infinite-loop timeout.
- Python infinite-loop timeout.
- Successful execution after a timeout.

Run the backend test suite using:

```bash
mvn clean test
```

**Latest verified test result:**

```text
Tests run: 7
Failures: 0
Errors: 0
Skipped: 0
BUILD SUCCESS
```

## Current Implementation Status

| Feature | Status |
|---|---|
| Spring Boot REST API | Implemented |
| JavaScript execution | Implemented |
| Python execution | Implemented |
| React frontend | Implemented |
| Monaco code editor | Implemented |
| Execution timeout handling | Implemented |
| Error handling | Implemented |
| Java–Python interoperability | Implemented |
| Ruby execution | Planned |
| Database persistence | Planned |
| GraalVM Native Image | Planned |
| Performance benchmarking | Planned |

## Security Considerations

PolyglotMesh uses restricted GraalVM execution contexts to limit access to host classes, filesystem I/O, native access, process creation, and other host capabilities.

These restrictions are part of the execution design, but they do not constitute complete operating-system-level isolation. Additional resource limits and deployment-level security controls would be required before exposing the service to untrusted users in production.

## Future Enhancements

- Add support for additional programming languages, including Ruby.
- Introduce stronger execution isolation and resource controls.
- Add execution history and database persistence.
- Implement performance benchmarking.
- Explore GraalVM Native Image.
- Improve concurrency and scalability.

## Author

**PolyglotMesh Project**

GitHub: https://github.com/manjarikv19-star/PolyglotMesh

---

*PolyglotMesh – One platform, multiple programming languages.*