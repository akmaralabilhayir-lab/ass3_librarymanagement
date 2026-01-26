```plantuml
@startuml

skinparam classAttributeIconSize 0

' =========================
' Interfaces
' =========================
interface Printable {
  +printInfo(): void
}

interface Validatable {
  +validate(): void
}

' =========================
' Abstract Base Class
' =========================
abstract class BaseEntity {
  -id: int
  -name: String
  +BaseEntity(id: int, name: String)
  +getId(): int
  +getName(): String
  +setId(id: int): void
  +setName(name: String): void
  +printInfo(): void
  {abstract} +getInfo(): String
  {abstract} +validate(): void
}

BaseEntity ..|> Printable

' =========================
' Models (Entities)
' =========================
class Author {
  +Author(id: int, name: String)
  +getInfo(): String
  +validate(): void
}

class Category {
  +Category(id: int, name: String)
  +getInfo(): String
  +validate(): void
}

class Books {
  -author: Author
  -category: Category
  -available: boolean
  +Books(id: int, name: String, author: Author, category: Category, available: boolean)
  +getAuthor(): Author
  +getCategory(): Category
  +isAvailable(): boolean
  +getInfo(): String
  +validate(): void
}

Author --|> BaseEntity
Category --|> BaseEntity
Books --|> BaseEntity

Author ..|> Validatable
Books  ..|> Validatable

' =========================
' Composition / Aggregation
' =========================
Books *-- Author : has
Books *-- Category : has

' =========================
' Repositories
' =========================
class AuthorRepository {
  +create(author: Author): void
  +getAll(): List<Author>
  +getById(id: int): Author
  +update(id: int, author: Author): void
  +delete(id: int): void
  +existsByName(name: String): boolean
}

class CategoryRepository {
  +create(category: Category): void
  +getAll(): List<Category>
  +getById(id: int): Category
  +update(id: int, category: Category): void
  +delete(id: int): void
  +existsByName(name: String): boolean
}

class BookRepository {
  +create(book: Books): void
  +getAll(): List<Books>
  +getById(id: int): Books
  +delete(id: int): void
}

' =========================
' Services
' =========================
class AuthorService {
  -repo: AuthorRepository
  +add(author: Author): void
  +getAll(): List<Author>
  +getById(id: int): Author
  +update(id: int, author: Author): void
  +delete(id: int): void
}

class CategoryService {
  -repo: CategoryRepository
  +add(category: Category): void
  +getAll(): List<Category>
  +getById(id: int): Category
  +update(id: int, category: Category): void
  +delete(id: int): void
}

class BookService {
  -repo: BookRepository
  +add(book: Books): void
  +getAll(): List<Books>
  +getById(id: int): Books
  +delete(id: int): void
}

AuthorService --> AuthorRepository
CategoryService --> CategoryRepository
BookService --> BookRepository

' =========================
' Controllers
' =========================
class AuthorController {
  -service: AuthorService
  +create(author: Author): void
  +getAll(): void
  +getById(id: int): void
  +update(id: int, author: Author): void
  +delete(id: int): void
}

class CategoryController {
  -service: CategoryService
  +create(category: Category): void
  +getAll(): void
  +getById(id: int): void
  +update(id: int, category: Category): void
  +delete(id: int): void
}

class BookController {
  -service: BookService
  +create(book: Books): void
  +getAll(): void
  +getById(id: int): void
  +delete(id: int): void
}

AuthorController --> AuthorService
CategoryController --> CategoryService
BookController --> BookService

@enduml
