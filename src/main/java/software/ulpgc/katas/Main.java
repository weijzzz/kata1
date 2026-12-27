package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    static void main() {
        Employee carlos = new Employee("Carlos", LocalDate.of(2015, 3, 10));
        System.out.println(carlos.name() + " fue contratado el " + carlos.hireDate()
                + " y lleva " + carlos.yearsOfService() + " años en la empresa");
        try {
            new Employee("Futuro", LocalDate.now().plusDays(1));
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }
}
