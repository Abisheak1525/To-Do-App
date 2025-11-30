import java.sql.*;
import java.util.Scanner;

public class TodoApp {

    // Add Task
    public static void addTask(String desc) {
        try (Connection con = DBConnection.getConnection()) {
            String q = "INSERT INTO tasks(description) VALUES(?)";
            PreparedStatement pst = con.prepareStatement(q);
            pst.setString(1, desc);
            pst.executeUpdate();
            System.out.println("Task Added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Tasks
    public static void viewTasks() {
        try (Connection con = DBConnection.getConnection()) {
            String q = "SELECT * FROM tasks";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(q);

            System.out.println("\n--- TO-DO LIST ---");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ". " +
                        rs.getString("description") +
                        " | Completed: " + rs.getBoolean("completed"));
            }
            System.out.println("------------------\n");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Complete Task
    public static void completeTask(int id) {
        try (Connection con = DBConnection.getConnection()) {
            String q = "UPDATE tasks SET completed = TRUE WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(q);
            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("Task Marked Completed!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Task
    public static void deleteTask(int id) {
        try (Connection con = DBConnection.getConnection()) {
            String q = "DELETE FROM tasks WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(q);
            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("Task Deleted!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // MAIN MENU
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task: ");
                    String desc = sc.nextLine();
                    addTask(desc);
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    System.out.print("Enter task ID to complete: ");
                    int id1 = sc.nextInt();
                    completeTask(id1);
                    break;

                case 4:
                    System.out.print("Enter task ID to delete: ");
                    int id2 = sc.nextInt();
                    deleteTask(id2);
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
