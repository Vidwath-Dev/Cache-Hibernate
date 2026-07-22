# Hibernate Caching Demo

A Maven-based Java project demonstrating **First-Level** and **Second-Level Caching** in Hibernate using JPA and EhCache.

---

## 📌 Overview

This project explores how Hibernate handles caching to reduce redundant database hits and improve application performance.

- **First-Level Cache** – Session-scoped cache built into Hibernate (enabled by default).
- **Second-Level Cache** – `EntityManagerFactory`-scoped cache powered by **EhCache**, shared across multiple `EntityManager` instances.

---

## 🏗️ Project Structure

```
Cache/
├── src/
│   └── main/
│       ├── java/org/dcl/cache/
│       │   ├── User.java          # JPA Entity with @Cacheable
│       │   ├── SaveUser.java      # Persists a User to the database
│       │   └── TestCFG.java       # Demonstrates 1st & 2nd level caching
│       └── resources/META-INF/
│           └── persistence.xml    # JPA + Hibernate + EhCache configuration
└── pom.xml                        # Maven dependencies
```

---

## 🧩 Key Concepts Demonstrated

### First-Level Cache
Within the same `EntityManager` (session), repeated `find()` calls for the same entity ID hit the database **only once**. Subsequent calls are served from the first-level cache.

```java
man1.find(User.class, 1);  // Hits the database
man1.find(User.class, 1);  // Served from 1st-level cache (no DB hit)
```

### Second-Level Cache
With EhCache configured as the second-level cache provider, data cached by one `EntityManager` is available to **other `EntityManager` instances** within the same factory.

```java
man1.find(User.class, 1);  // Hits DB, stores in 2nd-level cache
man2.find(User.class, 1);  // Served from 2nd-level cache (no DB hit)
```

The `User` entity is annotated with `@Cacheable` to opt into second-level caching, and `persistence.xml` sets `<shared-cache-mode>ENABLE_SELECTIVE</shared-cache-mode>`.

---

## ⚙️ Technologies Used

| Technology             | Version         |
|------------------------|-----------------|
| Java                   | 8+              |
| Hibernate Core         | 5.6.15.Final    |
| Hibernate EhCache      | 5.6.15.Final    |
| MySQL Connector/J      | 8.0.28          |
| Maven                  | 3.x             |
| MySQL                  | 5.5+ / 8.x      |

---

## 🛠️ Setup & Configuration

### Prerequisites
- Java 8 or higher
- Maven 3.x
- MySQL Server running locally

### Database Configuration

The project connects to MySQL on `localhost:3306`. Update credentials in `persistence.xml` if needed:

```xml
<property name="javax.persistence.jdbc.url"
    value="jdbc:mysql://localhost:3306/cache_db?createDatabaseIfNotExist=true" />
<property name="javax.persistence.jdbc.user" value="root" />
<property name="javax.persistence.jdbc.password" value="tiger" />
```

> The database `cache_db` is created automatically if it doesn't exist.

### Build the Project

```bash
mvn clean install
```

---

## ▶️ Running the Project

### 1. Save a User

Run `SaveUser.java` to persist a `User` entity to the database:

```java
User u = new User();
u.setName("Vidwath");
u.setEmail("vidwathdevk23@gmail.com");
man.persist(u);
```

### 2. Test Caching Behavior

Run `TestCFG.java` to observe first-level and second-level cache behavior. Watch the console — Hibernate's `show_sql=true` setting will print SQL only when a real database query is made.

```
man1.find(User.class, 1);  // SELECT query printed
man1.find(User.class, 1);  // No query (1st-level cache)
man2.find(User.class, 1);  // No query (2nd-level cache via EhCache)
man2.find(User.class, 1);  // No query (2nd-level cache)
```

---

## 📦 Maven Dependencies

```xml
<!-- Hibernate Core -->
<dependency>
    <groupId>org.hibernate</groupId>
    <artifactId>hibernate-core</artifactId>
    <version>5.6.15.Final</version>
</dependency>

<!-- MySQL Connector -->
<dependency>
    <groupId>mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
    <version>8.0.28</version>
</dependency>

<!-- Hibernate EhCache (2nd Level Cache) -->
<dependency>
    <groupId>org.hibernate</groupId>
    <artifactId>hibernate-ehcache</artifactId>
    <version>5.6.15.Final</version>
</dependency>
```

---

## 📄 License

This project is created for educational purposes as part of a Hibernate learning series.
