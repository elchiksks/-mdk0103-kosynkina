import java.util.Objects;

// Абстрактный класс Flower, реализующий базовую функциональность цветка
public abstract class Flower implements Plant {
    private String name;
    private double price;
    private int freshnessLevel;
    private double stemLength;
    private String color;

    public Flower(String name, double price, int freshnessLevel, double stemLength, String color) {
        this.name = name;
        this.price = price;
        setFreshnessLevel(freshnessLevel);
        this.stemLength = stemLength;
        this.color = color;
    }

    // Абстрактный метод, который должны реализовать конкретные цветы
    public abstract String getFlowerType();

    // Getters и Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getFreshnessLevel() { return freshnessLevel; }
    public void setFreshnessLevel(int freshnessLevel) {
        if (freshnessLevel >= 1 && freshnessLevel <= 10) {
            this.freshnessLevel = freshnessLevel;
        } else {
            throw new IllegalArgumentException("Уровень свежести должен быть от 1 до 10");
        }
    }

    public double getStemLength() { return stemLength; }
    public void setStemLength(double stemLength) { this.stemLength = stemLength; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    @id86240433 (@Override)
    public String toString() {
        return String.format("%s: %s, Цена: %.2f руб., Свежесть: %d/10, Длина стебля: %.1f см, Цвет: %s",
                getFlowerType(), name, price, freshnessLevel, stemLength, color);
    }

    @id86240433 (@Override)
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Flower flower = (Flower) obj;
        return Double.compare(flower.price, price) == 0 &&
                freshnessLevel == flower.freshnessLevel &&
                Double.compare(flower.stemLength, stemLength) == 0 &&
                name.equals(flower.name) &&
                color.equals(flower.color);
    }

    @id86240433 (@Override)
    public int hashCode() {
        return Objects.hash(name, price, freshnessLevel, stemLength, color);
    }
}