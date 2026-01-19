package model;

import exception.InvalidInputException;
import model.interfaces.Validatable;
public class Books extends BaseEntity implements Validatable{
    private Author author;
    private boolean available;

    public Books(int id, String name, Author author, boolean available) {
        super(id, name);
        this.author = author;
        this.available = available;
        validate();
    }

    public Author getAuthor() {return author;}
    public boolean isAvailable() {return available;}
    public void setAvailable(boolean available) {this.available = available;}

    public String getInfo() {
        return "Book{ id: " + id + " name: " + name + " author: " + author.getName() + " available: " + available + "}";
    }

    public void validate() {
        if (name == null) {
            throw new RuntimeException("Book name must be not empty");
        }
        if (author == null) {
            throw new RuntimeException(" Author must be not empty");
        }
    }

}
