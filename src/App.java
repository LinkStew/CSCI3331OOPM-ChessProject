import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private ChessController control;
    private Display display;

    @Override
    public void start(Stage stage) {
        this.control = new ChessController();
        this.display = new Display(this.control);

        Scene scene = new Scene(this.display.getBorderPane(), 672, 711);

        stage.setTitle("Chess");
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }

    public static void main(String[] args) throws Exception {
        launch(args);
    }
}
