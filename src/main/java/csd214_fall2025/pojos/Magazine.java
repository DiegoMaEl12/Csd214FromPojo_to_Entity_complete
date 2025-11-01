package csd214_fall2025.pojos;

import java.time.LocalDate;

/**
 * DTO for {@link csd214_fall2025.entites.MagazineEntity}
 */
public class Magazine extends Publication{
    private int orderQty;
    private LocalDate currentIssue;

    public Magazine(){
        super();
        this.orderQty = 0;
    }

    public Magazine(int orderQty, LocalDate currentIssue, String title, double price, int copies, String isbn_10, String description) {
        super(title, price, copies, isbn_10, description);
        this.orderQty = orderQty;
        this.currentIssue = currentIssue;
    }

    public int getOrderQty() {
        return orderQty;
    }

    public void setOrderQty(int orderQty) {
        this.orderQty = orderQty;
    }

    public LocalDate getCurrentIssue() {
        return currentIssue;
    }

    public void setCurrentIssue(LocalDate currentIssue) {
        this.currentIssue = currentIssue;
    }

    @Override
    public void edit(){
        System.out.println("Edit Title (" + getTitle() + " [enter for no changes])");
        setTitle(getInput(getTitle()));
        System.out.println("Edit copies (" + getCopies() + " [enter for no changes])");
        setCopies(getInput(getCopies()));
        System.out.println("Edit price (" + getPrice() + " [enter for no changes])");
        setPrice(getInput(getPrice()));
        System.out.println("Edit ISBN-10 (" + getIsbn_10() + " [enter for no changes])");
        setIsbn_10(getInput(getIsbn_10()));
        System.out.println("Edit description (" + getDescription() + " [enter for no changes])");
        setDescription(getInput(getDescription()));
        System.out.println("Edit order quantity (" + orderQty + " [enter for no changes]): ");
        orderQty = getInput(orderQty);
        System.out.println("Edit issue date (" + currentIssue + " [enter for no changes]): ");
        currentIssue = getInput(currentIssue);
    }
    @Override
    public void initialize(){
        System.out.println("Enter Title:");
        setTitle(getInput("no title"));
        System.out.println("Enter copies:");
        setCopies(getInput(0));
        System.out.println("Enter price:");
        setPrice(getInput(0.0d));
        System.out.println("Enter ISBN-10:");
        setIsbn_10(getInput("no isbn"));
        System.out.println("Enter description:");
        setDescription(getInput("no description"));
        System.out.println("Enter current issue date (YYYY-MM-DD): ");
        currentIssue = getInput(LocalDate.now());
        System.out.println("Enter order quantity: ");
        orderQty = getInput(0);
    }
}
