package app;

/**
 * Класс искусственного камня.
 * Наследует BuildingMaterial и добавляет данные о типе искусственного камня,
 * производителе и наличии сертификата качества.
 *
 * @author Фролов Павел
 * @version 1.0
 * @see BuildingMaterial
 */
public class ArtificialStone extends BuildingMaterial {

    /** Тип искусственного камня (например, "Керамогранит", "Агломерат"). */
    private String stoneType;

    /** Название производителя. */
    private String manufacturer;

    /** Наличие сертификата качества. Даёт скидку 3% на партию. */
    private boolean hasCertificate;

    /**
     * Конструктор по умолчанию.
     * Создаёт искусственный камень с пустыми значениями полей.
     */
    public ArtificialStone() {
        super();
        stoneType = "Не указано";
        manufacturer = "Не указано";
        hasCertificate = false;
    }

    /**
     * Параметризованный конструктор для создания искусственного камня.
     *
     * @param name         название материала
     * @param pricePerUnit цена за единицу
     * @param quantity     количество
     * @param stoneType    тип искусственного камня
     * @param manufacturer производитель
     * @param hasCertificate наличие сертификата качества
     */
    public ArtificialStone(String name, double pricePerUnit, int quantity,
                           String stoneType, String manufacturer, boolean hasCertificate) {
        super(name, pricePerUnit, quantity);
        this.stoneType = stoneType;
        this.manufacturer = manufacturer;
        this.hasCertificate = hasCertificate;
    }

    /**
     * Вычисляет общую стоимость искусственного камня.
     * При наличии сертификата качества применяется скидка 3%.
     *
     * @return итоговая стоимость с учётом скидки
     */
    @Override
    public double calculateTotal() {
        double base = super.calculateTotal();
        if (hasCertificate) {
            base = base - (base * 0.03);
        }
        return base;
    }

    /**
     * Возвращает строковое представление искусственного камня.
     *
     * @return строка с описанием всех полей
     */
    @Override
    public String toString() {
        return String.format("[ИСКУССТВЕННЫЙ] %s | Тип: %s | Производитель: %s | Сертификат: %s | Итого: %.2f руб.",
                super.toString(), stoneType, manufacturer,
                hasCertificate ? "Есть (-3%)" : "Нет", calculateTotal());
    }

    /**
     * Возвращает тип искусственного камня.
     *
     * @return название типа
     */
    public String getStoneType() { return stoneType; }

    /**
     * Устанавливает тип искусственного камня.
     *
     * @param stoneType новый тип
     */
    public void setStoneType(String stoneType) { this.stoneType = stoneType; }

    /**
     * Возвращает производителя камня.
     *
     * @return название производителя
     */
    public String getManufacturer() { return manufacturer; }

    /**
     * Устанавливает производителя камня.
     *
     * @param manufacturer новый производитель
     */
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    /**
     * Возвращает признак наличия сертификата качества.
     *
     * @return true, если сертификат есть
     */
    public boolean isHasCertificate() { return hasCertificate; }

    /**
     * Устанавливает признак наличия сертификата качества.
     *
     * @param hasCertificate true при наличии сертификата
     */
    public void setHasCertificate(boolean hasCertificate) { this.hasCertificate = hasCertificate; }
}