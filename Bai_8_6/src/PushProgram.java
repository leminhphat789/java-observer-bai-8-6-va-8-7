import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/** sau khi cap nhat lich, gui thong tin ve thao tac cho tung doi tuong da dang ky. */
public final class PushProgram extends Program {
    private final Set<ProgramObserver> observers = new LinkedHashSet<>();

    public void addObserver(ProgramObserver observer) {
        observers.add(Objects.requireNonNull(observer));
    }

    public void removeObserver(ProgramObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void add(Show show, Day day) {
        super.add(show, day);
        Show added = get(day);
        for (ProgramObserver observer : List.copyOf(observers)) {
            observer.onAdded(day, added);
        }
    }

    @Override
    public void remove(Day day) {
        Show previous = get(day);
        super.remove(day);
        for (ProgramObserver observer : List.copyOf(observers)) {
            observer.onRemoved(day, previous);
        }
    }

    @Override
    public void clear() {
        super.clear();
        for (ProgramObserver observer : List.copyOf(observers)) {
            observer.onCleared();
        }
    }
}
