package model;

public abstract class BaseEntity {
    protected int id;
    protected String name;

    public BaseEntity(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId(int id) {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName(String name) {
        return name;
    }
    public void setName(String name ) {
        this.name = name;
    }

    public void printInfo() {
        System.out.println(getInfo());
    }

    public abstract String getInfo();
    public abstract void validate();


}
