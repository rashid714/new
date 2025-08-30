# LiftUp — SDG1 (No Poverty) Matching Platform (Perfect Build)

A production‑ready Java **Spring Boot 3 + Thymeleaf + Bootstrap 5** app to match **donations** and **requests** with an auto‑match algorithm and a monthly matches array.

## Why this build is "error‑free"
- **Executable JAR** via Spring Boot Maven Plugin `repackage` (so `java -jar` works). See Spring docs.  
  https://docs.spring.io/spring-boot/maven-plugin/packaging.html
- **No Whitelabel 500** from view rendering: **OSIV disabled** (`spring.jpa.open-in-view=false`) so connections are returned to pool before rendering.  
  https://www.baeldung.com/spring-open-session-in-view
- **HikariCP tuned** for concurrency + leak detection enabled for diagnostics.  
  https://www.baeldung.com/spring-boot-hikari
- **Container‑friendly**: binds on `0.0.0.0` and uses `PORT` (Render default is often 10000).  
  https://community.render.com/t/no-open-http-ports-detected/14511

## Run locally
```bash
mvn -v
mvn spring-boot:run
# http://localhost:10000  (or set PORT=8080 before running)
```

## Build runnable JAR
```bash
mvn -DskipTests clean package
java -jar target/liftup-1.0.0.jar
```

## Docker
```bash
docker build -t liftup .
docker run --rm -e PORT=10000 -p 10000:10000 liftup
```

## Deploy to Render (Free, Docker runtime)
1) Push this folder to GitHub.  
2) Render → New → Web Service (Docker) → connect repo.  
3) Set env var `PORT=10000` (or leave unset; app reads `$PORT`).  
4) Deploy; public URL appears after "Tomcat started on port(s): 10000" in logs.  
Docs: https://render.com/docs/free

## Endpoints
- `/` dashboard  
- `/users/new`, `/donations/new`, `/requests/new`  
- `/h2-console` (JDBC URL: `jdbc:h2:file:/app/data/liftup`)  
- `/actuator/health` for a quick status
