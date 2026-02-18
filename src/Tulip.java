// Конкретный класс тюльпана
public class Tulip extends Flower {
    private boolean isDouble; // махровый тюльпан или нет

    public Tulip(String name, double price, int freshnessLevel, double stemLength, String color, boolean isDouble) {
        super(name, price, freshnessLevel, stemLength, color);
        this.isDouble = isDouble;
    }

    @id86240433 (@Override)
    public String getFlowerType() {
        return "Тюльпан";
    }

    public boolean isDouble() { return isDouble; }
    public void setDouble(boolean isDouble) { this.isDouble = isDouble; }

    @id86240433 (@Override)
    public String toString() {
        return super.toString() + String.format(", Махровый: %s", isDouble ? "да" : "нет");
    }
}