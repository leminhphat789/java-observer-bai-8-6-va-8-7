public interface ProgramObserver {
    void onAdded(Day day, Show show);
    void onRemoved(Day day, Show previous);
    void onCleared();
}
