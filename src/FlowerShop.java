import java.util.List;

// Главный класс приложения
public class FlowerShop {
    public static void main(String[] args) {
        System.out.println("=== ЦВЕТОЧНИЦА ===\n");

        // Создание объектов цветов (демонстрация полиморфизма)
        Flower rose1 = new Rose("Красная роза", 150.0, 8, 45.5, "Красный", true);
        Flower rose2 = new Rose("Белая роза", 170.0, 9, 50.0, "Белый", true);
        Flower tulip1 = new Tulip("Желтый тюльпан", 80.0, 7, 35.0, "Желтый", false);
        Flower tulip2 = new Tulip("Махровый тюльпан", 120.0, 6, 40.0, "Розовый", true);
        Flower lily1 = new Lily("Белая лилия", 200.0, 5, 60.0, "Белый", "сильный");
        Flower lily2 = new Lily("Тигровая лилия", 180.0, 4, 55.0, "Оранжевый", "слабый");

        // Создание аксессуаров
        Accessory wrapper = new Accessory("Подарочная упаковка", 50.0, "Пленка");
        Accessory ribbon = new Accessory("Атласная лента", 30.0, "Атлас");
        Accessory basket = new Accessory("Плетеная корзинка", 200.0, "Лоза");

        // Создание букета и добавление цветов с аксессуарами
        Bouquet bouquet = new Bouquet("Весеннее настроение");
        bouquet.addFlower(rose1);
        bouquet.addFlower(rose2);
        bouquet.addFlower(tulip1);
        bouquet.addFlower(tulip2);
        bouquet.addFlower(lily1);
        bouquet.addAccessory(wrapper);
        bouquet.addAccessory(ribbon);

        System.out.println("СОЗДАН БУКЕТ:");
        bouquet.printBouquetInfo();

        // Демонстрация equals()
        System.out.println("ДЕМОНСТРАЦИЯ equals():");
        Flower roseCopy = new Rose("Красная роза", 150.0, 8, 45.5, "Красный", true);
        System.out.println("  rose1 равен roseCopy? " + rose1.equals(roseCopy)); // true
        System.out.println("  rose1 равен tulip1? " + rose1.equals(tulip1));   // false
        System.out.println();

        // Сортировка цветов по свежести
        System.out.println("СОРТИРОВКА ЦВЕТОВ ПО СВЕЖЕСТИ (от свежих к увядающим):");
        bouquet.sortFlowersByFreshness();
        for (Flower flower : bouquet.getFlowers()) {
            System.out.println("  " + flower.getFlowerType() + " \"" + flower.getName() +
                    "\" - свежесть: " + flower.getFreshnessLevel() + "/10");
        }
        System.out.println();

        // Поиск цветов по длине стебля
        double minLength = 40.0;
        double maxLength = 55.0;
        System.out.println("ПОИСК ЦВЕТОВ С ДЛИНОЙ СТЕБЛЯ ОТ " + minLength + " ДО " + maxLength + " СМ:");
        List<Flower> foundFlowers = bouquet.findFlowersByStemLength(minLength, maxLength);
        if (foundFlowers.isEmpty()) {
            System.out.println("  Цветы не найдены");
        } else {
            for (Flower flower : foundFlowers) {
                System.out.println("  " + flower.getFlowerType() + " \"" + flower.getName() +
                        "\" - длина: " + flower.getStemLength() + " см");
            }
        }
        System.out.println();

        // Демонстрация использования set методов
        System.out.println("ИЗМЕНЕНИЕ ХАРАКТЕРИСТИК ЦВЕТКА (set методы):");
        System.out.println("  До изменения: " + lily1);
        lily1.setFreshnessLevel(3);
        lily1.setPrice(190.0);
        System.out.println("  После изменения: " + lily1);
        System.out.println();

        // Добавление еще одного аксессуара
        System.out.println("ДОБАВЛЕНИЕ НОВОГО АКСЕССУАРА:");
        bouquet.addAccessory(basket);
        System.out.println("  Аксессуар добавлен!");
        bouquet.printBouquetInfo();
    }
}
