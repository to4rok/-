package app;

/**
 * Класс натурального камня.
 * Наследует BuildingMaterial и добавляет данные о породе камня,
 * весе одной единицы и месторождении.
 *
 * @author Фролов Павел
 * @version 1.0
 * @see BuildingMaterial
 */
public class NaturalStone extends BuildingMaterial {

    /** Порода камня (например, "Мрамор", "Гранит", "Известняк"). */
    private String rockType;

    /** Вес одной единицы камня в килограммах. */
    private double weightPerUnit;

    /** Месторождение, откуда добыт камень. */
    private String origin;

    /**
     * Конструктор по умолчанию.
     * Создаёт натуральный камень с пустыми значениями полей.
     */
    public NaturalStone() {
        super();
        rockType = "Не указано";
        weightPerUnit = 0;
        origin = "Не указано";
    }

    /**
     * Параметризованный конструктор для создания натурального камня.
     *
     * @param name         название материала
     * @param pricePerUnit цена за единицу
     * @param quantity     количество
     * @param rockType     порода камня
     * @param weightPerUnit вес одной единицы в кг
     * @param origin       месторождение
     */
    public NaturalStone(String name, double pricePerUnit, int quantity,
                        String rockType, double weightPerUnit, String origin) {
        super(name, pricePerUnit, quantity);
        this.rockType = rockType;
        this.weightPerUnit = weightPerUnit;
        this.origin = origin;
    }

    /**
     * Вычисляет общую стоимость натурального камня.
     * К базовой стоимости добавляется наценка 5% за доставку натурального материала.
     *
     * @return итоговая стоимость с учётом доставки
     */
    @Override
    public double calculateTotal() {
        double base = super.calculateTotal();
        return base + (base * 0.05);
    }

    /**
     * Возвращает строковое представление натурального камня.
     *
     * @return строка с описанием всех полей
     */
    @Override
    public String toString() {
        return String.format("[НАТУРАЛЬНЫЙ] %s | Порода: %s | Вес ед.: %.1f кг | Месторождение: %s | Итого: %.2f руб.",
                super.toString(), rockType, weightPerUnit, origin, calculateTotal());
    }

    /**
     * Возвращает породу камня.
     *
     * @return название породы
     */
    public String getRockType() { return rockType; }

    /**
     * Устанавливает породу камня.
     *
     * @param rockType новая порода
     */
    public void setRockType(String rockType) { this.rockType = rockType; }

    /**
     * Возвращает вес одной единицы камня.
     *
     * @return вес в килограммах
     */
    public double getWeightPerUnit() { return weightPerUnit; }

    /**
     * Устанавливает вес одной единицы камня.
     *
     * @param weightPerUnit новый вес в кг
     */
    public void setWeightPerUnit(double weightPerUnit) { this.weightPerUnit = weightPerUnit; }

    /**
     * Возвращает месторождение камня.
     *
     * @return название месторождения
     */
    public String getOrigin() { return origin; }

    /**
     * Устанавливает месторождение камня.
     *
     * @param origin новое месторождение
     */
    public void setOrigin(String origin) { this.origin = origin; }
}