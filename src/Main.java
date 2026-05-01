import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        //Книги
        Product book1 = new Product(1L, "Над пропастью во ржи", "Books", new BigDecimal(100));
        Product book2 = new Product(2L, "1984", "Books", new BigDecimal(97));
        Product book3 = new Product(3L, "Противостояние", "Books", new BigDecimal(340));

        // Детские товары
        Product product1 = new Product(4L, "Радио няня", "Children's products", new BigDecimal(25000));
        Product product2 = new Product(5L, "Коляска", "Children's products", new BigDecimal(7000));
        Product product3 = new Product(6L, "Автолюлька", "Children's products", new BigDecimal(60000));

        // Игрушки
        Product toy1 = new Product(7L, "Машинка", "Toys", new BigDecimal(5000));
        Product toy2 = new Product(8L, "Мячик", "Toys", new BigDecimal(10000));
        Product toy3 = new Product(9L, "Кукла", "Toys", new BigDecimal(6542));

        Set<Product> orderProduct1 = new HashSet<>(Arrays.asList(book1, product1, toy1));
        Set<Product> orderProduct2 = new HashSet<>(Arrays.asList(book3, product2, toy3, book2));
        Set<Product> orderProduct3 = new HashSet<>(Arrays.asList(book3, product3, toy2));
        Set<Product> orderProduct4 = new HashSet<>(Arrays.asList(book2, product1, toy3, toy1));
        Set<Product> orderProduct5 = new HashSet<>(Arrays.asList(book1, product3, toy1));
        Set<Product> orderProduct6 = new HashSet<>(Arrays.asList(book3, product2, toy3));
        Set<Product> orderProduct7 = new HashSet<>(Arrays.asList(book2, product2, toy2, product1));

        // Создаем заказы с уникальными ID
        Order order1 = new Order(1L, LocalDate.of(2021, 3, 15), LocalDate.of(2021, 3, 16), "Completed", orderProduct1);
        Order order2 = new Order(2L, LocalDate.of(2021, 1, 1), LocalDate.of(2021, 1, 2), "Completed", orderProduct2);
        Order order3 = new Order(3L, LocalDate.of(2021, 1, 13), LocalDate.of(2021, 1, 14), "Completed", orderProduct3);
        Order order4 = new Order(4L, LocalDate.of(2021, 4, 1), LocalDate.of(2021, 4, 2), "Completed", orderProduct4);
        Order order5 = new Order(5L, LocalDate.of(2021, 2, 25), LocalDate.of(2021, 2, 26), "Completed", orderProduct5);
        Order order6 = new Order(6L, LocalDate.of(2021, 3, 18), LocalDate.of(2021, 3, 19), "Completed", orderProduct6);
        Order order7 = new Order(7L, LocalDate.of(2021, 5, 7), LocalDate.of(2021, 5, 7), "Completed", orderProduct7);
        Order order8 = new Order(8L, LocalDate.of(2021, 2, 14), LocalDate.of(2021, 2, 15), "Completed", orderProduct2);
        //Order order9 = new Order(9L, LocalDate.of(2021, 3, 14), LocalDate.of(2021, 3, 15), "Completed", orderProduct3);

        Customer customer1 = new Customer(1L, "Иван", 2L, new HashSet<>(Arrays.asList(order1, order4, order3, order5, order6)));
        Customer customer2 = new Customer(2L, "Мария", 2L, new HashSet<>(Arrays.asList(order2, order4, order3, order5, order7)));
        Customer customer3 = new Customer(3L, "Платон", 2L, new HashSet<>(Arrays.asList(order4, order3, order5, order1, order6)));
        Customer customer4 = new Customer(4L, "Максим", 2L, new HashSet<>(Arrays.asList(order2, order4, order3, order5, order7)));
        Customer customer5 = new Customer(5L, "Анна", 2L, new HashSet<>(Arrays.asList(order1, order4, order5, order8, order6, order2)));

        List<Customer> customers = Arrays.asList(customer1, customer2, customer3, customer4, customer5);


        //Задание 1
        System.out.println("Задание 1: Продукты из категории 'Books' с ценой > 100");
        List<Product> booksAbove100 = customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .flatMap(o -> o.getProducts().stream())
                .filter(p -> "Books".equals(p.getCategory()) && p.getPrice().compareTo(new BigDecimal("100")) > 0)
                .distinct()
                .toList();
        booksAbove100.forEach(System.out::println);
        System.out.println();

        //Задание 2
        System.out.println("Задание 2: Заказы с продуктами из категории 'Children's products'");
        List<Order> ordersWithChildrenProducts = customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .filter(o -> o.getProducts().stream().anyMatch(p -> "Children's products".equals(p.getCategory())))
                .distinct()
                .toList();
        ordersWithChildrenProducts.forEach(System.out::println);
        System.out.println();

        //Задание 3
        System.out.println("Задание 3: Сумма всех продуктов из категории 'Toys' после скидки 10%");
        BigDecimal sumToysAfterDiscount = customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .flatMap(o -> o.getProducts().stream())
                .filter(p -> "Toys".equals(p.getCategory()))
                .map(p -> p.getPrice().multiply(new BigDecimal("0.9")).setScale(2, RoundingMode.HALF_UP))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Сумма со скидкой 10%: " + sumToysAfterDiscount);
        System.out.println();

        //Задание 4
        System.out.println("Задание 4: Продукты, заказанные клиентом уровня 2 между 01-фев-2021 и 01-апр-2021");
        LocalDate startDate = LocalDate.of(2021, 2, 1);
        LocalDate endDate = LocalDate.of(2021, 4, 1);
        List<Product> productsLevel2InRange = customers.stream()
                .filter(c -> c.getLevel() == 2L)
                .flatMap(c -> c.getOrders().stream())
                .filter(o -> !o.getOrderDate().isBefore(startDate) && !o.getOrderDate().isAfter(endDate))
                .flatMap(o -> o.getProducts().stream())
                .distinct()
                .toList();
        productsLevel2InRange.forEach(System.out::println);
        System.out.println();

        //Задание 5
        System.out.println("Задание 5: Топ 2 самых дешевых продукта из категории 'Books'");
        List<Product> cheapestBooks = customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .flatMap(o -> o.getProducts().stream())
                .filter(p -> "Books".equals(p.getCategory()))
                .distinct()
                .sorted(Comparator.comparing(Product::getPrice))
                .limit(2)
                .toList();
        cheapestBooks.forEach(System.out::println);
        System.out.println();

        //Задание 6
        System.out.println("Задание 6: 3 самых последних сделанных заказа");
        List<Order> last3Orders = customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .distinct()
                .sorted((o1, o2) -> o2.getOrderDate().compareTo(o1.getOrderDate()))
                .limit(3)
                .toList();
        last3Orders.forEach(System.out::println);
        System.out.println();

        //Задание 7
        System.out.println("Задание 7: Заказы, сделанные 15-марта-2021 (ID в консоль, затем список продуктов) ");
        LocalDate targetDate = LocalDate.of(2021, 3, 15);
        List<Order> ordersOnMar15 = customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .filter(o -> o.getOrderDate().equals(targetDate))
                .distinct()
                .toList();
        System.out.print("ID заказов: ");
        ordersOnMar15.forEach(o -> System.out.print(o.getId() + " "));
        System.out.println();
        List<Product> productsFromMar15Orders = ordersOnMar15.stream()
                .flatMap(o -> o.getProducts().stream())
                .distinct()
                .toList();
        productsFromMar15Orders.forEach(System.out::println);
        System.out.println();

        //Задание 8
        System.out.println("Задание 8: Общая сумма всех заказов, сделанных в феврале 2021");
        BigDecimal totalFeb2021 = customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .filter(o -> o.getOrderDate().getYear() == 2021 && o.getOrderDate().getMonthValue() == 2)
                .flatMap(o -> o.getProducts().stream())
                .map(Product::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Общая сумма: " + totalFeb2021);
        System.out.println();

        //Задание 9
        System.out.println("Задание 9: Средний платеж по заказам, сделанным 14-марта-2021");
        LocalDate mar14 = LocalDate.of(2021, 3, 14);
        OptionalDouble avgPaymentMar14 = customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .filter(o -> o.getOrderDate().equals(mar14))
                .flatMap(o -> o.getProducts().stream())
                .mapToDouble(p -> p.getPrice().doubleValue())
                .average();
        avgPaymentMar14.ifPresentOrElse(
                avg -> System.out.println("Средний платеж: " + avg),
                () -> System.out.println("Нет заказов на эту дату")
        );
        System.out.println();

        //Задание 10
        System.out.println("Задание 10: Статистика по продуктам категории 'Books'");
        DoubleSummaryStatistics bookStats = customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .flatMap(o -> o.getProducts().stream())
                .filter(p -> "Books".equals(p.getCategory()))
                .mapToDouble(p -> p.getPrice().doubleValue())
                .summaryStatistics();
        System.out.printf("Сумма: %.2f, Среднее: %.2f, Макс: %.2f, Мин: %.2f, Кол-во: %d%n",
                bookStats.getSum(), bookStats.getAverage(), bookStats.getMax(), bookStats.getMin(), bookStats.getCount());
        System.out.println();

        //Задание 11
        System.out.println("Задание 11: Map<Long, Integer> (id заказа -> кол-во товаров)");
        Map<Long, Integer> orderProductCount = customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .distinct()
                .collect(Collectors.toMap(
                        Order::getId,
                        o -> o.getProducts().size()
                ));
        orderProductCount.forEach((k, v) -> System.out.println("Order " + k + " -> " + v + " products"));
        System.out.println();

        //Задание 12
        System.out.println(" Задание 12: Map<Customer, List<Order>>");
        Map<Customer, List<Order>> customerOrdersMap = customers.stream()
                .collect(Collectors.toMap(
                        c -> c,
                        c -> new ArrayList<>(c.getOrders())
                ));
        customerOrdersMap.forEach((cust, ords) -> System.out.println(cust + " -> заказов: " + ords.size()));
        System.out.println();

        //Задание 13
        System.out.println("Задание 13: Map<Order, Double> (заказ -> общая сумма)");
        Map<Order, Double> orderTotalMap = customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .distinct()
                .collect(Collectors.toMap(
                        o -> o,
                        o -> o.getProducts().stream()
                                .map(Product::getPrice)
                                .reduce(BigDecimal.ZERO, BigDecimal::add)
                                .doubleValue()
                ));
        orderTotalMap.forEach((order, total) -> System.out.println("Order " + order.getId() + " -> " + total));
        System.out.println();

        //Задание 14
        System.out.println("Задание 14: Map<String, List<String>> (категория -> названия товаров)");
        Map<String, List<String>> categoryToProductNames = customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .flatMap(o -> o.getProducts().stream())
                .distinct()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.mapping(Product::getName, Collectors.toList())
                ));
        categoryToProductNames.forEach((cat, names) -> System.out.println(cat + " -> " + names));
        System.out.println();

        //Задание 15
        System.out.println("Задание 15: Map<String, Product> (самый дорогой продукт по категории)");
        Map<String, Product> mostExpensiveByCategory = customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .flatMap(o -> o.getProducts().stream())
                .distinct()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(Product::getPrice)),
                                Optional::get
                        )
                ));
        mostExpensiveByCategory.forEach((cat, prod) -> System.out.println(cat + " -> " + prod.getName() + " (" + prod.getPrice() + ")"));
    }
}
