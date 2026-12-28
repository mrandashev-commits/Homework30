package kg.attractor.java;

import kg.attractor.java.homework.RestaurantOrders;
import kg.attractor.java.lesson.MovieCollection;

public class Main {

    public static void main(String[] args) {

        // это для занятия
        var movieCollection = MovieCollection.readFromJson();

        // это для домашки
        // выберите любое количество заказов, какое вам нравится.

        var ro = RestaurantOrders.read("orders_100.json");
        //var orders = RestaurantOrders.read("orders_1000.json").getOrders();
        //var orders = RestaurantOrders.read("orders_10_000.json").getOrders();

        // протестировать ваши методы вы можете как раз в этом файле (или в любом другом, в котором вам будет удобно)
        System.out.println("--- Top 3 orders ---");
        ro.getTopNOrders(3).forEach(System.out::println);

        System.out.println("\n--- Bottom 3 orders ---");
        ro.getBottomNOrders(3).forEach(System.out::println);

        System.out.println("\n--- Most profitable home delivery ---");
        System.out.println(ro.getMostProfitableHomeOrder());

        System.out.println("\n--- Least profitable home delivery ---");
        System.out.println(ro.getLeastProfitableHomeOrder());

        System.out.printf("\nTotal sum: %.2f%n", ro.getTotalOrdersSum());
        System.out.println("Unique emails: " + ro.getSortedUniqueEmails().size());
        System.out.println("Top customer: " + ro.getTopSpendingCustomer());
        System.out.println("Lowest customer: " + ro.getLowestSpendingCustomer());

        System.out.println("\n--- Total sold items ---");
        ro.getTotalSoldItemsCount().forEach((item, count) ->
                System.out.println(item + ": " + count));

        System.out.println("\n--- Unique items by customer ---");
        ro.getUniqueItemsByCustomer().entrySet().stream()
                .limit(3)
                .forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue()));
    }
}

