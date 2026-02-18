import java.util.Objects;

// Класс для аксессуаров (упаковка, ленты и т.д.)
public class Accessory {
    private String name;
    private double price;
    private String material;

    public Accessory(String name, double price, String material) {
        this.name = name;
        this.price = price;
        this.material = material;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    @id86240433 (@Override)
    public String toString() {
        return String.format("Аксессуар: %s, Цена: %.2f руб., Материал: %s", name, price, material);
    }

    @id86240433 (@Override)
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Accessory accessory = (Accessory) obj;
        return Double.compare(accessory.price, price) == 0 &&
                name.equals(accessory.name) &&
                material.equals(accessory.material);
    }

    @id86240433 (@Override)
    public int hashCode() {
        return Objects.hash(name, price, material);
    }
}
