package csd214_fall2025.pojos;

import java.time.LocalDate;

/**
 * DTO for {@link csd214_fall2025.entites.DiscMagEntity}
 */
public class DiscMag extends Magazine {
    private boolean hasDisc;
    public DiscMag() {
        super();
        this.hasDisc = false;
    }
    public DiscMag(boolean hasDisc, int orderQty, LocalDate currentIssue, String title, double price, int copies, String isbn_10, String description) {
        super(orderQty, currentIssue, title, price, copies, isbn_10, description);
        this.hasDisc = hasDisc;
    }
    public boolean isHasDisc() {
        return hasDisc;
    }
    public void setHasDisc(boolean hasDisc) {
        this.hasDisc = hasDisc;
    }
    @Override
    public void edit(){
        super.edit();
        System.out.println("Edit if it has a disc, (current: " + hasDisc + "): ");
        hasDisc = getInput(hasDisc);
    }
    @Override
    public void initialize(){
        super.initialize();
        System.out.println("Does it have a disc? (true/false): ");
        hasDisc = getInput(false);
    }

    public void sellItem() {
        if (getCopies() > 0) {
            setCopies(getCopies() - 1);
            System.out.println("Sold one copy of " + getTitle() + (hasDisc ? " with disc." : "."));
        } else {
            System.out.println("No copies left to sell for " + getTitle());
        }
    }
    @Override
    public String toString(){
        return "(DISC) " + super.toString() + ", Has Disc: " + hasDisc;
    }


}
