package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    static void main() {
        Task pending = new Task("Entregar la kata 1", LocalDate.now().plusDays(7));
        printSummary(pending);
        Task overdue = new Task("Leer el enunciado", LocalDate.now().minusDays(3));
        printSummary(overdue);
        try {
            new Task(" ", LocalDate.now());
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }

    private static void printSummary(Task task) {
        System.out.println(task.title() + " vence el " + task.dueDate()
                + ". Días restantes: " + task.daysLeft());
    }
}
