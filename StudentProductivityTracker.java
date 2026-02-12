import java.util.ArrayList;
import java.util.Scanner;

// Task class to store each study task
class Task {
    private String taskName;
    private boolean isCompleted;

    // Constructor
    public Task(String taskName) {
        this.taskName = taskName;
        this.isCompleted = false;
    }

    // Mark task as completed
    public void markCompleted() {
        this.isCompleted = true;
    }

    // Get task status
    public boolean isCompleted() {
        return isCompleted;
    }

    // Get task name
    public String getTaskName() {
        return taskName;
    }
}

public class StudentProductivityTracker {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();
        double totalStudyHours = 0.0;
        int choice;

        do {
            System.out.println("\n========== Student Productivity Tracker ==========");
            System.out.println("1. Add Study Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Add Study Hours");
            System.out.println("5. View Total Study Hours");
            System.out.println("6. View Productivity Summary");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // consume leftover newline

            switch (choice) {

                case 1:
                    System.out.print("Enter task name: ");
                    String taskName = scanner.nextLine();
                    tasks.add(new Task(taskName));
                    System.out.println("Task added successfully!");
                    break;

                case 2:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        System.out.println("\nYour Tasks:");
                        for (int i = 0; i < tasks.size(); i++) {
                            Task task = tasks.get(i);
                            String status = task.isCompleted() ? "Completed" : "Pending";
                            System.out.println((i + 1) + ". " + task.getTaskName() + " - " + status);
                        }
                    }
                    break;

                case 3:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available to mark.");
                    } else {
                        System.out.print("Enter task number to mark as completed: ");
                        int taskNumber = scanner.nextInt();

                        if (taskNumber > 0 && taskNumber <= tasks.size()) {
                            tasks.get(taskNumber - 1).markCompleted();
                            System.out.println("Task marked as completed!");
                        } else {
                            System.out.println("Invalid task number.");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter study hours to add: ");
                    double hours = scanner.nextDouble();

                    if (hours > 0) {
                        totalStudyHours += hours;
                        System.out.println("Study hours added successfully!");
                    } else {
                        System.out.println("Invalid hours entered.");
                    }
                    break;

                case 5:
                    System.out.println("Total Study Hours: " + totalStudyHours + " hours");
                    break;

                case 6:
                    int completedCount = 0;

                    for (Task task : tasks) {
                        if (task.isCompleted()) {
                            completedCount++;
                        }
                    }

                    System.out.println("\n====== Productivity Summary ======");
                    System.out.println("Total Tasks: " + tasks.size());
                    System.out.println("Completed Tasks: " + completedCount);
                    System.out.println("Pending Tasks: " + (tasks.size() - completedCount));
                    System.out.println("Total Study Hours: " + totalStudyHours + " hours");
                    break;

                case 7:
                    System.out.println("Exiting... Stay consistent and productive!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 7);

        scanner.close();
    }
}