# Fooster More Technical Assessment

A Spring Boot web application that displays Users and their Posts from
[JSONPlaceholder](https://jsonplaceholder.typicode.com), backed by a PostgreSQL database.

## How to run

The only prerequisite is [Docker](https://www.docker.com/)

```bash
docker compose up --build
```

Then open <http://localhost:8080>. It may take awhile to get the web server running.  

Note: Must have port 8080 and 5432 available.


To stop
```bash
docker compose down
```

### Running tests

Using maven

```bash
./mvnw test
```


## What it does

- **`/`** - server-side rendered page listing all users.
- Expanding a user loads that user's posts client-side via `fetch` (no page reload).
- Refresh data button re-syncs the database from the external API.
- API: `GET /api/users`, `GET /api/users/{id}/posts`, `POST /api/refresh`.

Styled via Bootstrap 5 