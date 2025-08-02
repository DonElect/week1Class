package models;

public class Product extends BaseModel {
    private Double price;

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Product(Integer id, String name, String description, Double price) {
        super(id, name, description);
        this.price = price;
    }
}
