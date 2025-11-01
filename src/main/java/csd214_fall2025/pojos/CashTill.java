package csd214_fall2025.pojos;


/**
 * DTO for {@link csd214_fall2025.entites.CashTillEntity}
 */
public class CashTill extends Product {
    private double runningTotal;

    public CashTill() {
        this.runningTotal = 0.0;
    }

    public void sellItem(SaleableItem item) {
        if(item==null) {
            System.out.println("No item to process...");
            return;
        }
        item.sellCopy();
        double price = item.getPrice();
        runningTotal += price;
        System.out.println("Added item price: $" + price + " to running total.");
        showTotal();
        System.out.println("Item processed successfully.");
    }

    private void showTotal() {
        System.out.println("Current running total: $" + runningTotal);
    }

    public double getRunningTotal() {
        return runningTotal;
    }

    public void setRunningTotal(double runningTotal) {
        this.runningTotal = runningTotal;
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
