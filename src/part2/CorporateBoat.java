package part2;

public class CorporateBoat extends Boat {
    private final int activeBoatsCount;

    public CorporateBoat(String name, double basePrice,
                         String tariff, int activeBoatsCount) {
        super(name, basePrice, tariff);
        if (activeBoatsCount < 1) {
            System.out.println("Число лодок исправлено на 1.");
            this.activeBoatsCount = 1;
        } else {
            this.activeBoatsCount = activeBoatsCount;
        }
    }

    public int getActiveBoatsCount() {
        return activeBoatsCount;
    }

    @Override
    public double calculateFinalPrice() {
        return getBasePrice() * getTariffFactor()
                * activeBoatsCount;
    }

    @Override
    public double calculateFinalPrice(LifeVest vest,
                                      String size) {
        if (vest != null) {
            System.out.println("Доп. опция для компании "
                    + "не применяется; стандартная цена.");
        }
        return calculateFinalPrice();
    }
}
