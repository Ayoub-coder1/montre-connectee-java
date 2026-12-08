import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

public class PanelDeControle extends JScrollPane {

    private final JPanel contenu = new JPanel();
    private final MontrePanel montre;
    private final Map<String, JTextField[]> champsPositions = new LinkedHashMap<>();

    public PanelDeControle(MontrePanel montre) {
        this.montre = montre;

        contenu.setLayout(new BoxLayout(contenu, BoxLayout.Y_AXIS));
        contenu.setBackground(new Color(32, 32, 32));
        contenu.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setViewportView(contenu);
        getVerticalScrollBar().setUnitIncrement(12);
        setHorizontalScrollBarPolicy(HORIZONTAL_SCROLLBAR_NEVER);

        ajouterTitre("Paramètres de la montre");
        ajouterCombo("Type d'affichage", new String[]{"ANALOGIQUE", "NUMERIQUE"}, montre.obtenirConfig().modeAffichage.name(), val -> montre.definirModeAffichage(ConfigurationMontre.ModeAffichage.valueOf(val)));
        ajouterCombo("Forme du boîtier", new String[]{"ROND", "CARRE"}, montre.obtenirConfig().formeBoitier.name(), val -> montre.definirFormeBoitier(ConfigurationMontre.FormeBoitier.valueOf(val)));
        ajouterSlider("Taille du boîtier", 80, 180, montre.obtenirConfig().rayonBoitier, montre::definirRayonBoitier);

        ajouterTitre("Fond");
        ajouterCombo("Mode fond", new String[]{"UNIFORME", "DEGRADE", "IMAGE"}, montre.obtenirConfig().modeFond.name(), val -> montre.definirModeFond(ConfigurationMontre.ModeFond.valueOf(val)));
        ajouterCouleurs("Couleur 1", montre::definirCouleurFond1);
        ajouterCouleurs("Couleur 2", montre::definirCouleurFond2);
        ajouterSectionImage();

        ajouterTitre("Analogique");
        ajouterCouleurs("Couleur aiguille heure",   montre::definirCouleurAiguilleHeures);
        ajouterCouleurs("Couleur aiguille minute",  montre::definirCouleurAiguilleMinutes);
        ajouterCouleurs("Couleur aiguille seconde", montre::definirCouleurAiguilleSecondes);
        ajouterCouleurs("Contour", montre::definirCouleurContour);
        ajouterSlider("Longueur aiguille heure",    40, 110, montre.obtenirConfig().longueurAiguilleHeures,    montre::definirLongueurAiguilleHeures);
        ajouterSlider("Longueur aiguille minute",   60, 120, montre.obtenirConfig().longueurAiguilleMinutes,   montre::definirLongueurAiguilleMinutes);
        ajouterSlider("Épaisseur aiguille heure",   1,  10,  montre.obtenirConfig().epaisseurAiguilleHeures,   montre::definirEpaisseurAiguilleHeures);
        ajouterSlider("Épaisseur aiguille minute",  1,  10,  montre.obtenirConfig().epaisseurAiguilleMinutes,  montre::definirEpaisseurAiguilleMinutes);
        ajouterSlider("Épaisseur aiguille seconde", 1,  6,   montre.obtenirConfig().epaisseurAiguilleSecondes, montre::definirEpaisseurAiguilleSecondes);
        ajouterCombo("Affichage des secondes",new String[]{"AUCUNE", "AIGUILLE", "MINI_CADRAN"},montre.obtenirConfig().modeSecondes.name(),val -> montre.definirModeSecondes(ConfigurationMontre.ModeSecondes.valueOf(val)));

        ajouterTitre("Numérique");
        ajouterCouleurs("Couleur texte", montre::definirCouleurTexteNumerique);
        ajouterCombo("Police", GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames(), montre.obtenirConfig().famillePoliceNumerique, montre::definirFamillePolice);
        ajouterSlider("Taille police", 20, 72, montre.obtenirConfig().taillePoliceNumerique, montre::definirTaillePolice);

        ajouterTitre("Éléments optionnels");
        ajouterCombo("Format date", new String[]{"dd/MM/yyyy", "EEEE d MMMM yyyy"}, montre.obtenirConfig().formatDate, montre::definirFormatDate);
        ajouterSlider("Batterie",         0,   100,  montre.obtenirConfig().niveauBatterie,  montre::definirNiveauBatterie);
        ajouterSlider("Rythme cardiaque", 40,  180,  montre.obtenirConfig().rythmeCardiaque, montre::definirRythmeCardiaque);
        ajouterSlider("Altitude",         0,   5000, montre.obtenirConfig().altitude,         montre::definirAltitude);
        ajouterCasesElements();
        ajouterEditeurPositions();

        ajouterTitre("Simulation");
        ajouterSectionHeure();

        ajouterTitre("Sauvegarde / chargement");
        ajouterSectionFichier();
    }

