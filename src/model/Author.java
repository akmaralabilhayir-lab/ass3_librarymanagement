package model;
import model.interfaces.Validatable;
public class Author  extends BaseEntity implements Validatable {
    public Author(int id, String name) {
        super(id, name);
        validate();
    }

    public String getInfo() {
        return "Author: " + name;
    }

    public void validate() {
        if (name == null) {
            throw new RuntimeException("Author name must be not empty");
        }
    }
}
