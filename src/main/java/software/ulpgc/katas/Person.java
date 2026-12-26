package software.ulpgc.katas;

import java.time.LocalDate;
import java.time.Period;

public record Person(String name, LocalDate birthDate) {
    public Person {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (birthDate == null || birthDate.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("La fecha de nacimiento no es válida");
    }

    public int age() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
}

