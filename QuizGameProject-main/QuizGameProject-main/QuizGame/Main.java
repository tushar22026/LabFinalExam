import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;

import java.util.Optional;

public class Main extends Application {

    private static String playerName = "";

    @Override
    public void start(Stage primaryStage) throws Exception {
        // আইডি ইনপুটের জন্য ডায়ালগ
        TextInputDialog idDialog = new TextInputDialog();
        idDialog.setTitle("আইডি দিন");
        idDialog.setHeaderText("আপনার আইডি লিখুন");
        idDialog.setContentText("আইডি:");

        Optional<String> result = idDialog.showAndWait();
        result.ifPresent(id -> playerName = id.trim());

        if (playerName.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "আপনার আইডি না দিলে কুইজ শুরু হবে না!", ButtonType.OK);
            alert.showAndWait();
            Platform.exit();
            return;
        }

        // FXML লোড করে Scene তৈরি
        FXMLLoader loader = new FXMLLoader(getClass().getResource("quiz.fxml"));
        Scene scene = new Scene(loader.load());

        // Controller এ নাম (আইডি) পাঠানো
        QuizController controller = loader.getController();
        controller.setPlayerName(playerName);

        primaryStage.setTitle("বাংলা ব্যাকরণ কুইজ");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
