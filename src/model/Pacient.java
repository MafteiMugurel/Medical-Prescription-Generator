package model;

public class Pacient extends Persoana {
    private String cnp;
    private int varsta;

    public Pacient(String nume, String cnp, int varsta) {
        super(nume);
        this.cnp = cnp;
        this.varsta = varsta;
    }

    public String getCnp() { return cnp; }
    public void setCnp(String cnp) { this.cnp = cnp; }

    public int getVarsta() { return varsta; }
    public void setVarsta(int varsta) { this.varsta = varsta; }
}