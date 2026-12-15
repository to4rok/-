package app;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * Окно "О программе".
 * Отображает информацию о приложении, версии, разработчике и годе создания.
 *
 * @author Фролов Павел
 * @version 1.0
 */
public class AboutWindow {

    /**
     * Создаёт и показывает модальное окно "О программе".
     * Содержит название приложения, версию, описание и данные об авторе.
     *
     * @param owner главное окно приложения, относительно которого позиционируется окно
     */
    public void show(Stage owner) {
        Stage aboutStage = new Stage();
        aboutStage.setTitle("О программе");
        aboutStage.initOwner(owner);

        Text titleLabel = new Text("Калькулятор строительных материалов");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        Text versionLabel = new Text("Версия: 1.0");
        versionLabel.setFont(Font.font("Arial", 14));

        Text descriptionLabel = new Text(
                "Приложение для расчёта стоимости\n" +
                        "натуральных и искусственных камней.\n" +
                        "Поддерживает наценку за доставку\n" +
                        "натуральных материалов и скидку\n" +
                        "за сертификат качества.");
        descriptionLabel.setFont(Font.font("Arial", 12));

        Text authorLabel = new Text("Разработчик: Фролов Павел");
        authorLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        Text yearLabel = new Text("Год: 2026");
        yearLabel.setFont(Font.font("Arial", 12));

        Button closeButton = new Button("Закрыть");
        closeButton.setOnAction(e -> aboutStage.close());

        VBox root = new VBox(15);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(
                titleLabel,
                versionLabel,
                descriptionLabel,
                authorLabel,
                yearLabel,
                closeButton
        );

        Scene scene = new Scene(root, 350, 300);
        aboutStage.setScene(scene);
        aboutStage.showAndWait();
    }
}