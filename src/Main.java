import controller.TaskManager;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import model.Task;
// pour compiler le projet
/*javac -cp "lib/postgresql-42.7.6.jar" -d bin src\dao\*.java src\model\*.java src\controller\*.java src\Main.java
*/
// Pour exécuter le projet
/*java -cp "bin;lib\postgresql-42.7.6.jar" Main
 */
public class Main {
    public static void main(String[] args) {
        try {
            TaskManager taskManager = new TaskManager();
            Scanner scanner = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\n=== TO-DO LIST ===");
                System.out.println("1. Afficher les tâches");
                System.out.println("2. Ajouter une tâche");
                System.out.println("3. Cocher une tâche");
                System.out.println("4. Supprimer les tâches complétées");
                System.out.println("0. Quitter");
                System.out.print("Choix : ");
                choice = scanner.nextInt();
                scanner.nextLine(); // vider le buffer

                switch (choice) {
                    case 1:
                        List<Task> tasks = taskManager.getTasks();
                        if (tasks != null && !tasks.isEmpty()) {
                            System.out.println("\nListe des tâches :");
                            for (Task task : tasks) {
                                System.out.printf("[%s] %d - %s\n", task.GetDoneOrNot() ? "X" : " ", task.GetId(), task.GetDescription());
                            }
                        } else {
                            System.out.println("Aucune tâche enregistrée.");
                        }
                        break;

                    case 2:
                        System.out.print("Entrez la description de la tâche : ");
                        String desc = scanner.nextLine();
                        taskManager.addTask(desc);
                        break;

                    case 3:
                        System.out.print("Entrez l'ID de la tâche à cocher/décocher : ");
                        int id = scanner.nextInt();
                        List<Task> taskList = taskManager.getTasks();
                        for (Task t : taskList) {
                            if (t.GetId() == id) {
                                taskManager.toggleTaskDone(t);
                                break;
                            }
                        }
                        break;

                    case 4:
                        taskManager.removeCompletedTasks();
                        System.out.println("Tâches complétées supprimées.");
                        break;

                    case 0:
                        System.out.println("Fermeture de l'application...");
                        break;

                    default:
                        System.out.println("Option invalide !");
                }

            } while (choice != 0);

            scanner.close();
        } catch (SQLException e) {
            System.err.println("Erreur de connexion à la base de données : " + e.getMessage());
        }
    }
}
