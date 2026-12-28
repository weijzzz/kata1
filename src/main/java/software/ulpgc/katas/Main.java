package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    static void main() {
        Task pending = new Task("Entregar la kata 1", LocalDate.now().plusDays(7));
        System.out.println(pending.title() + " vence el " + pending.dueDate()
                + ". Días restantes: " + pending.daysLeft());
        Task overdue = new Task("Leer el enunciado", LocalDate.now().minusDays(3));
        System.out.println(overdue.title() + " vence el " + overdue.dueDate()
                + ". Días restantes: " + overdue.daysLeft());
        try {
            new Task(" ", LocalDate.now());
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }
}
