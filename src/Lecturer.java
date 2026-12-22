import java.util.*;
class Lecturer extends ResearchAssociate {
    final List<Course> courses = new ArrayList<>();

    Lecturer(int ssNo, String name, String email, String field, Institute primary, Course first) {
        super(ssNo, name, email, field, primary);
        teach(first);
    }

    void teach(Course course) {
        Objects.requireNonNull(course);
        if (courses.stream().anyMatch(c -> c.id == course.id))
            throw new IllegalArgumentException("Этот курс уже есть у преподавателя");
        courses.add(course);
    }

    String info() {
        StringBuilder text = new StringBuilder(super.info());
        for (var item : courses) text.append("\n     ").append(item.info());
        return text.toString();
    }
}
