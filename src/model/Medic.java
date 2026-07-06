package model;

public class Medic extends Persoana {
    private String specializare;

    public Medic(String nume, String specializare) {
        super(nume);
        this.specializare = specializare;
    }

    public String getSpecializare() { return specializare; }
    public void setSpecializare(String specializare) { this.specializare = specializare; }
}