import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Date implements Affichage {

    @Override
    public String obtenirNom() {
        return "date";
    }

    @Override
    public void dessiner(Graphics2D g2, ConfigurationMontre config, LocalDateTime dateHeure, Rectangle zone, Point pos) {
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        String texte = dateHeure.toLocalDate().format(DateTimeFormatter.ofPattern(config.formatDate));
        g2.drawString(texte, zone.x + pos.x, zone.y + pos.y);
    }
}