    private void ajouterTitre(String texte) {
        JLabel titre = new JLabel(texte);
        titre.setForeground(Color.WHITE);
        titre.setAlignmentX(Component.LEFT_ALIGNMENT);
        titre.setBorder(BorderFactory.createEmptyBorder(8, 0, 6, 0));
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        contenu.add(titre);
    }

    private JPanel creerSection(String titre) {
        JPanel panneau = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panneau.setAlignmentX(Component.LEFT_ALIGNMENT);
        panneau.setBackground(new Color(46, 46, 46));

        javax.swing.border.TitledBorder bordure = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), titre);
        bordure.setTitleColor(Color.WHITE);
        bordure.setTitleFont(new Font("Arial", Font.BOLD, 13));
        panneau.setBorder(bordure);
        return panneau;
    }

    private void ajouterCombo(String titre, String[] valeurs, String selectionne, Consumer<String> action) {
        JPanel panneau = creerSection(titre);
        JComboBox<String> comboListe = new JComboBox<>(valeurs);
        comboListe.setSelectedItem(selectionne);
        comboListe.setPreferredSize(new Dimension(220, 28));
        comboListe.addActionListener(e -> action.accept((String) comboListe.getSelectedItem()));
        panneau.add(comboListe);
        contenu.add(panneau);
    }

    private void ajouterSlider(String titre, int min, int max, int valeurInitiale, Consumer<Integer> action) {
        JPanel panneau = creerSection(titre);
        panneau.setLayout(new BorderLayout());

        JLabel etiquette = new JLabel(String.valueOf(valeurInitiale));
        etiquette.setForeground(Color.WHITE);

        JSlider curseur = new JSlider(min, max, valeurInitiale);
        curseur.setBackground(new Color(46, 46, 46));
        curseur.setForeground(Color.WHITE);
        curseur.addChangeListener(e -> {
            etiquette.setText(String.valueOf(curseur.getValue()));
            action.accept(curseur.getValue());
        });

        panneau.add(curseur,   BorderLayout.CENTER);
        panneau.add(etiquette, BorderLayout.EAST);
        contenu.add(panneau);
    }

    private void ajouterCouleurs(String titre, Consumer<Color> action) {
        JPanel panneau = creerSection(titre);

        Color[] palette = {
                Color.BLACK, Color.WHITE, Color.RED, Color.BLUE, Color.GREEN,
                Color.ORANGE, Color.YELLOW, Color.CYAN, Color.MAGENTA,
                new Color(90, 90, 90), new Color(30, 144, 255)
        };

        for (Color couleur : palette) {
            JButton bouton = new JButton();
            bouton.setPreferredSize(new Dimension(24, 24));
            bouton.setBackground(couleur);
            bouton.addActionListener(e -> action.accept(couleur));
            panneau.add(bouton);
        }
        contenu.add(panneau);
    }

    private void ajouterSectionImage() {
        JPanel panneau     = creerSection("Image de fond");
        JButton btnChoisir = new JButton("Choisir image");
        JButton btnVider   = new JButton("Retirer image");

        btnChoisir.addActionListener(e -> {
            JFileChooser selecteurFichier = new JFileChooser();
            if (selecteurFichier.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                montre.definirCheminImageFond(selecteurFichier.getSelectedFile().getAbsolutePath());
                montre.definirModeFond(ConfigurationMontre.ModeFond.IMAGE);
            }
        });

        btnVider.addActionListener(e -> montre.definirCheminImageFond(""));
        panneau.add(btnChoisir);
        panneau.add(btnVider);
        contenu.add(panneau);
    }

    private void ajouterCasesElements() {
        for (Map.Entry<String, Boolean> entree : montre.obtenirElemsActifs().entrySet()) {
            JPanel    panneau     = creerSection("Afficher : " + entree.getKey());
            JCheckBox caseACocher = new JCheckBox(entree.getKey(), entree.getValue());
            caseACocher.setBackground(new Color(46, 46, 46));
            caseACocher.setForeground(Color.WHITE);
            caseACocher.addActionListener(evt -> montre.definirElementActif(entree.getKey(), caseACocher.isSelected()));
            panneau.add(caseACocher);
            contenu.add(panneau);
        }
    }

    private void ajouterEditeurPositions() {
        for (Map.Entry<String, Point> entree : montre.obtenirElemsPositions().entrySet()) {
            JPanel panneau = creerSection("Position : " + entree.getKey());

            JSpinner selX = new JSpinner(new SpinnerNumberModel(entree.getValue().x, 0, 2000, 1));
            JSpinner selY = new JSpinner(new SpinnerNumberModel(entree.getValue().y, 0, 2000, 1));
            selX.setPreferredSize(new Dimension(70, 25));
            selY.setPreferredSize(new Dimension(70, 25));

            JButton boutonValider = new JButton("Déplacer");
            boutonValider.addActionListener(evt -> montre.deplacerElement(entree.getKey(), (int) selX.getValue(), (int) selY.getValue()));

            panneau.add(new JLabel("x")); panneau.add(selX);
            panneau.add(new JLabel("y")); panneau.add(selY);
            panneau.add(boutonValider);
            contenu.add(panneau);
        }
    }

    private void ajouterSectionHeure() {
        JPanel panneau = creerSection("Heure de départ");

        JCheckBox caseSysteme = new JCheckBox("Utiliser l'heure de l'ordinateur", montre.obtenirConfig().utiliserHeureSysteme);
        caseSysteme.setBackground(new Color(46, 46, 46));
        caseSysteme.setForeground(Color.WHITE);

        JSpinner selHeure  = new JSpinner(new SpinnerNumberModel(montre.obtenirConfig().heurePersonnalisee,   0, 23, 1));
        JSpinner selMinute = new JSpinner(new SpinnerNumberModel(montre.obtenirConfig().minutePersonnalisee, 0, 59, 1));
        selHeure.setPreferredSize(new Dimension(60, 25));
        selMinute.setPreferredSize(new Dimension(60, 25));

        JButton boutonValider = new JButton("Fixer heure");

        caseSysteme.addActionListener(evt -> {
            montre.definirHeureSysteme(caseSysteme.isSelected());
            // Désactiver les champs heure/minute si on utilise l'heure système
            selHeure.setEnabled(!caseSysteme.isSelected());
            selMinute.setEnabled(!caseSysteme.isSelected());
        });

        boutonValider.addActionListener(evt -> {
            try {
                montre.fixerHeurePersonnalisee((int) selHeure.getValue(), (int) selMinute.getValue());
            } catch (Exception erreur) {
                JOptionPane.showMessageDialog(this, "Erreur lors de la définition de l'heure", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        selHeure.setEnabled(!caseSysteme.isSelected());
        selMinute.setEnabled(!caseSysteme.isSelected());

        panneau.add(caseSysteme);
        panneau.add(new JLabel("Heure")); panneau.add(selHeure);
        panneau.add(new JLabel(":"));     panneau.add(selMinute);
        panneau.add(boutonValider);
        contenu.add(panneau);
    }

    private void ajouterSectionFichier() {
        JPanel panneau         = creerSection("Fichier de configuration");
        JButton boutonSauvegarder = new JButton("Sauvegarder");
        JButton boutonCharger     = new JButton("Charger");

        boutonSauvegarder.addActionListener(evt -> {
            JFileChooser selecteurFichier = new JFileChooser();
            selecteurFichier.setSelectedFile(new File("montre.properties"));
            if (selecteurFichier.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    ConfigurationMontre.sauvegarder(montre.obtenirConfig(), selecteurFichier.getSelectedFile());
                    JOptionPane.showMessageDialog(this, "Configuration sauvegardée");
                } catch (Exception erreur) {
                    JOptionPane.showMessageDialog(this, "Erreur de sauvegarde : " + erreur.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        boutonCharger.addActionListener(evt -> {
            JFileChooser selecteurFichier = new JFileChooser();
            if (selecteurFichier.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    ConfigurationMontre config = ConfigurationMontre.charger(selecteurFichier.getSelectedFile());
                    montre.appliquerConfig(config);
                    rafraichir();
                    JOptionPane.showMessageDialog(this, "Configuration chargée");
                } catch (Exception erreur) {
                    JOptionPane.showMessageDialog(this, "Erreur de chargement : " + erreur.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        panneau.add(boutonSauvegarder);
        panneau.add(boutonCharger);
        contenu.add(panneau);
    }

    private void rafraichir() {
        contenu.revalidate();
        contenu.repaint();
    }
}
