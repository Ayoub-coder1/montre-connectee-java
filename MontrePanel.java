import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

public class MontrePanel extends JPanel {

    private ConfigurationMontre config = new ConfigurationMontre();

    // Référence temporelle pour la simulation d'heure personnalisée
    private LocalDateTime heureDepart;
    private long          millisDepart;

    private final Map<String, Affichage> elementsDispo     = new LinkedHashMap<>();
    private final Map<String, Boolean>   elementsActifs    = new LinkedHashMap<>();
    private final Map<String, Point>     elementsPositions = new LinkedHashMap<>();

    public MontrePanel() {
        setPreferredSize(new Dimension(700, 550));
        setBackground(Color.BLACK);

        // Enregistrement des éléments optionnels avec leur état initial et leur position par défaut
        enregistrer(new Batterie(),        true,  new Point(500, 20));
        enregistrer(new Date(),            true,  new Point(20, 420));
        enregistrer(new RythmeCardiaque(), true,  new Point(20, 450));
        enregistrer(new Altitudes(),       true,  new Point(20, 480));
        enregistrer(new SecondeNum(),      false, new Point(20, 390));

        // Rafraîchissement de l'affichage chaque seconde
        Timer minuterie = new Timer(1000, e -> repaint());
        minuterie.start();
    }

    public ConfigurationMontre obtenirConfig() { return config; }

    public void appliquerConfig(ConfigurationMontre nouvConfig) {
        this.config = nouvConfig;
        if (config.utiliserHeureSysteme) {
            heureDepart = null;
        } else {
            fixerHeurePersonnalisee(config.heurePersonnalisee, config.minutePersonnalisee);
        }
        repaint();
    }

    public Map<String, Boolean> obtenirElemsActifs()    { return elementsActifs; }
    public Map<String, Point>   obtenirElemsPositions() { return elementsPositions; }

    public void definirElementActif(String nom, boolean actif) {
        elementsActifs.put(nom, actif);
        repaint();
    }

    public void deplacerElement(String nom, int x, int y) {
        elementsPositions.put(nom, new Point(x, y));
        repaint();
    }

    public void enregistrer(Affichage elem, boolean actif, Point pos) {
        elementsDispo.put(elem.obtenirNom(), elem);
        elementsActifs.put(elem.obtenirNom(), actif);
        elementsPositions.put(elem.obtenirNom(), pos);
    }

    // Raccourcis pour modifier un paramètre de configuration et redessiner immédiatement
    public void definirModeAffichage(ConfigurationMontre.ModeAffichage mode)        { config.modeAffichage = mode; repaint(); }
    public void definirFormeBoitier(ConfigurationMontre.FormeBoitier type)          { config.formeBoitier = type; repaint(); }
    public void definirModeFond(ConfigurationMontre.ModeFond mode)                  { config.modeFond = mode; repaint(); }
    public void definirModeSecondes(ConfigurationMontre.ModeSecondes mode)          { config.modeSecondes = mode; repaint(); }
    public void definirCouleurFond1(Color c)               { config.couleurFond1 = c; repaint(); }
    public void definirCouleurFond2(Color c)               { config.couleurFond2 = c; repaint(); }
    public void definirCouleurContour(Color c)             { config.couleurContour = c; repaint(); }
    public void definirCouleurAiguilleHeures(Color c)      { config.couleurAiguilleHeures = c; repaint(); }
    public void definirCouleurAiguilleMinutes(Color c)     { config.couleurAiguilleMinutes = c; repaint(); }
    public void definirCouleurAiguilleSecondes(Color c)    { config.couleurAiguilleSecondes = c; repaint(); }
    public void definirCouleurTexteNumerique(Color c)      { config.couleurTexteNumerique = c; repaint(); }
    public void definirRayonBoitier(int val)               { config.rayonBoitier = val; repaint(); }
    public void definirLongueurAiguilleHeures(int val)     { config.longueurAiguilleHeures = val; repaint(); }
    public void definirLongueurAiguilleMinutes(int val)    { config.longueurAiguilleMinutes = val; repaint(); }
    public void definirEpaisseurAiguilleHeures(int val)    { config.epaisseurAiguilleHeures = val; repaint(); }
    public void definirEpaisseurAiguilleMinutes(int val)   { config.epaisseurAiguilleMinutes = val; repaint(); }
    public void definirEpaisseurAiguilleSecondes(int val)  { config.epaisseurAiguilleSecondes = val; repaint(); }
    public void definirTaillePolice(int val)               { config.taillePoliceNumerique = val; repaint(); }
    public void definirFamillePolice(String val)           { config.famillePoliceNumerique = val; repaint(); }
    public void definirFormatDate(String val)              { config.formatDate = val; repaint(); }
    public void definirNiveauBatterie(int val)             { config.niveauBatterie = val; repaint(); }
    public void definirRythmeCardiaque(int val)            { config.rythmeCardiaque = val; repaint(); }
    public void definirAltitude(int val)                   { config.altitude = val; repaint(); }

