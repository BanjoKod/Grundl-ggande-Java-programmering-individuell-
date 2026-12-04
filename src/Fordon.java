public abstract class Fordon {
    private final String typ;
    private int avgift;
    public static final int minstaAvgift = 10;
    private static int parkeradeFordon = 0;

    public Fordon(String typ, int avgift) {
        this.typ = typ;
        setAvgift(avgift);
        parkeradeFordon++;
    }

    public void setAvgift(int avgift) {
        if (avgift < minstaAvgift) {
            throw new IllegalArgumentException("Minsta avgift för parkering är " + minstaAvgift + " kr, fick: " + avgift);
        }
        this.avgift = avgift;
    }

    public int getAvgift() {
        return avgift;
    }

    public static int getParkeradeFordon() {
        return parkeradeFordon;
    }

        public abstract String beskrivning();

    @Override
    public String toString() {
        return typ + ": " + avgift + " kr";
    }
}