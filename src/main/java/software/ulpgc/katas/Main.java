package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    static void main() {
        Employee carlos = new Employee("Carlos", LocalDate.of(2015, 3, 10));
        printSummary(carlos);
        try {
            new Employee("Futuro", LocalDate.now().plusDays(1));
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }

    private static void printSummary(Employee employee) {
        System.out.println(employee.name() + " fue contratado el " + employee.hireDate()
                + " y lleva " + employee.yearsOfService() + " años en la empresa");
    }
}
