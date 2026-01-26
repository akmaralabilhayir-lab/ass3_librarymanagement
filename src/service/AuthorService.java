package service;

import exception.DuplicateResourceException;
import exception.ResourceNotFoundException;
import model.Author;
import repository.AuthorRepository;

import java.util.List;

public class AuthorService {
    private  AuthorRepository repo = new AuthorRepository();
    public void add(Author author) {
        author.validate();
        if (repo.existsByName(author.getName())) {
            throw new DuplicateResourceException(
                    "Author with name '" + author.getName() + "' already exists"
            );
        }
        repo.create(author);
    }

    public List<Author> getAll() {
        return repo.getAll();
    }

    public Author getById(int id) {
        Author author = repo.getById(id);
        if (author == null) {
            throw new ResourceNotFoundException("Author not found with id=" + id);
        }
        return author;
    }

    public void update(int id, Author author) {
        getById(id);
        author.validate();
        repo.update(id, author);
    }

    public void delete(int id) {
        getById(id);
        repo.delete(id);
    }
}
