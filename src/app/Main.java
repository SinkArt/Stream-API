package app;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;


public class Main {
    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
                new Product("Ноутбук", "Електроніка", 1000),
                new Product("кофеварка", "Битова техніка", 50),
                new Product("Навушники", "Електроніка", 70),
                new Product("Блендер", "Битова техніка", 40),
                new Product("Планшет", "Електроніка", 770),
                new Product("Диван", "Меблі", 600),
                new Product("Крісло", "Меблі", 80)
        );

        Map<String, List<Product>> groupedProducts = products.stream()
                .collect(Collectors.groupingBy(
                        Product::category
                ));

        System.out.println("\n1. Продукти, згруповані за категоріями");
        groupedProducts.forEach((category, productList) -> {
            System.out.println("Категорія: " + category);

            productList.forEach(product ->
                    System.out.println( product.name())
            );
        });

        Map<String, Double> averagePricesByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        Product::category,
                        Collectors.averagingDouble(Product::price)
                ));

        System.out.println("\n2. Середні ціни");
        averagePricesByCategory.forEach((category, avgPrice) ->
                System.out.printf("%s: %.2f\n", category, avgPrice)
        );

        Optional<Map.Entry<String, Double>> highestPricedCategory =
                averagePricesByCategory.entrySet().stream()
                        .max(Comparator.comparingDouble(Map.Entry::getValue));

        System.out.println("\n3. Категорію з найвищою середньою ціною");

        highestPricedCategory.ifPresent
                (resultEntry -> System.out.printf(
                resultEntry.getKey(),
                resultEntry.getValue()));
    }
}