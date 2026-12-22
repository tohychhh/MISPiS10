import java.util.*;
class University {
    final String name;
    final List<Faculty> faculties = new ArrayList<>();
    final List<Employee> employees = new ArrayList<>();
    final List<Project> projects = new ArrayList<>();
    final List<Course> courses = new ArrayList<>();

    University(String name) {
        this.name = Objects.requireNonNull(name);
    }

    int employeeCount() {
        return employees.size();
    }

    void register(Employee employee) {
        if (employees.stream().anyMatch(e -> e.ssNo == employee.ssNo))
            throw new IllegalArgumentException("Социальный код занят");
        employees.add(employee);
    }

    void addCourse(Course course) {
        if (courses.stream().anyMatch(c -> c.id == course.id))
            throw new IllegalArgumentException("Номер курса занят");
        courses.add(course);
    }

    Employee findEmployee(int code) {
        return employees.stream().filter(e -> e.ssNo == code).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Сотрудник не найден"));
    }

    void enroll(int code, int number, int hours) {
        if (!(findEmployee(code) instanceof ResearchAssociate person))
            throw new IllegalArgumentException("Нужен научный сотрудник");
        if (number <= 0 || number > projects.size())
            throw new IllegalArgumentException("Проект не найден");
        projects.get(number - 1).addMember(person, hours);
    }

    void assignCourse(int code, int id) {
        if (!(findEmployee(code) instanceof Lecturer teacher))
            throw new IllegalArgumentException("Только преподаватель может вести курс");
        Course selected = courses.stream().filter(c -> c.id == id).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Неизвестный курс"));
        teacher.teach(selected);
    }
}
