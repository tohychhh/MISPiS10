import java.util.*;
class AdministrativeEmployee extends Employee {
    AdministrativeEmployee(int ssNo, String name, String email) {
        super(ssNo, name, email);
    }

    String info() {
        return super.info() + " • Администрация";
    }
}
