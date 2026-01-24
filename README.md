A. Project Overview
Purpose of API

This project is a Library Management System implemented using Java JDBC and PostgreSQL.
The purpose of the API is to manage books, authors, and categories with full CRUD operations, validation, and proper OOP design.


src/

 ├─ model/
 
 │   ├─ BaseEntity.java
 
 │   ├─ Author.java
 
 │   ├─ Category.java
 
 │   └─ Books.java
 
 ├─ interfaces/
 
 │   ├─ Validatable.java
 
 │   └─ Printable.java
 
 ├─ exception/
 
 │   ├─ InvalidInputException.java
 
 │   ├─ DuplicateResourceException.java
 
 │   ├─ ResourceNotFoundException.java
 
 │   └─ DatabaseOperationException.java
 
 ├─ utils/
 
 │   └─ DatabaseConnection.java
 
 ├─ repository/
 
 │   ├─ AuthorRepository.java
 
 │   ├─ CategoryRepository.java
 
 │   └─ BookRepository.java
 
 ├─ service/
 
 │   └─ BookService.java
 
 └─ Main.java


Entities and Relationships

Author — represents a book author

Category — represents a book category

Book — represents a library book

Relationships:

One Author → many Books

One Category → many Books

Book has an Author and a Category (composition)


The project follows:

Abstract base class

Interfaces

Encapsulation

Inheritance

Polymorphism

Layered architecture (Model → Repository → Service → Controller)

B. OOP Design Documentation
Abstract Class and Subclasses

BaseEntity (abstract)

Fields: id, name

Abstract methods: getInfo(), validate()

Concrete method: printInfo()

Subclasses:

Author extends BaseEntity

Category extends BaseEntity

Books extends BaseEntity

Interfaces

Validatable - method: validate()

Printable - method: printInfo()

Implemented in:

Author

Category

Book

Composition / Aggregation

Book contains:

Author author

Category category

This demonstrates composition, since a book cannot exist without an author or category.

C. Database
Schema

The database has three tables: author, category, and books.
Each table has a primary key and necessary constraints.

CREATE TABLE author (id SERIAL PRIMARY KEY,

    name VARCHAR(100) UNIQUE NOT NULL);

CREATE TABLE category (id SERIAL PRIMARY KEY,
    
    name VARCHAR(100) UNIQUE NOT NULL);

CREATE TABLE books (id SERIAL PRIMARY KEY,

                  name VARCHAR(150) NOT NULL,
                  
                  author_id INT REFERENCES author(id),
                  
                  category_id INT REFERENCES category(id),
                  
                 available BOOLEAN NOT NULL);
                 
Each table has a primary key.

The books table has foreign keys to author and category.

Author name and category name must be unique.

Book name must not be empty.


Example SQL inserts for testing:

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

The controller layer is responsible for working with user commands.
It connects the service layer with the user interface.

Operation	

Create(create() -	Add new record to the database

Read(getAll()) -	Get all records from the database

Read(getById()) -	Get one record by its id

Update(update()) -	Change existing record data

Delete(delete()) -	Remove a record from the database

Example console output:

Created: Book{id=1, name='Ai men Aisha'}
ERROR: Duplicate book name
ERROR: Author not found

E. Compile and Run
Compile

To compile the project, use the command:

javac -cp postgresql-42.2.28.jre7.jar src/**/*.java


This command compiles all Java files and includes the PostgreSQL driver.

Run

To run the project, use the command:

java -cp .;postgresql-42.2.28.jre7.jar Main


This command runs the main class and starts the program.

F. Screenshots

Reading all records from the database

<img width="1123" height="216" alt="image" src="https://github.com/user-attachments/assets/3153040c-0082-4946-8881-8fb499f384e1" />


Validation error messages

When I run the program again, I got an error:


<img width="1542" height="210" alt="image" src="https://github.com/user-attachments/assets/f42eb403-bf35-4d02-9bca-711864ea496c" />

Тo fix this error, I used:

<img width="739" height="549" alt="image" src="https://github.com/user-attachments/assets/0f198cb9-bbaf-43f1-aa55-d950c115ef78" />


JDBC connection success message


<img width="529" height="239" alt="image" src="https://github.com/user-attachments/assets/1a35f0b6-22d6-475e-a6be-b9ce8e26d1b7" />

UML diagram

<img width="1203" height="813" alt="image" src="https://github.com/user-attachments/assets/00059b1a-a29e-4328-9bbd-0f2ef4a496f2" />



G. Reflection

What I Learned

In this project, I learned how to use JDBC with PostgreSQL to connect Java with a database.
I learned how to build a multi-layer Java application using Controller, Service, and Repository layers.
I also learned how to use abstract classes and interfaces correctly.

Challenges Faced

One challenge was duplicate primary key errors in the database.
Another challenge was working with generated IDs.
I also had difficulties in designing clean repository classes.
Fixing encapsulation mistakes, such as wrong getId() methods

Benefits of JDBC and Multi-layer Design

Multi-layer design gives a clear separation of responsibilities.
It makes the code easier to understand and debug.
The code becomes reusable and scalable.
This project helped me understand real-world backend development better.
