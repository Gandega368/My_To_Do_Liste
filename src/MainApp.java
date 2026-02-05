import controller.TaskManager;
import javafx.application.Application;
import javafx.scene.Scene;
//import java.lang.classfile.Label;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import model.Task;

//import java.lang.classfile.Label;
import javafx.scene.control.Label;
import java.sql.SQLException;
import java.util.List;

//Pour compiler l'application:
/*  javac --module-path "C:\Program Files\javafx-sdk-21\javafx-sdk-21.0.7\lib" --add-modules javafx.controls -cp "lib/postgresql-42.7.6.jar" -d out src\MainApp.java src\controller\TaskManager.java src\dao\TaskDAO.java src\model\Task.java */

public class MainApp extends Application {

    private TaskManager taskManager;
    private Label taskDisplay = new Label();

    @Override
    public void start(Stage stage) {
        try {
            taskManager = new TaskManager();
        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }

        TextField taskInput = new TextField();
        taskInput.setPromptText("Nouvelle tâche");

        TextField deleteInput = new TextField();
        deleteInput.setPromptText("Id de la tâche à supprimer");

        Button addButton = new Button("Ajouter");
        Button showButton = new Button("Afficher les tâches");
        Button deleteButton = new Button("Supprimer");

        addButton.setOnAction(e -> {
            String description = taskInput.getText().trim();
            if (!description.isEmpty()) {
                taskManager.addTask(description);
                taskInput.clear();
            }
        });

        deleteButton.setOnAction(e -> {
            String idText = deleteInput.getText().trim();
            if (!idText.isEmpty()) {
                int id = Integer.parseInt(idText);
                taskManager.removeTask(id);
                deleteInput.clear();
            }
        });

        showButton.setOnAction(e -> {
            List<Task> tasks = taskManager.getTasks();
            if (tasks != null) {
                StringBuilder sb = new StringBuilder();
                for (Task task : tasks) {
                    sb.append("[").append(task.GetDoneOrNot() ? "X" : " ").append("] ");
                    sb.append(task.GetId()).append(" - ").append(task.GetDescription()).append("\n");
                }
                taskDisplay.setText(sb.toString());
            } else {
                taskDisplay.setText("Erreur lors de la récupération des tâches.");
            }
        });
        HBox buttonRow = new HBox(25, taskInput, addButton);
        buttonRow.setAlignment(Pos.CENTER); // Centrage horizontal

        HBox buttonRow2 = new HBox(10, deleteInput, deleteButton, taskDisplay);
        buttonRow2.setAlignment(Pos.CENTER); // Centrage vertical

        VBox layout = new VBox(10, buttonRow, buttonRow2, showButton, taskDisplay);
        layout.setAlignment(Pos.CENTER); // Centrage vertical

        Scene scene = new Scene(layout, 400, 300);

        stage.setScene(scene);
        stage.setTitle("ToDo Liste - JavaFX + BD");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
