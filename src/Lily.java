// Конкретный класс лилии
public class Lily extends Flower {
    private String fragrance; // аромат: сильный, слабый, отсутствует

    public Lily(String name, double price, int freshnessLevel, double stemLength, String color, String fragrance) {
        super(name, price, freshnessLevel, stemLength, color);
        this.fragrance = fragrance;
    }

    @id86240433 (@Override)
    public String getFlowerType() {
        return "Лилия";
    }

    public String getFragrance() { return fragrance; }
    public void setFragrance(String fragrance) { this.fragrance = fragrance; }

    @id86240433 (@Override)
    public String toString() {
        return super.toString() + String.format(", Аромат: %s", fragrance);
    }
}