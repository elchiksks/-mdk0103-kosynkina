// Конкретный класс розы
public class Rose extends Flower {
    private boolean hasThorns;

    public Rose(String name, double price, int freshnessLevel, double stemLength, String color, boolean hasThorns) {
        super(name, price, freshnessLevel, stemLength, color);
        this.hasThorns = hasThorns;
    }

    @id86240433 (@Override)
    public String getFlowerType() {
        return "Роза";
    }

    public boolean isHasThorns() { return hasThorns; }
    public void setHasThorns(boolean hasThorns) { this.hasThorns = hasThorns; }

    @id86240433 (@Override)
    public String toString() {
        return super.toString() + String.format(", Шипы: %s", hasThorns ? "есть" : "нет");
    }
}
