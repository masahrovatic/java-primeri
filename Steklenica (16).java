public class Steklenica {

    private String barva;
    private double volumen;

    public Steklenica(String barva, double volumen) {
        if (barva == null || barva.trim().isEmpty()) {
            throw new IllegalArgumentException("Barva ne sme biti prazna.");
        }
        if (volumen <= 0) {
            throw new IllegalArgumentException("Volumen mora biti večji od 0.");
        }

        this.barva = barva;
        this.volumen = volumen;
    }

    public String getBarva() {
        return barva;
    }

    public double getVolumen() {
        return volumen;
    }

    public void setBarva(String barva) {
        if (barva == null || barva.trim().isEmpty()) {
            throw new IllegalArgumentException("Barva ne sme biti prazna.");
        }
        this.barva = barva;
    }

    public void setVolumen(double volumen) {
        if (volumen <= 0) {
            throw new IllegalArgumentException("Volumen mora biti večji od 0.");
        }
        this.volumen = volumen;
    }

    @Override
    public String toString() {
        return barva + " (" + volumen + " L)";
    }
}