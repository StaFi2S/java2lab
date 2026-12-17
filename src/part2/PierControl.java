package part2;

import java.util.Locale;

public class PierControl {
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;
    private final NotificationService notificationService;

    public PierControl(NotificationService notificationService) {
        if (notificationService == null) {
            throw new IllegalArgumentException("Нет сервиса.");
        }
        this.notificationService = notificationService;
    }

    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public void processPayment(Boat boat, String contact,
                               double finalPrice) {
        if (boat == null || !Double.isFinite(finalPrice)
                || finalPrice <= 0) {
            System.out.println("Оплата отклонена.");
            return;
        }
        totalOrdersCount++;
        totalRevenue += finalPrice;
        String receipt = String.format(Locale.US,
                "%s: %.2f руб.", boat.getName(), finalPrice);
        notificationService.sendNotification(receipt, contact);
    }

    public static void printGlobalStats() {
        System.out.println("Заказов: " + totalOrdersCount);
        System.out.printf(Locale.US, "Выручка: %.2f руб.%n",
                totalRevenue);
    }

    public static void main(String[] args) {
        System.out.println("Часть 2. Прокат лодок и каяков");
        LifeVest vest = new LifeVest("Доп. жилет", 200.0);

        PierControl smsPier = new PierControl(
                new SmsNotification());
        Boat individual = new IndividualBoat("Каяк", 1000.0);
        smsPier.processPayment(individual, "+70000000000",
                individual.addVest(vest, "XL"));

        PierControl emailPier = new PierControl(
                new EmailNotification());
        Boat corporate = new CorporateBoat("Лодки", 1200.0,
                "Double", 5);
        emailPier.processPayment(corporate, "client@example.com",
                corporate.addVest(vest, "XL"));

        printGlobalStats();
    }
}
