# Todo CRUD REST API (Spring Boot)

A beginner-friendly Spring Boot REST API implementing Create, Read, Update and Delete for Todo items using an in-memory `List<Todo>` (no database).

## Requirements
- Java 17+
- Maven 3.6+
- Postman or curl (optional, for testing)

## Run in VS Code
1. Extract the ZIP.
2. Open the `todo-crud-spring-boot` folder in VS Code.
3. Ensure Java 17 and Maven are installed.
4. In terminal, run: `mvn spring-boot:run`
5. API base URL: `http://localhost:8080/api/todos`

## Endpoints

| Method | URL | Description |
|---|---|---|
| GET | `/api/todos` | List all todos |
| GET | `/api/todos/{id}` | Fetch one todo |
| POST | `/api/todos` | Create todo |
| PUT | `/api/todos/{id}` | Update title/completed |
| DELETE | `/api/todos/{id}` | Delete todo |

### Example request (POST)
Header: `Content-Type: application/json`

```json
{
  "title": "Learn Spring Boot",
  "completed": false
}
```

### Example request (PUT)
```json
{
  "title": "Practice REST APIs",
  "completed": true
}
```

## curl quick tests
```bash
curl http://localhost:8080/api/todos
curl -X POST http://localhost:8080/api/todos -H "Content-Type: application/json" -d '{"title":"Learn Spring Boot","completed":false}'
curl -X PUT http://localhost:8080/api/todos/1 -H "Content-Type: application/json" -d '{"title":"Learn REST","completed":true}'
curl -i -X DELETE http://localhost:8080/api/todos/1
```

## Notes
- IDs are assigned manually with an `AtomicLong`.
- Data is stored in memory and is cleared when the application restarts.
- This is a learning project; it does not include persistence, authentication, or advanced validation.
