package kg.attractor.java.homework;

import kg.attractor.java.homework.domain.Item;
import java.util.Map;

import java.util.Set;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.stream.Collectors;

import com.google.gson.Gson;

import kg.attractor.java.homework.domain.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class RestaurantOrders {
    // Этот блок кода менять нельзя! НАЧАЛО!
    private List<Order> orders;

    private RestaurantOrders(String fileName) {
        var filePath = Path.of("data", fileName);
        Gson gson = new Gson();
        try {
            orders = List.of(gson.fromJson(Files.readString(filePath), Order[].class));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static RestaurantOrders read(String fileName) {
        var ro = new RestaurantOrders(fileName);
        ro.getOrders().forEach(Order::calculateTotal);
        return ro;
    }

    public List<Order> getOrders() {
        return orders;
    }
    // Этот блок кода менять нельзя! КОНЕЦ!

    //----------------------------------------------------------------------
    //------   Реализация ваших методов должна быть ниже этой линии   ------
    //----------------------------------------------------------------------
    public void printOrders() {
        orders.forEach(System.out::println);
    }

    public List<Order> getTopNOrders(int n) {
        return orders.stream()
                .sorted(Comparator.comparingDouble(Order::getTotal).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    public List<Order> getBottomNOrders(int n) {
        return orders.stream()
                .sorted(Comparator.comparingDouble(Order::getTotal))
                .limit(n)
                .collect(Collectors.toList());
    }

    public List<Order> getHomeDeliveryOrders() {
        return orders.stream()
                .filter(Order::isHomeDelivery)
                .collect(Collectors.toList());
    }

    public Order getMostProfitableHomeOrder() {
        return getHomeDeliveryOrders().stream()
                .max(Comparator.comparingDouble(Order::getTotal))
                .orElse(null);
    }

    public Order getLeastProfitableHomeOrder() {
        return getHomeDeliveryOrders().stream()
                .min(Comparator.comparingDouble(Order::getTotal))
                .orElse(null);
    }

    public List<Order> getOrdersInTotalRange(double minOrderTotal, double maxOrderTotal) {
        return orders.stream()
                .filter(o -> o.getTotal() > minOrderTotal && o.getTotal() < maxOrderTotal)
                .collect(Collectors.toList());
    }

    public double getTotalOrdersSum() {
        return orders.stream()
                .mapToDouble(Order::getTotal)
                .sum();
    }

    public List<String> getSortedUniqueEmails() {
        var emails = orders.stream()
                .map(o -> o.getCustomer().getEmail())
                .collect(Collectors.toCollection(TreeSet::new));
        return new ArrayList<>(emails);
    }


    public Map<String, List<Order>> getOrdersByCustomer() {
        return orders.stream()
                .collect(Collectors.groupingBy(o -> o.getCustomer().getFullName()));
    }

    public Map<String, Double> getTotalSpentByCustomer() {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.getCustomer().getFullName(),
                        Collectors.summingDouble(Order::getTotal)
                ));
    }

    public String getTopSpendingCustomer() {
        return getTotalSpentByCustomer().entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public String getLowestSpendingCustomer() {
        return getTotalSpentByCustomer().entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public Map<String, Integer> getTotalSoldItemsCount() {
        return orders.stream()
                .flatMap(o -> o.getItems().stream())
                .collect(Collectors.groupingBy(
                        Item::getName,
                        Collectors.summingInt(Item::getAmount)
                ));
    }


    public Map<String, Set<String>> getUniqueItemsByCustomer() {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.getCustomer().getFullName(),
                        Collectors.flatMapping(
                                o -> o.getItems().stream().map(Item::getName),
                                Collectors.toSet()
                        )
                ));
    }

    // Наполните этот класс решением домашнего задания.
    // Вам необходимо создать все необходимые методы
    // для решения заданий из домашки :)
    // вы можете добавлять все необходимые imports
    //
}
