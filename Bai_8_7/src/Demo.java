import java.util.ArrayList;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        PullProgram program = new PullProgram();
        List<String> events = new ArrayList<>();
        AdditionObserver additions = new RecordingAdditionObserver(events);
        RemovalObserver removals = new RecordingRemovalObserver(events);

        program.addAdditionObserver(additions);
        program.addRemovalObserver(removals);
        program.add(new Movie("Arrival", 116), Day.MONDAY);
        program.add(new Movie("Coco", 105), Day.TUESDAY);
        program.remove(Day.MONDAY);
        program.clear();

        List<String> expected = List.of("ADD MONDAY -> Arrival", "ADD TUESDAY -> Coco",
                "REMOVE MONDAY -> empty=true", "CLEAR -> scheduled=0");
        if (!events.equals(expected)) {
            throw new AssertionError("Unexpected notifications: " + events);
        }
        events.forEach(System.out::println);

        // sau khi huy dang ky nhan tin them suat, doi tuong theo doi viec xoa suat van nhan duoc thong bao.
        events.clear();
        program.removeAdditionObserver(additions);
        program.add(new Movie("Coco", 105), Day.TUESDAY);
        program.remove(Day.TUESDAY);
        program.removeRemovalObserver(removals);
        program.clear();
        if (!events.equals(List.of("REMOVE TUESDAY -> empty=true"))) {
            throw new AssertionError("Unexpected notifications after unsubscribe: " + events);
        }
    }
}
