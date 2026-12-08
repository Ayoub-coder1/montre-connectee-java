import java.awt.*;
import java.time.LocalDateTime;

public class Altitudes implements Affichage {

    @Override
    public String obtenirNom() {
        return "altitude";
    }

    @Override
    public void dessiner(Graphics2D g2, ConfigurationMontre config, LocalDateTime dateHeure, Rectangle zone, Point pos) {
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        g2.drawString("Altitude : " + config.altitude + " m", zone.x + pos.x, zone.y + pos.y);
    }
}
