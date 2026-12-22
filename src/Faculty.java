import java.util.*;
class Faculty {
    final String name;
    final Employee dean;
    final List<Institute> institutes = new ArrayList<>();

    Faculty(String name, Employee dean, Institute first) {
        this.name = Objects.requireNonNull(name);
        this.dean = Objects.requireNonNull(dean);
        institutes.add(Objects.requireNonNull(first));
    }
}
