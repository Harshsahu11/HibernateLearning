# Hibernate Learning Project

A simple Java Hibernate project demonstrating how to perform database operations using Hibernate ORM with PostgreSQL.

---

# 📌 Technologies Used

* Java
* Hibernate ORM
* PostgreSQL
* Maven
* IntelliJ IDEA
* Jakarta Persistence API (JPA)

---

# 📂 Project Structure

```text
src
 └── main
      ├── java
      │    └── org.learning
      │          ├── Main.java
      │          └── Student.java
      │
      └── resources
           └── hibernate.cfg.xml
```

---

# 📖 About Project

This project demonstrates:

* Hibernate configuration setup
* Database connection using PostgreSQL
* Entity creation using JPA annotations
* Persisting objects into database
* Fetching records from database
* Transaction management in Hibernate

---

# ⚙️ Hibernate Configuration

File:

```text
src/main/resources/hibernate.cfg.xml
```

Configuration includes:

* PostgreSQL JDBC Driver
* Database URL
* Username & Password
* Hibernate Dialect
* Auto table update
* SQL query printing

Example:

```xml
<property name="hibernate.connection.driver_class">
    org.postgresql.Driver
</property>

<property name="hibernate.connection.url">
    jdbc:postgresql://localhost:5432/hiber
</property>

<property name="hibernate.connection.username">
    postgres
</property>

<property name="hibernate.connection.password">
    root
</property>

<property name="hibernate.hbm2ddl.auto">
    update
</property>
```

---

# 🧩 Entity Class

## Student.java

```java
@Entity
public class Student {

    @Id
    private int sId;

    private String sName;

    private String techStack;
}
```

### Annotations Used

| Annotation | Purpose                         |
| ---------- | ------------------------------- |
| `@Entity`  | Marks class as Hibernate Entity |
| `@Id`      | Marks primary key               |

---

# 🚀 How It Works

## Step 1: Create Student Object

```java
Student s1 = new Student();

s1.setsId(3);
s1.setsName("Aditya");
s1.setTechStack("LLM");
```

---

## Step 2: Configure Hibernate

```java
Configuration config = new Configuration();
config.addAnnotatedClass(Student.class);
config.configure();
```

---

## Step 3: Build SessionFactory

```java
SessionFactory factory = config.buildSessionFactory();
```

---

## Step 4: Open Session

```java
Session session = factory.openSession();
```

---

## Step 5: Begin Transaction

```java
Transaction transaction = session.beginTransaction();
```

---

## Step 6: Save Object

```java
session.persist(s1);
```

---

## Step 7: Commit Transaction

```java
transaction.commit();
```

---

# 📥 Fetching Data

```java
Student s = session.find(Student.class,1);

System.out.println(s);
```

---

# 🛠️ Maven Dependencies

Add these dependencies in `pom.xml`

```xml
<dependencies>

    <!-- Hibernate Core -->
    <dependency>
        <groupId>org.hibernate.orm</groupId>
        <artifactId>hibernate-core</artifactId>
        <version>6.4.4.Final</version>
    </dependency>

    <!-- PostgreSQL Driver -->
    <dependency>
        <groupId>org.postgresql</groupId>
        <artifactId>postgresql</artifactId>
        <version>42.7.3</version>
    </dependency>

</dependencies>
```

---

# ▶️ How to Run

## 1. Clone Repository

```bash
git clone <repository-url>
```

---

## 2. Open in IntelliJ IDEA

* Open project
* Wait for Maven dependencies to download

---

## 3. Create PostgreSQL Database

```sql
CREATE DATABASE hiber;
```

---

## 4. Update Database Credentials

Inside:

```text
hibernate.cfg.xml
```

Update:

```xml
username
password
```

according to your PostgreSQL setup.

---

## 5. Run Main.java

Hibernate will:

* Create table
* Insert data
* Print generated SQL queries

---

# 📸 Expected Output

```text
Hibernate:
    insert
    into
        Student
        (sName, techStack, sId)
    values
        (?, ?, ?)
```

---

# 📚 Concepts Learned

* ORM (Object Relational Mapping)
* Hibernate Architecture
* SessionFactory
* Session
* Transactions
* Entity Mapping
* Persisting Objects
* Fetching Records
* Maven Dependency Management

---

# ⚠️ Important Notes

## Avoid Duplicate Properties

You currently have:

```xml
<property name="hibernate.hbm2ddl.auto">create</property>
<property name="hibernate.hbm2ddl.auto">update</property>
```

Use only ONE:

### Recommended:

```xml
<property name="hibernate.hbm2ddl.auto">update</property>
```

### Difference

| Value    | Meaning                              |
| -------- | ------------------------------------ |
| `create` | Drops and recreates table every run  |
| `update` | Updates schema without deleting data |

---

# 📌 Future Improvements

* CRUD Operations
* One-to-One Mapping
* One-to-Many Mapping
* Many-to-Many Mapping
* HQL Queries
* Criteria API
* Hibernate Cache
* Spring Boot Integration

---

# 👨‍💻 Author

Harsh Sahu

Learning Hibernate ORM with Java & PostgreSQL 🚀
