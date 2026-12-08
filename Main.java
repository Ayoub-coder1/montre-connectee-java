import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Lance l'interface graphique dans le thread dédié à Swing
        SwingUtilities.invokeLater(FenetrePrincipale::new);
    }
}
