package models;

import java.util.List;

public class Order {
    private Integer id;
    private List<Product> products;
    private String ownerName;
    private String ownerEmail;
    private String status;
    private Double totalPrice;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerEmail() {
        return ownerEmail;
    }

    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Order(Integer id, List<Product> products, String ownerName, String ownerEmail, String status, Double totalPrice) {
        this.id = id;
        this.products = products;
        this.ownerName = ownerName;
        this.ownerEmail = ownerEmail;
        this.status = status;
        this.totalPrice = totalPrice;
    }
}
