A. Project Overview

Purpose of the API

This project is a Library Management System implemented using Java JDBC and PostgreSQL.
The purpose of this API is to manage books, authors, and categories with full CRUD operations, input validation, and proper object-oriented design.

The project demonstrates the use of:

Abstract base classes

Interfaces

Encapsulation and inheritance

Polymorphism

Layered architecture (Model → Repository → Service → Controller)

Project Structure

src/

 ├─ model/
 
 │   ├─ BaseEntity.java
 
 │   ├─ Author.java
 
 │   ├─ Category.java
 
 │   └─ Books.java
 
 │
 
 ├─ interfaces/
 
 │   ├─ Validatable.java
 
 │   └─ Printable.java
 
 │
 
 ├─ exception/
 
 │   ├─ InvalidInputException.java
 
 │   ├─ DuplicateResourceException.java
 
 │   ├─ ResourceNotFoundException.java
 
 │   └─ DatabaseOperationException.java
 
 │
 
 ├─ utils/
 
 │   └─ DatabaseConnection.java
 
 │
 
 ├─ repository/
 
 │   ├─ AuthorRepository.java
 
 │   ├─ CategoryRepository.java

 │   └─ BookRepository.java
 
 │
 
 ├─ service/
 
     ├─ CategoryService.java
     
     ├─ AuthorService.java
     
 │   └─ BookService.java
 
 │
 
 └─ Main.java


Entities:

Author — represents a book author

Category — represents a book category

Book — represents a library book

Relationships:

One Author → many Books

One Category → many Books

Each Book has one Author and one Category (composition)

B. OOP Design Documentation

Abstract Class and Subclasses

The abstract class BaseEntity contains:

Fields: id, name

Abstract methods: getInfo(), validate()

Concrete method: printInfo()

Subclasses:

Author extends BaseEntity

Category extends BaseEntity

Books extends BaseEntity

Each subclass overrides the abstract methods and adds its own specific logic.

Interfaces

Two interfaces are used in the project:

Validatable – defines the method validate()

Printable – defines the method printInfo()

These interfaces are implemented in:

Author

Category

Books

They ensure consistent validation and printing behavior.

Composition / Aggregation

The class Books contains:

Author author

Category category

This demonstrates composition, because a book cannot exist without an author or a category.

C. Database

Schema

The database consists of three tables: author, category, and books.
Each table has a primary key and necessary constraints.

CREATE TABLE author (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE category (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE books (
    id SERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    author_id INT REFERENCES author(id),
    category_id INT REFERENCES category(id),
    available BOOLEAN NOT NULL
);


Each table has a primary key

The books table has foreign keys to author and category

Author name and category name must be unique

Book name must not be empty

Example SQL Inserts
INSERT INTO author (name) VALUES
('Sh.Murtaza'),
('I.Yessenberlin');

INSERT INTO category (name) VALUES
('Novel'),
('Historical Trilogy');

INSERT INTO books (name, author_id, category_id, available) VALUES
('Ai men Aisha', 1, 1, true),
('Koshpendiler', 2, 2, true),
('Qyzyl Zhebe', 1, 2, true),
('Khan Kene', 2, 2, true);

D. Controller Layer

CRUD Summary

The controller layer is responsible for handling user commands and connecting the service layer with the user interface.

Supported operations:

Create (create()) – add a new record to the database

Read (getAll()) – get all records from the database

Read (getById()) – get one record by its id

Update (update()) – update an existing record

Delete (delete()) – remove a record from the database

Example Console Output

Created: Book{id=1, name='Ai men Aisha'}

ERROR: Duplicate book name

ERROR: Author not found

E. Compile and Run

Compile

To compile the project, use the following command:

javac -cp postgresql-42.2.28.jre7.jar src/**/*.java


This command compiles all Java files and includes the PostgreSQL JDBC driver.

Run

To run the project:

java -cp .;postgresql-42.2.28.jre7.jar Main


This command runs the Main class and starts the application.

F. Screenshots

DATA outputs

<img width="1096" height="590" alt="image" src="https://github.com/user-attachments/assets/67113022-b3d0-440f-9a78-5df76986726d" />


<img width="1042" height="755" alt="image" src="https://github.com/user-attachments/assets/b929ee08-8830-4522-9ff4-63bb03cff8c9" />

Successful JDBC connection message

<img width="468" height="203" alt="image" src="https://github.com/user-attachments/assets/f0cf4f83-0932-4f0e-b728-782a598d0e6e" />


UML class diagram

<img width="1045" height="664" alt="image" src="https://github.com/user-attachments/assets/e2946d0b-1f77-4a71-ba96-cb8e110671e2" />


G. Reflection

What I Learned

In this project, I learned how to connect Java with PostgreSQL using JDBC.
I learned how to build a multi-layer application using Controller, Service, and Repository layers.
I also learned how to correctly use abstract classes, interfaces, and polymorphism.

Challenges Faced

One challenge was handling duplicate primary key errors in the database.
Another challenge was working with generated IDs after insert operations.
I also had difficulties designing clean repository classes and fixing encapsulation mistakes.

Benefits of JDBC and Multi-layer Design

Multi-layer design provides a clear separation of responsibilities.
It makes the code easier to understand, debug, and maintain.
The application becomes reusable and scalable.

This project helped me better understand real-world backend development
