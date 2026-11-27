import java.util.List;

public final class RecordingRemovalObserver implements RemovalObserver {
    private final List<String> events;

    public RecordingRemovalObserver(List<String> events) {
        this.events = events;
    }

    @Override
    public void onRemoved(ProgramView view, Day day) {
        events.add("REMOVE " + day + " -> empty=" + view.get(day).isNull());
    }

    @Override
    public void onCleared(ProgramView view) {
        int scheduled = 0;
        for (Day day : Day.values()) {
            if (!view.get(day).isNull()) {
                scheduled++;
            }
        }
        events.add("CLEAR -> scheduled=" + scheduled);
    }
}
