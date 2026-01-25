package service;

import model.Books;
import repository.BookRepository;
import java.util.List;

public class BookService {
    private BookRepository repo = new BookRepository();

    public void add(Books book) {
        book.validate();
        repo.create(book);
    }

    public List<Books> getAll() {
        return repo.getAll();
    }
}
