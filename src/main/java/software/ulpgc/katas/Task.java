package software.ulpgc.katas;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public record Task(String title, LocalDate dueDate) {
    public Task {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        if (dueDate == null) {
            throw new IllegalArgumentException("La fecha límite es obligatoria");
        }
    }

    public long daysLeft() {
        return ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
    }
}
