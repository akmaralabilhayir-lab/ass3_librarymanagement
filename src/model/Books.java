package model;

import exception.InvalidInputException;
import model.interfaces.Validatable;
public class Books extends BaseEntity implements Validatable{
    private Category category;
    private Author author;
    private boolean available;

    public Books(int id, String name, Author author, Category category, boolean available) {
        super(id, name);
        this.author = author;
        this.category = category;
        this.available = available;
        validate();
    }

    public boolean isAvailable() {return available;}
    public Author getAuthor() {return author;}
    public Category getCategory() {return category;}

    public String getInfo() {
        return "Book{ id: " + id + " name: " + name + " " + author.getInfo() +  " " + category.getInfo() + " " + " available: " + available + "}";
    }

    public String toString() {
        return getInfo();
    }

    public void validate() {
        if (name == null) {
            throw new RuntimeException("Book name must be not empty");
        }
        if (author == null) {
            throw new RuntimeException(" Author must be not empty");
        }
        if (category == null) {
            throw new RuntimeException("Category must be not empty");
        }
    }

}
