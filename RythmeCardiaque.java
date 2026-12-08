import java.awt.*;
import java.time.LocalDateTime;

public class RythmeCardiaque implements Affichage {

    @Override
    public String obtenirNom() {
        return "rythme_cardiaque";
    }

    @Override
    public void dessiner(Graphics2D g2, ConfigurationMontre config, LocalDateTime dateHeure, Rectangle zone, Point pos) {
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        g2.drawString("♥ " + config.rythmeCardiaque + " bpm", zone.x + pos.x, zone.y + pos.y);
    }
}
