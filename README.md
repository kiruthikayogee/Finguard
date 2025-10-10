## FinGuard - Java Spring Boot + JDBC + Live Updates (SSE)

Run locally (Windows PowerShell):

```bash
mvn spring-boot:run
```

Open: `http://localhost:8080/` and try adding inputs. The table updates live via SSE.

### Switch database to MySQL

1) Add driver in `pom.xml` (uncomment mysql-connector-j)
2) Configure in `src/main/resources/application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/finguard?useSSL=false&allowPublicKeyRetrieval=true
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=your_user
spring.datasource.password=your_password
```

On first run, the app will automatically create the `inputs` table if it does not exist.

### Switch database to PostgreSQL

1) Add driver in `pom.xml` (uncomment postgresql)
2) Configure properties:

```
spring.datasource.url=jdbc:postgresql://localhost:5432/finguard
spring.datasource.driver-class-name=org.postgresql.Driver
spring.datasource.username=your_user
spring.datasource.password=your_password
```

### API

- GET `/api/inputs` → list rows
- POST `/api/inputs` with JSON `{ "name": "Alice", "amount": 123.45 }` → insert row
- GET `/api/inputs/stream` → SSE stream for live updates








