public interface Show {
    String description();
    int runningTime();
    Show copy();

    default boolean isNull() {
        return false;
    }
}
