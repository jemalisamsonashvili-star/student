# JPQL Aggregation Query Project

## Overview
This Spring Boot project demonstrates advanced JPQL queries with aggregation functions.

## Features
- JPQL query with GROUP BY and HAVING clauses
- Aggregation function: AVG()
- DTO projection for clean data transfer
- Filtering by average GPA > 3.0
- Sorting by average GPA descending

## Project Structure
```
src/main/java/com/example/
├── JpqlAggregationApplication.java
├── entity/
│   ├── Student.java
│   └── Department.java
├── dto/
│   └── DepartmentAverageDto.java
├── repository/
│   └── StudentRepository.java
├── service/
│   └── StudentService.java
└── controller/
    └── StudentController.java
```

## JPQL Query
```jpql
SELECT new com.example.dto.DepartmentAverageDto(d.name, AVG(s.gpa))
FROM Student s
JOIN s.department d
GROUP BY d.id, d.name
HAVING AVG(s.gpa) > 3.0
ORDER BY AVG(s.gpa) DESC
```

## Running the Application
```bash
mvn spring-boot:run
```

## API Endpoint
```
GET http://localhost:8080/api/students/department-average-gpa
```

## Sample Response
```json
[
  {
    "departmentName": "Computer Science",
    "averageGpa": 3.85
  },
  {
    "departmentName": "Mathematics",
    "averageGpa": 3.65
  },
  {
    "departmentName": "Chemistry",
    "averageGpa": 3.45
  }
]
```

## Database
- H2 in-memory database
- 4 departments with students
- Sample data loaded from data.sql
