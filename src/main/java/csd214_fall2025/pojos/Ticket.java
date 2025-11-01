package csd214_fall2025.pojos;

public class Ticket extends Product implements SaleableItem {
    private String eventName;
    private String eventDate;
    private double price;
    private int availableCopies;

    public Ticket(String eventName, String eventDate, double price, int availableCopies) {
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.price = price;
        this.availableCopies = availableCopies;
    }

    @Override
    public void sellCopy() {
        if (availableCopies > 0) {
            availableCopies--;
            System.out.println("Sold one ticket for " + eventName + " on " + eventDate);
        } else {
            System.out.println("No tickets available for " + eventName);
        }
    }

    @Override
    public double getPrice() {
        return price;
    }

    public String getEventName() {
        return eventName;
    }

    public String getEventDate() {
        return eventDate;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    @Override
    public void edit() {
        System.out.println("Edit ticket for event: (current: " + eventName + "): ");
        eventName = getInput(eventName);
        System.out.println("Edit event date (current: " + eventDate + "): ");
        eventDate = getInput(eventDate);
        System.out.println("Edit ticket price (current: " + price + "): ");
        price = getInput(price);
        System.out.println("Edit available copies (current: " + availableCopies + "): ");
        availableCopies = getInput(availableCopies);
    }

    @Override
    public void initialize() {
        System.out.println("Enter event name: ");
        eventName = getInput(" ");
        System.out.println("Enter event date (YYYY-MM-DD): ");
        eventDate = getInput(" ");
        System.out.println("Enter ticket price: ");
        price = getInput(0.0);
        System.out.println("Enter available copies: ");
        availableCopies = getInput(0);
    }
}
