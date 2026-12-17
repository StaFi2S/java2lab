import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Lab2Tests {
    public static void main(String[] args) {
        part1.LifeVest vest = new part1.LifeVest("Жилет", 200);
        part1.Boat single = new part1.Boat("Каяк", 1000);
        part1.Boat doubleBoat = new part1.Boat("Лодка", 1200, "Double");
        part1.Boat family = new part1.Boat("Семейная", 1500, "Family");

        equal("T01", 1000, single.calculateFinalPrice());
        equal("T02", 1800, doubleBoat.calculateFinalPrice());
        equal("T03", 3000, family.calculateFinalPrice());
        equal("T04", 2000, doubleBoat.addVest(vest));
        equal("T05", 3240, family.addVest(vest, "XL"));
        check("T06", doubleBoat.getAppliedOption() == vest,
                "агрегация: ссылка на жилет сохранена");
        vest.setPrice(-1);
        equal("T07", 0, vest.getPrice());
        part1.PierControl.registerPayment(single, 1000);
        part1.PierControl.registerPayment(doubleBoat, 2000);
        part1.PierControl.registerPayment(family, 3240);
        check("T08", part1.PierControl.getTotalOrdersCount() == 3
                        && part1.PierControl.getTotalRevenue() == 6240,
                "3 заказа, выручка 6240");

        part2.LifeVest option = new part2.LifeVest("Жилет", 200);
        part2.Boat individual = new part2.IndividualBoat("Каяк", 1000);
        part2.Boat corporate = new part2.CorporateBoat(
                "Лодки", 1200, "Double", 5);

        equal("T09", 1240, individual.addVest(option, "XL"));
        double companyPrice = corporate.addVest(option, "XL");
        check("T10", companyPrice == 9000
                        && corporate.getAppliedOption() == null,
                "5 лодок, 9000, доп. опция не применена");
        equal("T11", 100, new part2.IndividualBoat(
                "Каяк", 0).calculateFinalPrice());
        part2.CorporateBoat corrected = new part2.CorporateBoat(
                "Лодки", 1000, "Family", 0);
        check("T12", corrected.getActiveBoatsCount() == 1
                        && corrected.calculateFinalPrice() == 2000,
                "1 лодка, 2000");
        equal("T13", 800, new part2.IndividualBoat(
                "Каяк", 800, "Unknown").calculateFinalPrice());

        part2.PierControl sms = new part2.PierControl(
                new part2.SmsNotification());
        part2.PierControl email = new part2.PierControl(
                new part2.EmailNotification());
        String smsOutput = capture(() -> sms.processPayment(
                individual, "+70000000000", 1240));
        check("T14", smsOutput.contains("[SMS] На номер")
                        && smsOutput.contains("1240.00"),
                "SMS чек на 1240");
        String emailOutput = capture(() -> email.processPayment(
                corporate, "client@example.com", companyPrice));
        check("T15", emailOutput.contains("[EMAIL] На адрес")
                        && emailOutput.contains("9000.00"),
                "Email чек на 9000");
        check("T16", part2.PierControl.getTotalOrdersCount() == 2
                        && part2.PierControl.getTotalRevenue() == 10240,
                "2 заказа, выручка 10240");
        String badSms = capture(() -> new part2.SmsNotification()
                .sendNotification("Чек", "123"));
        check("T17", badSms.contains("Некорректный номер"),
                "неверный SMS-номер отклонён");
        String badEmail = capture(() -> new part2.EmailNotification()
                .sendNotification("Чек", "client"));
        check("T18", badEmail.contains("Некорректный адрес"),
                "неверный Email отклонён");
        sms.processPayment(individual, "+70000000000", -1);
        check("T19", part2.PierControl.getTotalOrdersCount() == 2
                        && part2.PierControl.getTotalRevenue() == 10240,
                "оплата отклонена; статистика не изменилась");
        equal("T20", 1200, individual.addVest(option, "XXL"));

        System.out.println("Итого: 20/20 тестов пройдено.");
    }

    private static void equal(String id, double expected, double actual) {
        check(id, Math.abs(expected - actual) < 0.00001,
                "ожидалось " + expected + ", получено " + actual);
    }

    private static void check(String id, boolean passed, String details) {
        if (!passed) {
            throw new AssertionError(id + ": " + details);
        }
        System.out.println(id + " PASS: " + details);
    }

    private static String capture(Runnable action) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream temporary = new PrintStream(
                bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(temporary);
            action.run();
        } finally {
            System.setOut(original);
        }
        String text = bytes.toString(StandardCharsets.UTF_8);
        System.out.print(text);
        return text;
    }
}
