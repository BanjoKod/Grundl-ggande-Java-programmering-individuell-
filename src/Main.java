public class Main {
    static void SkrivUtInfo(Fordon f) {
        System.out.println(f.beskrivning() + " | Avgift: " + f.getAvgift() + " kr per timma");
    }

    public static void main(String[] args) {
        System.out.println("Centrum Parkeringen");
        Fordon[] parkering = {new Bil(), new MC()};
        int totalAvgift = 0;
        for (Fordon f : parkering) {
            SkrivUtInfo(f);
            totalAvgift += f.getAvgift();
        }
        System.out.println("Antal fordon i garaget: " + Fordon.getParkeradeFordon());
        System.out.println("Totala avgifter för parkerade fordon just nu: " + totalAvgift + " kr");
    }
}