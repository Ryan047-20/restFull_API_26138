Yes 👍 I will now give you the **FULL README.md file properly formatted in Markdown**.

You can copy everything below and paste it directly into your `README.md`.

---

```markdown
# Spring Boot RESTful API Assignment

## Student ID: 26138  
## Branch: restFull_api_26138

This repository contains 6 separate Spring Boot REST API projects:

1. Library Book API
2. Student Registration API
3. Restaurant Menu API
4. E-Commerce Product API
5. Task Management API
6. Bonus: User Profile API

Each project:
- Uses Spring Boot
- Uses Spring Web dependency
- Implements REST Controllers only
- Uses correct HTTP methods
- Returns appropriate HTTP status codes

---

# How To Run The Applications

For EACH project:

1. Open the project in IntelliJ or VS Code
2. Make sure JDK 17 is installed
3. Open `application.properties`
4. Set the correct server port
5. Run the main Spring Boot class
6. Use Postman to test the APIs

Base URL format:
```

[http://localhost:PORT_NUMBER](http://localhost:PORT_NUMBER)

```

---

# Question 1 – Library Book API
**Port: 8081**

Base URL:
```

[http://localhost:8081/api/books](http://localhost:8081/api/books)

````

## Endpoints

| Method | Endpoint | Description |
|--------|----------|------------|
| GET | /api/books | Get all books |
| GET | /api/books/{id} | Get book by ID |
| GET | /api/books/search?title={title} | Search book by title |
| POST | /api/books | Add new book |
| DELETE | /api/books/{id} | Delete book |

### Sample POST Request
```json
{
  "id": 4,
  "title": "Java Basics",
  "author": "John Doe",
  "isbn": "123456",
  "publicationYear": 2022
}
````

---

# Question 2 – Student Registration API

**Port: 8082**

Base URL:

```
http://localhost:8082/api/students
```

## Endpoints

| Method | Endpoint                          | Description           |
| ------ | --------------------------------- | --------------------- |
| GET    | /api/students                     | Get all students      |
| GET    | /api/students/{studentId}         | Get student by ID     |
| GET    | /api/students/major/{major}       | Get students by major |
| GET    | /api/students/filter?gpa={minGpa} | Filter by GPA         |
| POST   | /api/students                     | Register student      |
| PUT    | /api/students/{studentId}         | Update student        |

---

# Question 3 – Restaurant Menu API

**Port: 8083**

Base URL:

```
http://localhost:8083/api/menu
```

## Endpoints

| Method | Endpoint                           |
| ------ | ---------------------------------- |
| GET    | /api/menu                          |
| GET    | /api/menu/{id}                     |
| GET    | /api/menu/category/{category}      |
| GET    | /api/menu/available?available=true |
| GET    | /api/menu/search?name={name}       |
| POST   | /api/menu                          |
| PUT    | /api/menu/{id}/availability        |
| DELETE | /api/menu/{id}                     |

---

# Question 4 – E-Commerce Product API

**Port: 8084**

Base URL:

```
http://localhost:8084/api/products
```

## Endpoints

| Method | Endpoint                                            |
| ------ | --------------------------------------------------- |
| GET    | /api/products                                       |
| GET    | /api/products/{productId}                           |
| GET    | /api/products/category/{category}                   |
| GET    | /api/products/brand/{brand}                         |
| GET    | /api/products/search?keyword={keyword}              |
| GET    | /api/products/price-range?min={min}&max={max}       |
| GET    | /api/products/in-stock                              |
| POST   | /api/products                                       |
| PUT    | /api/products/{productId}                           |
| PATCH  | /api/products/{productId}/stock?quantity={quantity} |
| DELETE | /api/products/{productId}                           |

---

# Question 5 – Task Management API

**Port: 8085**

Base URL:

```
http://localhost:8085/api/tasks
```

## Endpoints

| Method | Endpoint                                 |
| ------ | ---------------------------------------- |
| GET    | /api/tasks                               |
| GET    | /api/tasks/{taskId}                      |
| GET    | /api/tasks/status?completed={true/false} |
| GET    | /api/tasks/priority/{priority}           |
| POST   | /api/tasks                               |
| PUT    | /api/tasks/{taskId}                      |
| PATCH  | /api/tasks/{taskId}/complete             |
| DELETE | /api/tasks/{taskId}                      |

---

# Bonus – User Profile API

**Port: 8086**

Base URL:

```
http://localhost:8086/api/users
```

This API uses a response wrapper: `ApiResponse<T>`

## Endpoints

| Method | Endpoint                                 |
| ------ | ---------------------------------------- |
| GET    | /api/users                               |
| GET    | /api/users/{userId}                      |
| POST   | /api/users                               |
| PUT    | /api/users/{userId}                      |
| DELETE | /api/users/{userId}                      |
| GET    | /api/users/search?username={username}    |
| GET    | /api/users/country/{country}             |
| GET    | /api/users/age-range?min={min}&max={max} |
| PATCH  | /api/users/{userId}/activate             |
| PATCH  | /api/users/{userId}/deactivate           |

### Sample Response Format

```json
{
  "success": true,
  "message": "User profile created successfully",
  "data": {
    "userId": 1,
    "username": "john_doe",
    "email": "john@example.com"
  }
}
```

---

# HTTP Status Codes Used

* 200 OK
* 201 Created
* 204 No Content
* 404 Not Found

---

# Testing

All endpoints were tested using Postman.

Screenshots are included in the `/screenshots` folder showing:

* GET requests
* POST requests
* PUT requests
* PATCH requests
* DELETE requests
* Search and filter operations

---

# Code Quality

* Proper REST annotations used
* Clean and readable code
* Organized into controller and model packages
* Meaningful variable names
* Proper indentation

```

---

You can paste this directly into `README.md`.

If you want, I can now give you:
- The perfect final commit message
- The exact git commands to push the final version
- Or help you structure the screenshots folder professionally 🚀
```
