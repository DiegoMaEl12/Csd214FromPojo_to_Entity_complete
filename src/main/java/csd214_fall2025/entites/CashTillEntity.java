package csd214_fall2025.entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class CashTillEntity extends ProductEntity {
    @Column(name = "running_total", nullable = false)
    private double runningTotal;

    @Column(name = "product_id")
    private String productId;

    public double getRunningTotal() {
        return runningTotal;
    }

    public void setRunningTotal(double runningTotal) {
        this.runningTotal = runningTotal;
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