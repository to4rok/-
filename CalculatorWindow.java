package app;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * Главное окно калькулятора строительных материалов.
 * Содержит форму для ввода параметров материала, выбор типа (натуральный/искусственный)
 * и вывод результата расчёта стоимости.
 *
 * @author Фролов Павел
 * @version 1.0
 * @see BuildingMaterial
 * @see NaturalStone
 * @see ArtificialStone
 */
public class CalculatorWindow {

    /** Поле ввода названия материала. */
    private TextField nameField;

    /** Поле ввода цены за единицу. */
    private TextField priceField;

    /** Поле ввода количества. */
    private TextField quantityField;

    /** Выпадающий список для выбора типа материала. */
    private ComboBox<String> typeCombo;

    /** Поле ввода породы камня (для натурального). */
    private TextField rockTypeField;

    /** Поле ввода веса единицы (для натурального). */
    private TextField weightField;

    /** Поле ввода месторождения (для натурального). */
    private TextField originField;

    /** Поле ввода типа искусственного камня. */
    private TextField stoneTypeField;

    /** Поле ввода производителя (для искусственного). */
    private TextField manufacturerField;

    /** Чекбокс наличия сертификата (для искусственного). */
    private CheckBox certificateCheckBox;

    /** Текстовая область для вывода результата расчёта. */
    private TextArea resultArea;

    /**
     * Создаёт и настраивает главное окно калькулятора.
     *
     * @param stage главное окно приложения
     * @return объект Scene с интерфейсом калькулятора
     */
    public Scene createScene(Stage stage) {
        MenuBar menuBar = createMenuBar(stage);

        Text titleLabel = new Text("Калькулятор строительных материалов");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Label labelName = new Label("Название:");
        nameField = new TextField();
        nameField.setPromptText("Например: Мрамор");

        Label labelPrice = new Label("Цена за ед. (руб.):");
        priceField = new TextField();
        priceField.setPromptText("Например: 1500");

        Label labelQuantity = new Label("Количество:");
        quantityField = new TextField();
        quantityField.setPromptText("Например: 100");

        Label labelType = new Label("Тип материала:");
        typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll("Натуральный камень", "Искусственный камень");
        typeCombo.setValue("Натуральный камень");

        Label labelRock = new Label("Порода:");
        rockTypeField = new TextField();
        rockTypeField.setPromptText("Например: Мрамор");

        Label labelWeight = new Label("Вес ед. (кг):");
        weightField = new TextField();
        weightField.setPromptText("Например: 50");

        Label labelOrigin = new Label("Месторождение:");
        originField = new TextField();
        originField.setPromptText("Например: Карелия");

        Label labelStoneType = new Label("Тип:");
        stoneTypeField = new TextField();
        stoneTypeField.setPromptText("Например: Керамогранит");

        Label labelManufacturer = new Label("Производитель:");
        manufacturerField = new TextField();
        manufacturerField.setPromptText("Например: Kerama Marazzi");

        certificateCheckBox = new CheckBox("Есть сертификат");

        Button calculateButton = new Button("Рассчитать");
        calculateButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-padding: 8 20;");

        Label labelResult = new Label("Результат:");
        resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setPrefRowCount(6);
        resultArea.setStyle("-fx-font-family: 'Courier New'; -fx-font-size: 12;");

        GridPane grid = new GridPane();
        grid.setVgap(10);
        grid.setHgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);

        grid.add(labelName, 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(labelPrice, 0, 1);
        grid.add(priceField, 1, 1);
        grid.add(labelQuantity, 0, 2);
        grid.add(quantityField, 1, 2);
        grid.add(labelType, 0, 3);
        grid.add(typeCombo, 1, 3);
        grid.add(labelRock, 0, 4);
        grid.add(rockTypeField, 1, 4);
        grid.add(labelWeight, 0, 5);
        grid.add(weightField, 1, 5);
        grid.add(labelOrigin, 0, 6);
        grid.add(originField, 1, 6);
        grid.add(labelStoneType, 0, 7);
        grid.add(stoneTypeField, 1, 7);
        grid.add(labelManufacturer, 0, 8);
        grid.add(manufacturerField, 1, 8);
        grid.add(certificateCheckBox, 1, 9);
        grid.add(calculateButton, 0, 10, 2, 1);
        grid.add(labelResult, 0, 11);
        grid.add(resultArea, 1, 11);

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);
        root.getChildren().addAll(menuBar, titleLabel, grid);

        calculateButton.setOnAction(e -> calculate());

        return new Scene(root, 600, 700);
    }

    /**
     * Создаёт верхнее меню приложения.
     * Содержит пункты "Файл" (Новый расчёт, Выход) и "Справка" (О программе).
     *
     * @param stage главное окно для обработки выхода
     * @return объект MenuBar
     */
    private MenuBar createMenuBar(Stage stage) {
        MenuBar menuBar = new MenuBar();

        Menu fileMenu = new Menu("Файл");
        MenuItem newItem = new MenuItem("Новый расчёт");
        newItem.setOnAction(e -> clearForm());
        MenuItem exitItem = new MenuItem("Выход");
        exitItem.setOnAction(e -> stage.close());
        fileMenu.getItems().addAll(newItem, new SeparatorMenuItem(), exitItem);

        Menu helpMenu = new Menu("Справка");
        MenuItem aboutItem = new MenuItem("О программе");
        aboutItem.setOnAction(e -> showAboutDialog());
        helpMenu.getItems().add(aboutItem);

        menuBar.getMenus().addAll(fileMenu, helpMenu);
        return menuBar;
    }

    /**
     * Выполняет расчёт стоимости материала по введённым данным.
     * Создаёт объект нужного типа и выводит результат.
     */
    private void calculate() {
        try {
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            int quantity = Integer.parseInt(quantityField.getText());
            String type = typeCombo.getValue();

            BuildingMaterial material;

            if (type.equals("Натуральный камень")) {
                material = new NaturalStone(name, price, quantity,
                        rockTypeField.getText(),
                        Double.parseDouble(weightField.getText()),
                        originField.getText());
            } else {
                material = new ArtificialStone(name, price, quantity,
                        stoneTypeField.getText(),
                        manufacturerField.getText(),
                        certificateCheckBox.isSelected());
            }

            resultArea.setText(material.toString());

        } catch (NumberFormatException e) {
            showAlert("Ошибка ввода", "Введите корректные числа!");
        } catch (Exception e) {
            showAlert("Ошибка", "Произошла ошибка: " + e.getMessage());
        }
    }

    /**
     * Очищает все поля формы и результат расчёта.
     */
    private void clearForm() {
        nameField.clear();
        priceField.clear();
        quantityField.clear();
        rockTypeField.clear();
        weightField.clear();
        originField.clear();
        stoneTypeField.clear();
        manufacturerField.clear();
        certificateCheckBox.setSelected(false);
        resultArea.clear();
    }

    /**
     * Показывает диалоговое окно "О программе".
     */
    private void showAboutDialog() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("О программе");
        alert.setHeaderText("Калькулятор строительных материалов");
        alert.setContentText("Версия: 1.0\n\n" +
                "Приложение для расчёта стоимости\n" +
                "натуральных и искусственных камней.\n\n" +
                "Разработчик: Фролов Павел\n" +
                "Год: 2026");
        alert.showAndWait();
    }

    /**
     * Показывает диалоговое окно с сообщением.
     *
     * @param title   заголовок окна
     * @param message текст сообщения
     */
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}