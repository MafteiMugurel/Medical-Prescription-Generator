package model;

public class Consultatie {
    private String idConsultatie;
    private String data;
    private Pacient pacient;
    private Medic medic;
    private String diagnostic;

    public Consultatie(String idConsultatie, String data, Pacient pacient, Medic medic, String diagnostic) {
        this.idConsultatie = idConsultatie;
        this.data = data;
        this.pacient = pacient;
        this.medic = medic;
        this.diagnostic = diagnostic;
    }

    public String getIdConsultatie() { return idConsultatie; }
    public String getData() { return data; }
    public Pacient getPacient() { return pacient; }
    public Medic getMedic() { return medic; }
    public String getDiagnostic() { return diagnostic; }

    @Override
    public String toString() {
        return "Consult: " + idConsultatie + " din " + data + " | Diagnostic: " + diagnostic;
    }
}