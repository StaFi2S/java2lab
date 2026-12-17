package part2;

public class IndividualBoat extends Boat {
    public IndividualBoat(String name, double basePrice) {
        super(name, basePrice);
    }

    public IndividualBoat(String name, double basePrice,
                          String tariff) {
        super(name, basePrice, tariff);
    }

    @Override
    public double calculateFinalPrice() {
        return getBasePrice() * getTariffFactor();
    }
}
