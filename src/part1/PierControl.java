package part1;

import java.util.Locale;

public class PierControl {
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;

    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static void registerPayment(Boat boat, double price) {
        if (boat == null || !Double.isFinite(price)
                || price <= 0) {
            System.out.println("Оплата отклонена.");
            return;
        }
        totalOrdersCount++;
        totalRevenue += price;
        System.out.printf(Locale.US, "%s: %.2f руб.%n",
                boat.getName(), price);
    }

    public static void printGlobalStats() {
        System.out.println("Заказов: " + totalOrdersCount);
        System.out.printf(Locale.US, "Выручка: %.2f руб.%n",
                totalRevenue);
    }

    public static void main(String[] args) {
        LifeVest vest = new LifeVest("Доп. жилет", 200.0);
        Boat kayak = new Boat("Каяк", 1000.0);
        Boat boat = new Boat("Лодка", 1200.0, "Double");
        Boat family = new Boat("Семейная лодка", 1500.0,
                "Family");

        System.out.println("Часть 1. Прокат лодок и каяков");
        registerPayment(kayak, kayak.calculateFinalPrice());
        registerPayment(boat, boat.addVest(vest));
        registerPayment(family, family.addVest(vest, "XL"));
        printGlobalStats();
    }
}
