// Интерфейс для описания основных свойств цветка
public interface Plant {
    String getName();
    double getPrice();
    int getFreshnessLevel(); // 1-10, где 10 - максимальная свежесть
    double getStemLength(); // длина стебля в сантиметрах
}
