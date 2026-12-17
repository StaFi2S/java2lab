package part2;

public abstract class Boat {
    private static final double MIN_PRICE = 100.0;
    private static final double XL_FACTOR = 1.2;
    private final String name;
    private final double basePrice;
    private final String tariff;
    private LifeVest appliedOption = null;

    public Boat(String name, double basePrice) {
        this(name, basePrice, "Single");
    }

    public Boat(String name, double basePrice, String tariff) {
        this.name = name;
        if (!Double.isFinite(basePrice) || basePrice <= 0) {
            System.out.println(
                    "Базовая цена исправлена на 100.");
            this.basePrice = MIN_PRICE;
        } else {
            this.basePrice = basePrice;
        }
        this.tariff = tariff == null ? "" : tariff;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getTariff() {
        return tariff;
    }

    public LifeVest getAppliedOption() {
        return appliedOption;
    }

    // Single: 0%, Double: +50%, Family: +100%.
    protected double getTariffFactor() {
        return switch (tariff) {
            case "Single" -> 1.0;
            case "Double" -> 1.5;
            case "Family" -> 2.0;
            default -> {
                System.out.println("Неизвестный тариф: "
                        + tariff + ". Используется Single.");
                yield 1.0;
            }
        };
    }

    public abstract double calculateFinalPrice();

    public double calculateFinalPrice(LifeVest vest) {
        return calculateFinalPrice(vest, "M");
    }

    public double calculateFinalPrice(LifeVest vest,
                                      String size) {
        appliedOption = vest;
        double price = calculateFinalPrice();
        if (vest == null) {
            return price;
        }
        if ("XL".equals(size)) {
            return price + vest.getPrice() * XL_FACTOR;
        }
        if (!"S".equals(size) && !"M".equals(size)
                && !"L".equals(size)) {
            System.out.println("Размер исправлен на M.");
        }
        return price + vest.getPrice();
    }

    // Названия методов из таблицы варианта 6.
    public double addVest(LifeVest vest) {
        return calculateFinalPrice(vest);
    }

    public double addVest(LifeVest vest, String size) {
        return calculateFinalPrice(vest, size);
    }
}
