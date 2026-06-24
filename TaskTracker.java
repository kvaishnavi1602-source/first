import java.util.ArrayList;
import java.util.Scanner;

public class TaskTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();
        boolean running = true;

        System.out.println("=================================");
        System.out.println("  Welcome to CLI Task Tracker!   ");
        System.out.println("=================================");

        while (running) {
            System.out.println("\nOptions: [1] Add Task  [2] View Tasks  [3] Complete Task  [4] Exit");
            System.out.print("Choose an option: ");
            
            if (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a valid number.");
                scanner.next(); // Clear the invalid input
                continue;
            }
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1:
                    System.out.print("Enter task description: ");
                    String newTask = scanner.nextLine();
                    tasks.add(newTask);
                    System.out.println("✅ Task added successfully!");
                    break;
                case 2:
                    System.out.println("\n--- Your Active Tasks ---");
                    if (tasks.isEmpty()) {
                        System.out.println("You have no tasks! Enjoy your day.");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter task number to complete: ");
                    if (scanner.hasNextInt()) {
                        int taskNum = scanner.nextInt();
                        if (taskNum > 0 && taskNum <= tasks.size()) {
                            String completed = tasks.remove(taskNum - 1);
                            System.out.println("🎉 Completed: " + completed);
                        } else {
                            System.out.println("Error: Invalid task number.");
                        }
                    } else {
                        System.out.println("Error: Please enter a number.");
                        scanner.next();
                    }
                    break;
                case 4:
                    running = false;
                    System.out.println("Goodbye! Keep up the great work.");
                    break;
                default:
                    System.out.println("Error: Invalid option. Please choose 1-4.");
            }
        }
        scanner.close();
    }
}