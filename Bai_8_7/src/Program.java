import java.util.EnumMap;
import java.util.Objects;

/** moi ngay trong tuan co mot suat dien hoac duoc danh dau la ngay trong. */
public class Program {
    private static final NullShow EMPTY = new NullShow();
    private final EnumMap<Day, Show> shows = new EnumMap<>(Day.class);

    public Program() {
        resetWeek();
    }

    public void add(Show show, Day day) {
        shows.put(Objects.requireNonNull(day), Objects.requireNonNull(show).copy());
    }

    public void remove(Day day) {
        shows.put(Objects.requireNonNull(day), EMPTY);
    }

    public void clear() {
        resetWeek();
    }

    private void resetWeek() {
        for (Day day : Day.values()) {
            shows.put(day, EMPTY);
        }
    }

    public Show get(Day day) {
        return shows.get(Objects.requireNonNull(day)).copy();
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        for (Day day : Day.values()) {
            result.append(String.format("%9s: %s%n", day, shows.get(day).description()));
        }
        return result.toString();
    }
}
