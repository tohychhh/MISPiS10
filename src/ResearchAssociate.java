import java.util.*;
class ResearchAssociate extends Employee {
    final String fieldOfStudy;
    final List<Institute> institutes = new ArrayList<>();

    ResearchAssociate(int ssNo, String name, String email, String field, Institute primary) {
        super(ssNo, name, email);
        fieldOfStudy = Objects.requireNonNull(field);
        attach(primary);
    }

    void attach(Institute institute) {
        if (institute == null) throw new IllegalArgumentException("Укажите кафедру");
        if (!institutes.contains(institute)) institutes.add(institute);
    }

    String info() {
        StringJoiner units = new StringJoiner(", ");
        for (var unit : institutes) units.add(unit.name);
        return super.info() + " • " + fieldOfStudy + "\n     Кафедры: " + units;
    }
}
