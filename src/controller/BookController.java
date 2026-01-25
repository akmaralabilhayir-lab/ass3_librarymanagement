package controller;

import model.Books;
import service.BookService;

public class BookController {
    private BookService service = new BookService();

    public void create(Books book) {
        service.add(book);
        System.out.println("Created: " + book.getInfo());
    }

    public void getAll() {
        service.getAll().forEach(Books::printInfo);
    }
}
