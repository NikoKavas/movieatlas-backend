# 🎬 MovieAtlas Backend

MovieAtlas is a Spring Boot application for managing movies.  
It provides endpoints to add, update, delete, and search movies stored in a PostgreSQL database.

---

## 🚀 Technologies
- **Java 21**
- **Spring Boot 3**
- **Spring Data JPA / Hibernate**
- **PostgreSQL**
- **Maven**

---

## ⚙️ Setup

Before running the application, create a PostgreSQL database:

```sql
CREATE DATABASE movie_atlas;
```

In `src/main/resources/application.properties` (ignored by Git) configure your database credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/movie_atlas
spring.datasource.username=postgres
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

👉 For GitHub, this file is **excluded** with `.gitignore`.  
Instead, you can create an `application-example.properties` file with placeholder values to share with other developers.

---

## ▶️ Run the Application

From the command line:

```bash
mvn spring-boot:run
```

The app will be available at:  
[http://localhost:8080](http://localhost:8080)

---

## 📌 API Endpoints

### 🎥 Movies
| Method | Path            | Description                   |
|--------|-----------------|-------------------------------|
| GET    | `api/movies`       | Fetch all movies              |
| GET    | `api/movies/title` | Fetch all movies by title     |
| GET    | `api/movies/genres`| Fetch a movie by genres       |
| GET    | `api/movies/keywords`| Fetch a movie by keywords   |
| POST   | `api/movies`       | Add a new movie               |
| PUT    | `api/movies/{id}`  | Update an existing movie      |
| DELETE | `api/movies/{id}`  | Delete a movie                |

---

## 🧩 Roadmap
- [ ] Recommendation Service (search movies by user *mood*, e.g., *happy*, *intense*, *with aliens*)  
- [ ] Keyword-based search  
- [ ] Optional AI/ML integration (e.g., scikit-learn or embeddings)

---

