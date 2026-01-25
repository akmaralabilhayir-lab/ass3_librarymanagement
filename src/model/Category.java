package model;
public class Category extends BaseEntity {
    public Category(int id, String name) {
        super(id, name);
        validate();
    }

    public String getInfo() {
        return "Category: " + name;
    }

    public void validate() {
        if (name == null || name.isEmpty()) {
            throw new RuntimeException("Category name must not be empty");
        }
    }
}

