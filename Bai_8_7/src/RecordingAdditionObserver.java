import java.util.List;

public final class RecordingAdditionObserver implements AdditionObserver {
    private final List<String> events;

    public RecordingAdditionObserver(List<String> events) {
        this.events = events;
    }

    @Override
    public void onAdded(ProgramView view, Day day) {
        Show scheduled = view.get(day);
        events.add("ADD " + day + " -> " + scheduled.description());
    }
}
