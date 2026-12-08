import java.awt.*;
import java.time.LocalDateTime;

public class SecondeNum implements Affichage {

    @Override
    public String obtenirNom() {
        return "secondes_numeriques";
    }

    @Override
    public void dessiner(Graphics2D g2, ConfigurationMontre config, LocalDateTime dateHeure, Rectangle zone, Point pos) {
        g2.setColor(config.couleurTexteNumerique);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        String texte = String.format("Sec: %02d", dateHeure.getSecond());
        g2.drawString(texte, zone.x + pos.x, zone.y + pos.y);
    }
}
