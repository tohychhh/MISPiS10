import java.util.*;
abstract class Employee {
    final int ssNo;
    final String name;
    final String email;

    Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = Objects.requireNonNull(name);
        this.email = Objects.requireNonNull(email);
    }

    String info() {
        return "[%d] %s  <%s>".formatted(ssNo, name, email);
    }
}
