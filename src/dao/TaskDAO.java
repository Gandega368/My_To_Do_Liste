package dao;

/*import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
*/
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Task; 

public class TaskDAO {
    private final Connection connection;

    public TaskDAO() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/todolistdb";
        String user = "postgres"; 
        String password = "Rooster9797#"; 
        connection = DriverManager.getConnection(url, user, password);
    }
    // Ajouter une tâche
    public void insertTask(Task task) throws SQLException{
        String sql = "INSERT INTO tasks (description, is_done) VALUES (?, ?)";// description=nom exact d'une colonne de la base de données
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
           stmt.setString(1, task.GetDescription());
           stmt.setBoolean(2, task.GetDoneOrNot());
           stmt.executeUpdate();
        } 
    }
    //Récupérer toutes les tâches
    public List<Task> getAllTasks() throws SQLException{
        List<Task> tasks= new ArrayList<>();
        String sql = "SELECT * FROM tasks ORDER BY id";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Task task = new Task("Default description");
                task.SetId(rs.getInt("id"));
                task.SetDescription(rs.getString("description"));
                task.SetIsDone(rs.getBoolean("is_done"));
                tasks.add(task);
            }
        }
        return tasks;
    }
     // Mettre à jour une tâche (marquer comme faite ou changer description)
    public void updateTask(Task task) throws SQLException {
        String sql = "UPDATE tasks SET description = ?, is_done = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, task.GetDescription());
            stmt.setBoolean(2, task.GetDoneOrNot());
            stmt.setInt(3, task.GetId());
            stmt.executeUpdate();
        }
    }
    // 📌 Supprimer toutes les tâches terminées
    public void deleteCompletedTasks() throws SQLException {
        String sql = "DELETE FROM tasks WHERE is_done = TRUE";
        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }
    // Supprimer une tâche
    public void deleteTask(int taskId) throws SQLException{
        String sql = "DELETE FROM tasks WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, taskId);
            stmt.executeUpdate();
        }

    }
}
