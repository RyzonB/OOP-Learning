package uk.ac.westminster.products_api;

// Tutorial 5: Product is abstract - a "plain" product is meaningless, so it can no longer be created with new.
// Constructors stay because the subclasses still call them through super(...).
public abstract class Product {

    private Long id;
    private String name;
    private double price;

    public Product () {}

    public Product(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // No body. Product cannot answer this question,
    // so every concrete subclass MUST answer it.
    public abstract String getSummary();

    public void setId(Long id) {
        this.id = id;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Long getId() {return id;}
    public String getName() {return name;} // When commented out, Jackson sees no getter so it skips the field and nothing is displayed.
    public double getPrice() {return price;}
}
