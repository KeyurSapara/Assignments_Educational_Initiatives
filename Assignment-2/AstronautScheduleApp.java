import java.util.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

class Task {
    private String description;
    private String startTime;
    private String endTime;
    private String priority;

    public Task(String description, String startTime, String endTime, String priority) {
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return startTime + " - " + endTime + " : " + description + " [" + priority + "]";
    }
}

class ScheduleManager {
    private List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        for (Task t : tasks) {
            if (isConflict(t, task)) {
                System.out.println("Error: Task conflicts with existing task \"" + t.getDescription() + "\"");
                return;
            }
        }
        tasks.add(task);
        System.out.println("Task added successfully.");
    }

    public void removeTask(String description) {
        Iterator<Task> it = tasks.iterator();
        while (it.hasNext()) {
            Task t = it.next();
            if (t.getDescription().equalsIgnoreCase(description)) {
                it.remove();
                System.out.println("Task removed successfully.");
                return;
            }
        }
        System.out.println("Error: Task not found.");
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled for the day.");
            return;
        }
        tasks.sort(Comparator.comparing(Task::getStartTime));
        for (Task t : tasks) {
            System.out.println(t);
        }
    }

    private boolean isConflict(Task t1, Task t2) {
        return (t2.getStartTime().compareTo(t1.getEndTime()) < 0 &&
                t2.getEndTime().compareTo(t1.getStartTime()) > 0);
    }
}

public class AstronautScheduleApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

    private static String getValidTime(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine();
            try {
                LocalTime.parse(input, TIME_FORMAT);
                return input;
            } catch (DateTimeParseException e) {
                System.out.println("Error: Invalid time format. Please enter in HH:MM format.");
            }
        }
    }

    private static String getValidPriority() {
        while (true) {
            System.out.print("Enter Priority (High/Medium/Low): ");
            String priority = sc.nextLine().trim().toLowerCase();
            if (priority.equals("high") || priority.equals("medium") || priority.equals("low")) {
                return priority.substring(0, 1).toUpperCase() + priority.substring(1);
            }
            System.out.println("Error: Invalid priority. Allowed values: High, Medium, Low.");
        }
    }

    private static String getValidDescription() {
        while (true) {
            System.out.print("Enter Description: ");
            String desc = sc.nextLine().trim();
            if (!desc.isEmpty()) {
                return desc;
            }
            System.out.println("Error: Description cannot be empty.");
        }
    }

    public static void main(String[] args) {
        ScheduleManager manager = new ScheduleManager();

        while (true) {
            try {
                System.out.println("\n--- Astronaut Daily Schedule Organizer ---");
                System.out.println("1. Add Task");
                System.out.println("2. Remove Task");
                System.out.println("3. View All Tasks");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        String desc = getValidDescription();
                        String start = getValidTime("Enter Start Time (HH:MM): ");
                        String end = getValidTime("Enter End Time (HH:MM): ");
                        String priority = getValidPriority();
                        Task task = new Task(desc, start, end, priority);
                        manager.addTask(task);
                        break;
                    case 2:
                        System.out.print("Enter Task Description to Remove: ");
                        String removeDesc = sc.nextLine().trim();
                        manager.removeTask(removeDesc);
                        break;
                    case 3:
                        manager.viewTasks();
                        break;
                    case 4:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Error: Invalid choice. Enter 1-4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input. Please enter a number (1-4).");
            }
        }
    }
}