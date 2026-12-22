import java.util.*;
import java.time.LocalDate;
class Project {
    final String name;
    final LocalDate start;
    final LocalDate end;
    final List<Participation> members = new ArrayList<>();

    Project(String name, LocalDate start, LocalDate end, ResearchAssociate lead, int hours) {
        if (start.isAfter(end)) throw new IllegalArgumentException("Дата окончания раньше начала");
        this.name = Objects.requireNonNull(name);
        this.start = start;
        this.end = end;
        addMember(lead, hours);
    }

    void addMember(ResearchAssociate researcher, int hours) {
        if (members.stream().anyMatch(p -> p.researcher.ssNo == researcher.ssNo))
            throw new IllegalArgumentException("Сотрудник уже участвует в проекте");
        members.add(new Participation(researcher, hours));
    }

    String info() {
        var text = new StringBuilder("«%s»   %s — %s".formatted(name, start, end));
        long total = 0;
        for (var entry : members) {
            total += entry.hours;
            text.append("\n   • %s — %d ч".formatted(entry.researcher.name, entry.hours));
        }
        return text.append("\n   Всего: ").append(total).append(" ч").toString();
    }
}
