package app;

import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Главный класс JavaFX приложения "Калькулятор строительных материалов".
 * Является точкой входа в приложение и отвечает за создание главного окна.
 *
 * @author Фролов Павел
 * @version 1.0
 * @see CalculatorWindow
 * @see AboutWindow
 */
public class MainApp extends Application {

    /**
     * Инициализирует главное окно приложения.
     * Создаёт сцену калькулятора и отображает её на экране.
     *
     * @param primaryStage главное окно приложения
     */
    @Override
    public void start(Stage primaryStage) {
        CalculatorWindow calculator = new CalculatorWindow();
        primaryStage.setTitle("Калькулятор строительных материалов");
        primaryStage.setScene(calculator.createScene(primaryStage));
        primaryStage.show();
    }

    /**
     * Точка входа в приложение.
     * Запускает JavaFX цикл.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        launch(args);
    }
}