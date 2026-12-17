package part2;

public class LifeVest {
    private final String name;
    private double price;

    public LifeVest(String name, double price) {
        this.name = name;
        setPrice(price);
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price < 0) {
            System.out.println("Цена жилета исправлена на 0.");
            this.price = 0;
        } else {
            this.price = price;
        }
    }
}
