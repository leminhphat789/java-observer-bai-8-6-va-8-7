import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public final class PullProgram extends Program {
    private final Set<AdditionObserver> additionObservers = new LinkedHashSet<>();
    private final Set<RemovalObserver> removalObservers = new LinkedHashSet<>();
    private final ProgramView view = this::get;

    public void addAdditionObserver(AdditionObserver observer) {
        additionObservers.add(Objects.requireNonNull(observer));
    }

    public void removeAdditionObserver(AdditionObserver observer) {
        additionObservers.remove(observer);
    }

    public void addRemovalObserver(RemovalObserver observer) {
        removalObservers.add(Objects.requireNonNull(observer));
    }

    public void removeRemovalObserver(RemovalObserver observer) {
        removalObservers.remove(observer);
    }

    @Override
    public void add(Show show, Day day) {
        super.add(show, day);
        for (AdditionObserver observer : List.copyOf(additionObservers)) {
            observer.onAdded(view, day);
        }
    }

    @Override
    public void remove(Day day) {
        super.remove(day);
        for (RemovalObserver observer : List.copyOf(removalObservers)) {
            observer.onRemoved(view, day);
        }
    }

    @Override
    public void clear() {
        super.clear();
        for (RemovalObserver observer : List.copyOf(removalObservers)) {
            observer.onCleared(view);
        }
    }
}
