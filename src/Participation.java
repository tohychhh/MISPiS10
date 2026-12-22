import java.util.*;
class Participation {
    final ResearchAssociate researcher;
    final int hours;

    Participation(ResearchAssociate researcher, int hours) {
        if (hours < 1) throw new IllegalArgumentException("Часы должны быть положительными");
        this.hours = hours;
        this.researcher = Objects.requireNonNull(researcher);
    }
}
