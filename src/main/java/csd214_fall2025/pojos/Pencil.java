package csd214_fall2025.pojos;

/**
 * DTO for {@link csd214_fall2025.entites.PencilEntity}
 */
public class Pencil extends Product {
    private String color;
    public Pencil() {
    }

    public Pencil(String color, String ProductID, String name, int Price) {
        this.color = color;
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

