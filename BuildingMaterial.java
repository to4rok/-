package app;

/**
 * Базовый класс строительного материала.
 * Хранит общие данные для всех типов материалов: название, цену за единицу
 * и необходимое количество. Используется как родительский класс для
 * NaturalStone и ArtificialStone.
 *
 * @author Фролов Павел
 * @version 1.0
 * @see NaturalStone
 * @see ArtificialStone
 */
public class BuildingMaterial {

    /** Название материала (например, "Мрамор", "Кирпич"). */
    protected String name;

    /** Цена за одну единицу материала в рублях. */
    protected double pricePerUnit;

    /** Необходимое количество единиц материала. */
    protected int quantity;

    /**
     * Конструктор по умолчанию.
     * Создаёт материал с пустыми значениями полей.
     */
    public BuildingMaterial() {
        name = "Не указано";
        pricePerUnit = 0;
        quantity = 0;
    }

    /**
     * Параметризованный конструктор для создания материала с заполненными полями.
     *
     * @param name        название материала
     * @param pricePerUnit цена за единицу в рублях
     * @param quantity    необходимое количество
     */
    public BuildingMaterial(String name, double pricePerUnit, int quantity) {
        this.name = name;
        this.pricePerUnit = pricePerUnit;
        this.quantity = quantity;
    }

    /**
     * Вычисляет общую стоимость материала.
     * Формула: цена за единицу умножить на количество.
     * Переопределяется в дочерних классах для учёта дополнительных условий.
     *
     * @return общая стоимость в рублях
     */
    public double calculateTotal() {
        return pricePerUnit * quantity;
    }

    /**
     * Возвращает строковое представление материала со всеми основными полями.
     *
     * @return строка с описанием материала и итоговой стоимостью
     */
    @Override
    public String toString() {
        return String.format("%s | Цена: %.2f руб./ед. | Кол-во: %d | Итого: %.2f руб.",
                name, pricePerUnit, quantity, calculateTotal());
    }

    /**
     * Возвращает название материала.
     *
     * @return название
     */
    public String getName() { return name; }

    /**
     * Устанавливает название материала.
     *
     * @param name новое название
     */
    public void setName(String name) { this.name = name; }

    /**
     * Возвращает цену за единицу материала.
     *
     * @return цена в рублях
     */
    public double getPricePerUnit() { return pricePerUnit; }

    /**
     * Устанавливает цену за единицу материала.
     *
     * @param pricePerUnit новая цена в рублях
     */
    public void setPricePerUnit(double pricePerUnit) { this.pricePerUnit = pricePerUnit; }

    /**
     * Возвращает необходимое количество материала.
     *
     * @return количество единиц
     */
    public int getQuantity() { return quantity; }

    /**
     * Устанавливает необходимое количество материала.
     *
     * @param quantity новое количество
     */
    public void setQuantity(int quantity) { this.quantity = quantity; }
}