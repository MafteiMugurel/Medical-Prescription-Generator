package model;

public class Prescriptie {
    private Consultatie consultatie;
    private Medicament medicament;
    private String frecventa;
    private String modAdministrare;

    public Prescriptie(Consultatie consultatie, Medicament medicament, String frecventa, String modAdministrare) {
        this.consultatie = consultatie;
        this.medicament = medicament;
        this.frecventa = frecventa;
        this.modAdministrare = modAdministrare;
    }

    public Consultatie getConsultatie() { return consultatie; }
    public Medicament getMedicament() { return medicament; }
    public String getFrecventa() { return frecventa; }
    public String getModAdministrare() { return modAdministrare; }

    @Override
    public String toString() {
        return medicament.getDenumire() + " -> " + frecventa + " (" + modAdministrare + ")";
    }
}