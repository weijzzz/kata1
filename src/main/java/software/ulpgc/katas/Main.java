package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    static void main() {
        Person lucia = new Person("Lucía", LocalDate.of(2005, 6, 19));
        printSummary(lucia);
        try {
            new Person("Futuro", LocalDate.now().plusDays(1));
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }

    private static void printSummary(Person person) {
        System.out.println(person.name() + " nació el " + person.birthDate()
                + " y tiene " + person.age() + " años");
    }
}
