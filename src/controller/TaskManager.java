package controller;

import dao.TaskDAO;
import java.sql.SQLException;
import java.util.List;
import model.Task;

public class TaskManager {
    private TaskDAO taskDAO;

    public TaskManager() throws SQLException {
        this.taskDAO = new TaskDAO();
    }
  
    // Ajouter une nouvelle tâche
    public void addTask(String description) {
        Task task = new Task(description);
        try {
            taskDAO.insertTask(task);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Récupérer toutes les tâches
    public List<Task> getTasks() {
        try {
            return taskDAO.getAllTasks();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Marquer une tâche comme faite/non faite
    public void toggleTaskDone(Task task) {
        task.SetIsDone(!task.GetDoneOrNot());
        try {
            taskDAO.updateTask(task);// xxxxxxxxxxxxxxxxxxxxxxxx
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Supprimer toutes les tâches complétées
    public void removeCompletedTasks() {
        try {
            taskDAO.deleteCompletedTasks();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // Supprimer une tâche
    public void removeTask(int taskId) {
        try {
            taskDAO.deleteTask(taskId);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
