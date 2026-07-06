package service;

import model.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class TratamentManager {
    private List<Prescriptie> prescriptii;

    public TratamentManager() {
        this.prescriptii = new ArrayList<>();
        incarcaDateDeTest();
    }

    public void adaugaPrescriptie(Prescriptie prescriptie) {
        prescriptii.add(prescriptie);
    }

    public List<Prescriptie> getToatePrescriptiile() {
        return prescriptii;
    }

    public List<Prescriptie> filtreazaDupaMedic(String numeMedicCautat) {
        List<Prescriptie> rezultate = new ArrayList<>();
        for (Prescriptie p : prescriptii) {
            if (p.getConsultatie().getMedic().getNume().toLowerCase().contains(numeMedicCautat.toLowerCase())) {
                rezultate.add(p);
            }
        }
        return rezultate;
    }

    public boolean salveazaInCSV(String caleFisier) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(caleFisier))) {
            writer.println("Data Consult,Pacient,CNP,Medic,Diagnostic,Medicament,Concentratie,Frecventa,Mod Administrare");
            for (Prescriptie p : prescriptii) {
                writer.println(
                        p.getConsultatie().getData() + "," +
                                p.getConsultatie().getPacient().getNume() + "," +
                                p.getConsultatie().getPacient().getCnp() + "," +
                                p.getConsultatie().getMedic().getNume() + "," +
                                p.getConsultatie().getDiagnostic() + "," +
                                p.getMedicament().getDenumire() + "," +
                                p.getMedicament().getConcentratie() + "," +
                                p.getFrecventa() + "," +
                                p.getModAdministrare()
                );
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private void incarcaDateDeTest() {
        Pacient p1 = new Pacient("Gheorghe Madalina Eleonora", "2970409450045", 28);
        Medic m1 = new Medic("Constantinescu Iulia", "Hematologie");
        Consultatie c1 = new Consultatie("17985374", "03.04.2026", p1, m1, "Trombofilie - risc inalt");

        adaugaPrescriptie(new Prescriptie(c1, new Medicament("Nattokinaza", "100 mg"), "1/zi", "dimineata"));
        adaugaPrescriptie(new Prescriptie(c1, new Medicament("Tardyferon", "80 mg"), "2 dj/zi", "la 1 ora dupa masa"));
        adaugaPrescriptie(new Prescriptie(c1, new Medicament("Vitamina D3", "4000 UI"), "1/zi", "in timpul mesei"));
        adaugaPrescriptie(new Prescriptie(c1, new Medicament("Metafolyn", "1000 mcg"), "1/zi", "simplu"));
        adaugaPrescriptie(new Prescriptie(c1, new Medicament("Acid Folic", "5 mg"), "1/zi", "timp de 6 saptamani"));
        adaugaPrescriptie(new Prescriptie(c1, new Medicament("Omega 3", "1000 mg"), "1/zi", "seara"));

        Pacient p2 = new Pacient("Popescu Ion", "1650512450011", 58);
        Medic m2 = new Medic("Marinescu Andrei", "Cardiologie");
        Consultatie c2 = new Consultatie("22334455", "10.04.2026", p2, m2, "Hipertensiune arteriala stadiul II");

        adaugaPrescriptie(new Prescriptie(c2, new Medicament("Aspirina Cardio", "75 mg"), "1/zi", "la pranz"));
        adaugaPrescriptie(new Prescriptie(c2, new Medicament("Bisoprolol", "5 mg"), "1/zi", "dimineata"));
        adaugaPrescriptie(new Prescriptie(c2, new Medicament("Atorvastatina", "20 mg"), "1/zi", "seara la culcare"));
        adaugaPrescriptie(new Prescriptie(c2, new Medicament("Perindopril", "4 mg"), "1/zi", "dimineata pe stomacul gol"));
        adaugaPrescriptie(new Prescriptie(c2, new Medicament("Spironolactona", "25 mg"), "1/zi", "dimineata"));
        adaugaPrescriptie(new Prescriptie(c2, new Medicament("Nitroglicerina", "0.5 mg"), "la nevoie", "sublingual, in caz de durere"));
    }
}