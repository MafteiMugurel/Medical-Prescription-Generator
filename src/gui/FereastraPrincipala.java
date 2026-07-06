package gui;

import model.Prescriptie;
import service.TratamentManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FereastraPrincipala extends JFrame {
    private TratamentManager manager;
    private JTable tabelTratamente;
    private DefaultTableModel modelTabel;

    public FereastraPrincipala(TratamentManager manager) {
        this.manager = manager;

        setTitle("Organizator Tratamente Medicale");
        setSize(850, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // creare tabel + adaugat datele
        String[] coloane = {"Medicament", "Concentratie", "Frecventa", "Mod Administrare", "Diagnostic", "Medic"};
        modelTabel = new DefaultTableModel(coloane, 0);
        tabelTratamente = new JTable(modelTabel);
        JScrollPane scrollPane = new JScrollPane(tabelTratamente);
        add(scrollPane, BorderLayout.CENTER);

        // butoanele de sub tabel
        JPanel panouButoane = new JPanel();
        JButton btnToate = new JButton("Afișează Toate");
        JButton btnFiltru = new JButton("Filtru: Dr. Constantinescu");
        JButton btnFiltruDR = new JButton("Filtru: Dr. Marinescu Andrei");
        JButton btnExport = new JButton("Exportă în CSV");

        panouButoane.add(btnToate);
        panouButoane.add(btnFiltru);
        panouButoane.add(btnFiltruDR);
        panouButoane.add(btnExport);
        add(panouButoane, BorderLayout.SOUTH);

        // btnToate
        btnToate.addActionListener(e -> actualizeazaTabel(manager.getToatePrescriptiile()));

        // btnFiltru
        btnFiltru.addActionListener(e -> {
            List<Prescriptie> filtrate = manager.filtreazaDupaMedic("Constantinescu Iulia");
            actualizeazaTabel(filtrate);
        });

        btnFiltruDR.addActionListener(e -> {
            List<Prescriptie> filtrate = manager.filtreazaDupaMedic("Marinescu Andrei");
            actualizeazaTabel(filtrate);
        });

        // btnExport
        btnExport.addActionListener(e -> {
            boolean succes = manager.salveazaInCSV("tratamente_exportate.csv");
            if (succes) {
                JOptionPane.showMessageDialog(this, "Fișierul CSV a fost salvat cu succes în folderul proiectului!");
            } else {
                JOptionPane.showMessageDialog(this, "Eroare la salvare!", "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        });

        // la open app afisam tot, default
        actualizeazaTabel(manager.getToatePrescriptiile());
    }

    private void actualizeazaTabel(List<Prescriptie> lista) {
        modelTabel.setRowCount(0);
        for (Prescriptie p : lista) {
            Object[] rand = {
                    p.getMedicament().getDenumire(),
                    p.getMedicament().getConcentratie(),
                    p.getFrecventa(),
                    p.getModAdministrare(),
                    p.getConsultatie().getDiagnostic(),
                    p.getConsultatie().getMedic().getNume()
            };
            modelTabel.addRow(rand);
        }
    }
}