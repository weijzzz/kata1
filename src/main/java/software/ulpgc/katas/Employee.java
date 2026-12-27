package software.ulpgc.katas;

import  java.time.LocalDate;
import  java.time.Period;


public record Employee(String name, LocalDate hireDate) {
    public Employee {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (hireDate == null || hireDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de contratación no es válida");
        }
    }

    public int yearsOfService() {
        return Period.between(hireDate, LocalDate.now()).getYears();
    }
}