    public void definirHeureSysteme(boolean val) {
        config.utiliserHeureSysteme = val;
        if (val) heureDepart = null;
        else     fixerHeurePersonnalisee(config.heurePersonnalisee, config.minutePersonnalisee);
        repaint();
    }

    public void fixerHeurePersonnalisee(int heure, int minute) {
        config.heurePersonnalisee   = heure;
        config.minutePersonnalisee  = minute;
        config.utiliserHeureSysteme = false;
        heureDepart  = LocalDateTime.of(LocalDate.now(), LocalTime.of(heure, minute));
        millisDepart = System.currentTimeMillis();
        repaint();
    }

    public void definirCheminImageFond(String chemin) {
        config.cheminImageFond = chemin == null ? "" : chemin;
        repaint();
    }

    /** Retourne l'heure actuelle, réelle ou simulée selon la configuration. */
    private LocalDateTime maintenant() {
        if (config.utiliserHeureSysteme || heureDepart == null)
            return LocalDateTime.now();
        // Calcul du temps écoulé depuis le départ de la simulation
        long ecoulees = (System.currentTimeMillis() - millisDepart) / 1000;
        return heureDepart.plusSeconds(ecoulees);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        dessinerFond(g2);

        LocalDateTime heure = maintenant();
        Rectangle cadre     = calculerCadre();

        if (config.modeAffichage == ConfigurationMontre.ModeAffichage.ANALOGIQUE)
            dessinerAnalogique(g2, heure.toLocalTime(), cadre);
        else
            dessinerNumerique(g2, heure, cadre);

        // Dessin des éléments optionnels activés
        for (String nom : elementsDispo.keySet()) {
            if (Boolean.TRUE.equals(elementsActifs.get(nom)))
                elementsDispo.get(nom).dessiner(g2, config, heure, cadre, elementsPositions.get(nom));
        }

        g2.dispose();
    }

    /** Calcule le rectangle englobant le cadran, centré dans le panneau. */
    private Rectangle calculerCadre() {
        int diametre = config.rayonBoitier * 2;
        int x = (getWidth()  - diametre) / 2;
        int y = (getHeight() - diametre) / 2 - 25;
        return new Rectangle(x, y, diametre, diametre);
    }

