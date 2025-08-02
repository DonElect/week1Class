package models;

public class Store extends BaseModel {
    private String category;
    private String owner;

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public Store(Integer id, String name, String description, String category, String owner) {
        super(id, name, description);
        this.category = category;
        this.owner = owner;
    }
}
