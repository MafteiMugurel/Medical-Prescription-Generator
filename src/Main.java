import gui.FereastraPrincipala;
import service.TratamentManager;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // 1. Inițializăm managerul (care își încarcă datele din raportul tău medical)
        TratamentManager manager = new TratamentManager();

        // 2. Pornim Interfața Grafică
        SwingUtilities.invokeLater(() -> {
            FereastraPrincipala fereastra = new FereastraPrincipala(manager);
            fereastra.setVisible(true); // Face fereastra vizibilă pe ecran
        });
    }
}