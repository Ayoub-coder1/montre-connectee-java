import java.awt.*;
import java.time.LocalDateTime;

public interface Affichage {
    String obtenirNom();
    void dessiner(Graphics2D g2, ConfigurationMontre config, LocalDateTime dateHeure, Rectangle zone, Point pos);
}
