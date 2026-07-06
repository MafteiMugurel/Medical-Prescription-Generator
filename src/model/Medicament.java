package model;

public class Medicament {
    private String denumire;
    private String concentratie;

    public Medicament(String denumire, String concentratie) {
        this.denumire = denumire;
        this.concentratie = concentratie;
    }

    public String getDenumire() { return denumire; }
    public void setDenumire(String denumire) { this.denumire = denumire; }

    public String getConcentratie() { return concentratie; }
    public void setConcentratie(String concentratie) { this.concentratie = concentratie; }

    @Override
    public String toString() {
        return denumire + " " + concentratie;
    }
}