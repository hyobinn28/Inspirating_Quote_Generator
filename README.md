# Quote Generator (Spring Boot)

A simple yet elegant Spring Boot application that serves inspirational quotes through a REST API and a modern web interface.

## Features
- REST API endpoint `/quote` that returns a random inspirational quote in JSON format.
- Front-end web page (`index.html`) with a clean, responsive design.
- Button to load a new random quote without refreshing the page.
- Built with Spring Boot, Java 17, and Maven Daemon (`mvnd`).

---

## Requirements
- Java 17 installed and `JAVA_HOME` configured.
- Maven Daemon (`mvnd`) or Apache Maven installed.
- GitHub account for hosting the project.

---

## How to Run Locally

1. Clone this repository:
   ```bash
   git clone https://github.com/<your-username>/<your-repo-name>.git
   cd <your-repo-name>/Java-Project
2. Start the Spring Boot application:
   ```bash
   & "C:\path\to\maven-mvnd\bin\mvnd.cmd" spring-boot:run
   ```
3. Open your browser and visit:
   ```bash
   http://localhost:8080/
   ```
   Or access the raw API endpoint:
   ```bash
   http://localhost:8080/quote
   ```
   
## Future Improvements
- Add a database for dynamic quote storage.
- Allow user submissions of new quotes.
