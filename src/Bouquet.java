import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// Класс для букета
public class Bouquet {
    private List<Flower> flowers;
    private List<Accessory> accessories;
    private String name;

    public Bouquet(String name) {
        this.name = name;
        this.flowers = new ArrayList<>();
        this.accessories = new ArrayList<>();
    }

    // Добавление цветка
    public void addFlower(Flower flower) {
        flowers.add(flower);
    }

    // Добавление аксессуара
    public void addAccessory(Accessory accessory) {
        accessories.add(accessory);
    }

    // Удаление цветка
    public void removeFlower(Flower flower) {
        flowers.remove(flower);
    }

    // Расчет общей стоимости букета
    public double calculateTotalPrice() {
        double flowersPrice = flowers.stream().mapToDouble(Flower::getPrice).sum();
        double accessoriesPrice = accessories.stream().mapToDouble(Accessory::getPrice).sum();
        return flowersPrice + accessoriesPrice;
    }

    // Сортировка цветов по свежести (от самых свежих к увядающим)
    public void sortFlowersByFreshness() {
        Collections.sort(flowers, Comparator.comparingInt(Flower::getFreshnessLevel).reversed());
    }

    // Поиск цветов по диапазону длины стебля
    public List<Flower> findFlowersByStemLength(double minLength, double maxLength) {
        List<Flower> result = new ArrayList<>();
        for (Flower flower : flowers) {
            if (flower.getStemLength() >= minLength && flower.getStemLength() <= maxLength) {
                result.add(flower);
            }
        }
        return result;
    }

    // Вывод информации о букете
    public void printBouquetInfo() {
        System.out.println("\n=====================================");
        System.out.println("Букет: \"" + name + "\"");
        System.out.println("=====================================");

        System.out.println("\nЦветы в букете:");
        if (flowers.isEmpty()) {
            System.out.println("  Нет цветов");
        } else {
            for (int i = 0; i < flowers.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + flowers.get(i));
            }
        }

        System.out.println("\nАксессуары:");
        if (accessories.isEmpty()) {
            System.out.println("  Нет аксессуаров");
        } else {
            for (int i = 0; i < accessories.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + accessories.get(i));
            }
        }

        System.out.println("\nОбщая стоимость букета: " + String.format("%.2f", calculateTotalPrice()) + " руб.");
        System.out.println("=====================================\n");
    }

    public List<Flower> getFlowers() { return flowers; }
    public List<Accessory> getAccessories() { return accessories; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}