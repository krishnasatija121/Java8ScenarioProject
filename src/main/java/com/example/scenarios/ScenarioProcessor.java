
package com.example.scenarios;

import java.util.*;
import java.util.stream.*;
import java.time.*;
import java.time.temporal.ChronoUnit;

class Order {
    String customerId;
    double amount;
    String status;
    LocalDate date;
    public Order(String customerId, double amount, String status, LocalDate date) {
        this.customerId = customerId;
        this.amount = amount;
        this.status = status;
        this.date = date;
    }
}

class Employee {
    String name;
    double salary;
    double performanceRating;
    public Employee(String name, double salary, double performanceRating) {
        this.name = name;
        this.salary = salary;
        this.performanceRating = performanceRating;
    }
}

class Product {
    String name;
    double price;
    String category;
    int stock;
    List<Review> reviews;
    public Product(String name, double price, String category, int stock, List<Review> reviews) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.stock = stock;
        this.reviews = reviews;
    }
}

class User {
    String username;
    int age;
    boolean active;
    String email;
    int posts;
    List<Activity> activities;
    public User(String username, int age, boolean active, String email, int posts, List<Activity> activities) {
        this.username = username;
        this.age = age;
        this.active = active;
        this.email = email;
        this.posts = posts;
        this.activities = activities;
    }
}

class Transaction {
    String accountId;
    double amount;
    String type;
    public Transaction(String accountId, double amount, String type) {
        this.accountId = accountId;
        this.amount = amount;
        this.type = type;
    }
}

class Property {
    String id;
    double price;
    double size;
    public Property(String id, double price, double size) {
        this.id = id;
        this.price = price;
        this.size = size;
    }
}

class Booking {
    String destination;
    public Booking(String destination) {
        this.destination = destination;
    }
}

class Activity {
    LocalDate date;
    double distance;
    public Activity(LocalDate date, double distance) {
        this.date = date;
        this.distance = distance;
    }
}

class Course {
    String name;
    public Course(String name) {
        this.name = name;
    }
}

class Review {
    int rating;
    public Review(int rating) {
        this.rating = rating;
    }
}

public class ScenarioProcessor {

    public static double totalCompletedOrderAmount(List<Order> orders) {
        return orders.stream()
                .filter(o -> "completed".equalsIgnoreCase(o.status))
                .mapToDouble(o -> o.amount)
                .sum();
    }

    public static void adjustEmployeeSalaries(List<Employee> employees, double percentage, double threshold) {
        employees.stream()
                .filter(e -> e.performanceRating > threshold)
                .forEach(e -> e.salary += e.salary * percentage / 100);
    }

    public static Optional<Product> mostExpensiveProduct(List<Product> products) {
        return products.stream().max(Comparator.comparingDouble(p -> p.price));
    }

    public static Map<String, List<Product>> groupProductsByCategory(List<Product> products) {
        return products.stream().collect(Collectors.groupingBy(p -> p.category));
    }

    public static double averageAgeOfActiveUsers(List<User> users) {
        return users.stream()
                .filter(u -> u.active)
                .mapToInt(u -> u.age)
                .average()
                .orElse(0);
    }

    public static Map<String, Double> salesSummary(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(o -> o.customerId, Collectors.summingDouble(o -> o.amount)));
    }

    public static List<User> removeInactiveUsers(List<User> users) {
        return users.stream().filter(u -> u.active).collect(Collectors.toList());
    }

    public static List<Integer> commonElements(List<Integer> list1, List<Integer> list2) {
        Set<Integer> set = new HashSet<>(list2);
        return list1.stream().filter(set::contains).collect(Collectors.toList());
    }

    public static boolean hasDuplicateEmails(List<User> users) {
        Set<String> emails = new HashSet<>();
        return users.stream().anyMatch(u -> !emails.add(u.email));
    }

    public static List<String> usernamesWithMinLength(List<User> users, int minLength) {
        return users.stream()
                .map(u -> u.username)
                .filter(name -> name.length() >= minLength)
                .collect(Collectors.toList());
    }

    public static double totalSalesInPeriod(List<Order> orders, LocalDate start, LocalDate end) {
        return orders.stream()
                .filter(o -> "completed".equalsIgnoreCase(o.status))
                .filter(o -> !o.date.isBefore(start) && !o.date.isAfter(end))
                .mapToDouble(o -> o.amount)
                .sum();
    }

    public static double averagePostsLastMonth(List<User> users) {
        LocalDate oneMonthAgo = LocalDate.now().minus(1, ChronoUnit.MONTHS);
        return users.stream()
                .filter(u -> u.active)
                .mapToInt(u -> u.posts)
                .average()
                .orElse(0);
    }

    public static Map<String, Map<String, Double>> transactionSummary(List<Transaction> transactions) {
        return transactions.stream()
                .collect(Collectors.groupingBy(t -> t.accountId,
                        Collectors.groupingBy(t -> t.type,
                                Collectors.summingDouble(t -> t.amount))));
    }

    public static List<String> productsBelowStock(List<Product> products, int threshold) {
        return products.stream()
                .filter(p -> p.stock < threshold)
                .map(p -> p.name)
                .collect(Collectors.toList());
    }

    public static List<Employee> topPerformers(List<Employee> employees) {
        int count = (int) Math.ceil(employees.size() * 0.1);
        return employees.stream()
                .sorted(Comparator.comparingDouble(e -> -e.performanceRating))
                .limit(count)
                .collect(Collectors.toList());
    }

    public static Map<String, Long> bookingsByDestination(List<Booking> bookings) {
        return bookings.stream()
                .collect(Collectors.groupingBy(b -> b.destination, Collectors.counting()));
    }

    public static double totalDistanceLastWeek(List<User> users) {
        LocalDate oneWeekAgo = LocalDate.now().minusDays(7);
        return users.stream()
                .flatMap(u -> u.activities.stream())
                .filter(a -> !a.date.isBefore(oneWeekAgo))
                .mapToDouble(a -> a.distance)
                .sum();
    }

    public static Set<String> uniqueCourses(List<List<Course>> studentCourses) {
        return studentCourses.stream()
                .flatMap(List::stream)
                .map(c -> c.name)
                .collect(Collectors.toSet());
    }

    public static double averageRatingForReviewedProducts(List<Product> products) {
        return products.stream()
                .filter(p -> p.reviews.size() >= 5)
                .mapToDouble(p -> p.reviews.stream().mapToInt(r -> r.rating).average().orElse(0))
                .average()
                .orElse(0);
    }

    public static List<Property> filterAndSortProperties(List<Property> properties, double minPrice, double maxPrice) {
        return properties.stream()
                .filter(p -> p.price >= minPrice && p.price <= maxPrice)
                .sorted(Comparator.comparingDouble(p -> p.size))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        System.out.println("Java 8 Scenario Processor is ready.");
    }
}
