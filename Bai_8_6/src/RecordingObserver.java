import java.util.ArrayList;
import java.util.List;

public final class RecordingObserver implements ProgramObserver {
    private final List<String> events = new ArrayList<>();

    @Override
    public void onAdded(Day day, Show show) {
        events.add("ADDED " + day + " " + show.description());
    }

    @Override
    public void onRemoved(Day day, Show previous) {
        events.add("REMOVED " + day + " " + previous.description());
    }

    @Override
    public void onCleared() {
        events.add("CLEARED");
    }

    public List<String> events() {
        return List.copyOf(events);
    }
}
