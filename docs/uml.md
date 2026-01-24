```plantuml
@startuml

package model {
    class BaseEntity {
        - id: int
        + BaseEntity()
        + BaseEntity(id: int)
        + getId(): int
        + setId(id: int): void
    }

    class Author {
        - id: int
        - name: String
        + Author(id: int, name: String)
        + getId(): int
        + setId(id: int): void
        + getName(): String
        + setName(name: String): void
        + getInfo(): String
    }

    class Category {
        - id: int
        - name: String
        + Category(id: int, name: String)
        + getId(): int
        + setId(id: int): void
        + getName(): String
        + setName(name: String): void
        + getInfo(): String
    }

    class Books {
        - id: int
        - name: String
        - author: Author
        - category: Category
        - available: boolean
        + Books(id: int, name: String, author: Author, category: Category, available: boolean)
        + getId(): int
        + setId(id: int): void
        + getName(): String
        + setName(name: String): void
        + getAuthor(): Author
        + setAuthor(author: Author): void
        + getCategory(): Category
        + setCategory(category: Category): void
        + isAvailable(): boolean
        + setAvailable(available: boolean): void
        + getInfo(): String
    }

    BaseEntity <|-- Author
    BaseEntity <|-- Category
    BaseEntity <|-- Books
}

package interfaces {
    interface Validatable {
        + validate(): boolean
    }

    interface Printable {
        + getInfo(): String
    }
}

package exception {
    class InvalidInputException
    class DuplicateResourceException
    class ResourceNotFoundException
    class DatabaseOperationException
}

package utils {
    class DatabaseConnection {
        + getConnection(): Connection
    }
}

package repository {
    class AuthorRepository {
        + create(author: Author): void
        + getById(id: int): Author
        + getAll(): List<Author>
    }

    class CategoryRepository {
        + create(category: Category): void
        + getById(id: int): Category
        + getAll(): List<Category>
    }

    class BookRepository {
        + create(book: Books): void
        + getAll(): List<Books>
    }
}

package service {
    class BookService {
        - repo: BookRepository
        + add(book: Books): void
        + getAllBooks(): List<Books>
    }
}

package controller {
    class BookController {
        - service: BookService
        + create(book: Books): void
        + getAll(): void
    }
}

Author "1" -- "0..*" Books : writes
Category "1" -- "0..*" Books : contains

AuthorRepository ..> Author
CategoryRepository ..> Category
BookRepository ..> Books

BookService ..> BookRepository
BookController ..> BookService

Author ..|> Printable
Category ..|> Printable
Books ..|> Printable

Author ..|> Validatable
Category ..|> Validatable
Books ..|> Validatable

@enduml
