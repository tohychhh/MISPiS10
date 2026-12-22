import java.util.*;
class Course {
    final int id;
    final String name;
    final double weeklyHours;

    Course(int id, String name, double weeklyHours) {
        if (!Double.isFinite(weeklyHours) || weeklyHours <= 0)
            throw new IllegalArgumentException("Неверная недельная нагрузка");
        this.name = Objects.requireNonNull(name);
        this.id = id;
        this.weeklyHours = weeklyHours;
    }

    String info() {
        return "%d • %s — %s ч/нед.".formatted(id, name, weeklyHours);
    }
}
