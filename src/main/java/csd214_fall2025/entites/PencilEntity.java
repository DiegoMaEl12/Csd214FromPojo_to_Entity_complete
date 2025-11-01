package csd214_fall2025.entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class PencilEntity extends ProductEntity {
    @Column(name = "color")
    private String color;

    @Column(name = "product_id")
    private String productId;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    @Override
    public void edit() {

    }

    @Override
    public void initialize() {

    }

    @Override
    public void sellCopy() {

    }

    @Override
    public double getPrice() {
        return 0;
    }
}