    private void dessinerFond(Graphics2D g2) {
        switch (config.modeFond) {
            case UNIFORME -> {
                g2.setColor(config.couleurFond1);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
            case DEGRADE -> {
                GradientPaint degrade = new GradientPaint(0, 0, config.couleurFond1, getWidth(), getHeight(), config.couleurFond2);
                g2.setPaint(degrade);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
            case IMAGE -> {
                BufferedImage image = chargerImageFond();
                if (image != null) {
                    g2.drawImage(image, 0, 0, getWidth(), getHeight(), null);
                    // Voile semi-transparent pour garder le cadran lisible sur l'image
                    g2.setColor(new Color(0, 0, 0, 80));
                    g2.fillRect(0, 0, getWidth(), getHeight());
                } else {
                    g2.setColor(config.couleurFond1);
                    g2.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        }
    }

    private BufferedImage chargerImageFond() {
        if (config.cheminImageFond == null || config.cheminImageFond.isBlank())
            return null;
        try {
            return ImageIO.read(new File(config.cheminImageFond));
        } catch (IOException e) {
            return null;
        }
    }

    private void dessinerAnalogique(Graphics2D g2, LocalTime heure, Rectangle cadre) {
        int cx = cadre.x + cadre.width  / 2;
        int cy = cadre.y + cadre.height / 2;
        int r  = config.rayonBoitier;

        // Ombre portée sous le boîtier
        g2.setColor(new Color(0, 0, 0, 130));
        if (config.formeBoitier == ConfigurationMontre.FormeBoitier.ROND)
            g2.fillOval(cadre.x + 6, cadre.y + 8, cadre.width, cadre.height);
        else
            g2.fillRoundRect(cadre.x + 6, cadre.y + 8, cadre.width, cadre.height, 30, 30);

        g2.setColor(config.couleurContour);
        g2.setStroke(new BasicStroke(4));
        if (config.formeBoitier == ConfigurationMontre.FormeBoitier.ROND)
            g2.drawOval(cadre.x, cadre.y, cadre.width, cadre.height);
        else
            g2.drawRoundRect(cadre.x, cadre.y, cadre.width, cadre.height, 30, 30);

        // Graduations : longues toutes les 5 minutes, courtes pour les autres
        for (int i = 0; i < 60; i++) {
            double angle   = Math.toRadians(i * 6);
            int rayonExt   = r - 6;
            int rayonInt   = r - (i % 5 == 0 ? 20 : 10);
            int x1 = cx + (int)(Math.sin(angle) * rayonExt);
            int y1 = cy - (int)(Math.cos(angle) * rayonExt);
            int x2 = cx + (int)(Math.sin(angle) * rayonInt);
            int y2 = cy - (int)(Math.cos(angle) * rayonInt);
            g2.drawLine(x1, y1, x2, y2);
        }

        int heures   = heure.getHour() % 12;
        int minutes  = heure.getMinute();
        int secondes = heure.getSecond();

        // L'aiguille des heures avance aussi au prorata des minutes écoulées
        dessinerAiguille(g2, cx, cy, config.longueurAiguilleHeures,  heures * 30 + minutes * 0.5, config.epaisseurAiguilleHeures,   config.couleurAiguilleHeures);
        dessinerAiguille(g2, cx, cy, config.longueurAiguilleMinutes, minutes * 6,                 config.epaisseurAiguilleMinutes,  config.couleurAiguilleMinutes);

        if (config.modeSecondes == ConfigurationMontre.ModeSecondes.AIGUILLE) {
    dessinerAiguille(
        g2,
        cx,
        cy,
        Math.min(r - 18, config.longueurAiguilleMinutes + 10),
        secondes * 6,
        config.epaisseurAiguilleSecondes,
        config.couleurAiguilleSecondes
    );
}
else if (config.modeSecondes == ConfigurationMontre.ModeSecondes.MINI_CADRAN) {
    Point centreMiniCadran = new Point(cx, cy + r / 2); // petit cadran en bas
    dessinerCadranSecondes(g2, heure, centreMiniCadran);
}

        // Pivot central
        g2.setColor(config.couleurContour);
        g2.fillOval(cx - 5, cy - 5, 10, 10);
    }

    private void dessinerCadranSecondes(Graphics2D g2, LocalTime heure, Point centre) {
        int rayon = 35;
        g2.setColor(new Color(255, 255, 255, 160));
        g2.drawOval(centre.x - rayon, centre.y - rayon, rayon * 2, rayon * 2);

        for (int i = 0; i < 12; i++) {
            double angle = Math.toRadians(i * 30);
            int x1 = centre.x + (int)(Math.sin(angle) * (rayon - 4));
            int y1 = centre.y - (int)(Math.cos(angle) * (rayon - 4));
            int x2 = centre.x + (int)(Math.sin(angle) * (rayon - 10));
            int y2 = centre.y - (int)(Math.cos(angle) * (rayon - 10));
            g2.drawLine(x1, y1, x2, y2);
        }
        dessinerAiguille(g2, centre.x, centre.y, rayon - 8, heure.getSecond() * 6, 2, config.couleurAiguilleSecondes);
    }

    private void dessinerNumerique(Graphics2D g2, LocalDateTime dateHeure, Rectangle cadre) {
        g2.setColor(new Color(0, 0, 0, 120));
        if (config.formeBoitier == ConfigurationMontre.FormeBoitier.ROND)
            g2.fillOval(cadre.x, cadre.y, cadre.width, cadre.height);
        else
            g2.fillRoundRect(cadre.x, cadre.y, cadre.width, cadre.height, 30, 30);

        g2.setColor(config.couleurContour);
        g2.setStroke(new BasicStroke(4));
        if (config.formeBoitier == ConfigurationMontre.FormeBoitier.ROND)
            g2.drawOval(cadre.x, cadre.y, cadre.width, cadre.height);
        else
            g2.drawRoundRect(cadre.x, cadre.y, cadre.width, cadre.height, 30, 30);

        String texteHeure = String.format("%02d:%02d", dateHeure.getHour(), dateHeure.getMinute());
        if (config.modeSecondes == ConfigurationMontre.ModeSecondes.AIGUILLE)
            texteHeure += String.format(":%02d", dateHeure.getSecond());

        g2.setColor(config.couleurTexteNumerique);
        g2.setFont(new Font(config.famillePoliceNumerique, Font.BOLD, config.taillePoliceNumerique));
        FontMetrics metriques = g2.getFontMetrics();
        int tx = cadre.x + (cadre.width - metriques.stringWidth(texteHeure)) / 2;
        int ty = cadre.y + cadre.height / 2;
        g2.drawString(texteHeure, tx, ty);

        // Date affichée sous l'heure
        String texteDate = dateHeure.toLocalDate().format(DateTimeFormatter.ofPattern(config.formatDate));
        g2.setFont(new Font("Arial", Font.PLAIN, 18));
        FontMetrics metriques2 = g2.getFontMetrics();
        g2.drawString(texteDate, cadre.x + (cadre.width - metriques2.stringWidth(texteDate)) / 2, ty + 35);
    }

    private void dessinerAiguille(Graphics2D g2, int cx, int cy, int longueur, double angleDeg, int epaisseur, Color couleur) {
        double radians = Math.toRadians(angleDeg);
        int x = cx + (int)(Math.sin(radians) * longueur);
        int y = cy - (int)(Math.cos(radians) * longueur);
        g2.setColor(couleur);
        g2.setStroke(new BasicStroke(epaisseur, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawLine(cx, cy, x, y);
    }
}
