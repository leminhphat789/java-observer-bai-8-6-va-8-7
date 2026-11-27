import java.util.Objects;

public record Movie(String title, int runningTime) implements Show {
    public Movie {
        Objects.requireNonNull(title);
    }

    @Override
    public String description() {
        return title;
    }

    @Override
    public Movie copy() {
        return new Movie(title, runningTime);
    }
}
