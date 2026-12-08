import java.awt.*;
import java.time.LocalDateTime;

public class Batterie implements Affichage {

    @Override
    public String obtenirNom() {
        return "batterie";
    }

    @Override
    public void dessiner(Graphics2D g2, ConfigurationMontre config, LocalDateTime dateHeure, Rectangle zone, Point pos) {
        int x = zone.x + pos.x;
        int y = zone.y + pos.y;

        g2.setColor(Color.WHITE);
        g2.drawRect(x, y, 34, 14);
        g2.fillRect(x + 34, y + 4, 4, 6); // petit embout à droite de l'icône batterie

        // Largeur de la barre proportionnelle au niveau de batterie (max 30px pour 100%)
        int largeur = Math.max(0, Math.min(30, (int) Math.round(config.niveauBatterie * 0.30)));
        g2.fillRect(x + 2, y + 2, largeur, 10);
        g2.drawString(config.niveauBatterie + "%", x + 46, y + 12);
    }
}
