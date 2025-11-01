package csd214_fall2025.pojos;

/**
 * DTO for {@link csd214_fall2025.entites.ComicBookEntity}
 */
public class ComicBook extends Publication{
    private String illustrator;

    public ComicBook(String title, double price, int copies, String isbn_10, String description, String illustrator) {
        super(title, price, copies, isbn_10, description);
        this.illustrator = illustrator;
    }

    public ComicBook() {
        super();
        this.illustrator = "";
    }

    public String getIllustrator() {
        return illustrator;
    }

    public void setIllustrator(String illustrator) {
        this.illustrator = illustrator;
    }

    @Override
    public void edit() {
        System.out.println("Edit Title (" + getTitle() + " [enter for no changes])");
        setTitle(getInput(getTitle()));
        System.out.println("Edit Illustrator (" + getIllustrator() + " [enter for no changes])");
        setIllustrator(getInput(getIllustrator()));
        System.out.println("Edit copies (" + getCopies() + " [enter for no changes])");
        setCopies(getInput(getCopies()));
        System.out.println("Edit price (" + getPrice() + " [enter for no changes])");
        setPrice(getInput(getPrice()));
        System.out.println("Edit ISBN-10 (" + getIsbn_10() + " [enter for no changes])");
        setIsbn_10(getInput(getIsbn_10()));
        System.out.println("Edit description (" + getDescription() + " [enter for no changes])");
        setDescription(getInput(getDescription()));
    }

    @Override
    public void initialize() {
        System.out.println("Enter Title:");
        setTitle(getInput("no title"));
        System.out.println("Enter Illustrator:");
        setIllustrator(getInput("no illustrator"));
        System.out.println("Enter copies:");
        setCopies(getInput(0));
        System.out.println("Enter price:");
        setPrice(getInput(0.0));
        System.out.println("Enter ISBN-10:");
        setIsbn_10(getInput("no isbn_10"));
        System.out.println("Enter description:");
        setDescription(getInput("no description"));
    }

    @Override
    public String toString() {
        return "ComicBook{" +
                "illustrator='" + illustrator + '\'' +
                "} " + super.toString();
    }
}
