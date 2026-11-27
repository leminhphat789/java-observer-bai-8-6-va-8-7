import java.util.List;

public class Demo {
    public static void main(String[] args) {
        PushProgram program = new PushProgram();
        RecordingObserver recorder = new RecordingObserver();
        program.addObserver(recorder);

        program.add(new Movie("Arrival", 116), Day.MONDAY);
        program.add(new Movie("Coco", 105), Day.TUESDAY);
        program.remove(Day.MONDAY);
        program.clear();
        program.removeObserver(recorder);
        program.add(new Movie("Up", 96), Day.FRIDAY);

        List<String> expected = List.of(
                "ADDED MONDAY Arrival", "ADDED TUESDAY Coco",
                "REMOVED MONDAY Arrival", "CLEARED");
        List<String> actual = recorder.events();
        if (!actual.equals(expected)) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
        actual.forEach(System.out::println);
    }
}
