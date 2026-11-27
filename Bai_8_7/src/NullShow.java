public record NullShow() implements Show {
    @Override
    public String description() {
        return "(trống)";
    }

    @Override
    public int runningTime() {
        return 0;
    }

    @Override
    public NullShow copy() {
        return new NullShow();
    }

    @Override
    public boolean isNull() {
        return true;
    }
}
