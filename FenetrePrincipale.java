import javax.swing.*;
import java.awt.*;

public class FenetrePrincipale extends JFrame {

    public FenetrePrincipale() {
        super("Montre connectée");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1250, 760);
        setLocationRelativeTo(null);

        MontrePanel montre   = new MontrePanel();
        PanelDeControle controle = new PanelDeControle(montre);

        JSplitPane diviseur = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, montre, controle);
        diviseur.setDividerLocation(760);
        diviseur.setResizeWeight(0.68);
        diviseur.setContinuousLayout(true);

        add(diviseur, BorderLayout.CENTER);
        setVisible(true);
    }
}
