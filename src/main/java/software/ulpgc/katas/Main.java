package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    static void main() {
        Person lucia = new Person("Lucía", LocalDate.of(2005, 6, 19));
        System.out.println(lucia.name() + " nació el " + lucia.birthday()
                + " y tiene " + lucia.age() + " años");
    }
}
