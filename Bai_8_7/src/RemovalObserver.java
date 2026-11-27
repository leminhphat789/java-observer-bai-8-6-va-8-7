public interface RemovalObserver {
    void onRemoved(ProgramView view, Day day);
    void onCleared(ProgramView view);
}
