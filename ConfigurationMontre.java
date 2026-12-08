import java.awt.*;
import java.io.*;
import java.util.Properties;

public class ConfigurationMontre {

    public enum ModeAffichage { ANALOGIQUE, NUMERIQUE }
    public enum FormeBoitier  { ROND, CARRE }
    public enum ModeFond      { UNIFORME, DEGRADE, IMAGE }
	public enum ModeSecondes  { AUCUNE, AIGUILLE, MINI_CADRAN }
    public ModeAffichage modeAffichage = ModeAffichage.ANALOGIQUE;
    public FormeBoitier  formeBoitier  = FormeBoitier.ROND;
    public ModeFond      modeFond      = ModeFond.DEGRADE;
    public ModeSecondes  modeSecondes  = ModeSecondes.AIGUILLE;

    public Color couleurFond1           = new Color(20, 20, 20);
    public Color couleurFond2           = new Color(60, 60, 60);
    public Color couleurContour         = Color.WHITE;
    public Color couleurAiguilleHeures   = Color.WHITE;
    public Color couleurAiguilleMinutes  = Color.WHITE;
    public Color couleurAiguilleSecondes = Color.RED;
    public Color couleurTexteNumerique   = Color.WHITE;

    public int rayonBoitier             = 120;
    public int longueurAiguilleHeures   = 70;
    public int longueurAiguilleMinutes  = 95;
    public int epaisseurAiguilleHeures   = 5;
    public int epaisseurAiguilleMinutes  = 3;
    public int epaisseurAiguilleSecondes = 1;
    public int taillePoliceNumerique    = 42;

    public String famillePoliceNumerique = "Arial";
    public String formatDate             = "dd/MM/yyyy";
    public String cheminImageFond        = "";

    public boolean utiliserHeureSysteme = true;
    public int     heurePersonnalisee   = 12;
    public int     minutePersonnalisee  = 0;

    public int niveauBatterie  = 80;
    public int rythmeCardiaque = 72;
    public int altitude        = 350;

    public static void sauvegarder(ConfigurationMontre config, File fichier) throws IOException {
        Properties proprietes = new Properties();

        proprietes.setProperty("modeAffichage", config.modeAffichage.name());
        proprietes.setProperty("formeBoitier",  config.formeBoitier.name());
        proprietes.setProperty("modeFond",       config.modeFond.name());
        proprietes.setProperty("modeSecondes",   config.modeSecondes.name());

        // Les couleurs sont stockées en valeur entière RGB
        proprietes.setProperty("couleurFond1",           String.valueOf(config.couleurFond1.getRGB()));
        proprietes.setProperty("couleurFond2",           String.valueOf(config.couleurFond2.getRGB()));
        proprietes.setProperty("couleurContour",         String.valueOf(config.couleurContour.getRGB()));
        proprietes.setProperty("couleurAiguilleHeures",   String.valueOf(config.couleurAiguilleHeures.getRGB()));
        proprietes.setProperty("couleurAiguilleMinutes",  String.valueOf(config.couleurAiguilleMinutes.getRGB()));
        proprietes.setProperty("couleurAiguilleSecondes", String.valueOf(config.couleurAiguilleSecondes.getRGB()));
        proprietes.setProperty("couleurTexteNumerique",   String.valueOf(config.couleurTexteNumerique.getRGB()));

        proprietes.setProperty("rayonBoitier",              String.valueOf(config.rayonBoitier));
        proprietes.setProperty("longueurAiguilleHeures",    String.valueOf(config.longueurAiguilleHeures));
        proprietes.setProperty("longueurAiguilleMinutes",   String.valueOf(config.longueurAiguilleMinutes));
        proprietes.setProperty("epaisseurAiguilleHeures",   String.valueOf(config.epaisseurAiguilleHeures));
        proprietes.setProperty("epaisseurAiguilleMinutes",  String.valueOf(config.epaisseurAiguilleMinutes));
        proprietes.setProperty("epaisseurAiguilleSecondes", String.valueOf(config.epaisseurAiguilleSecondes));
        proprietes.setProperty("taillePoliceNumerique",    String.valueOf(config.taillePoliceNumerique));
        proprietes.setProperty("famillePoliceNumerique",   config.famillePoliceNumerique);
        proprietes.setProperty("formatDate",               config.formatDate);
        proprietes.setProperty("cheminImageFond",          config.cheminImageFond);
        proprietes.setProperty("utiliserHeureSysteme",     String.valueOf(config.utiliserHeureSysteme));
        proprietes.setProperty("heurePersonnalisee",       String.valueOf(config.heurePersonnalisee));
        proprietes.setProperty("minutePersonnalisee",      String.valueOf(config.minutePersonnalisee));
        proprietes.setProperty("niveauBatterie",           String.valueOf(config.niveauBatterie));
        proprietes.setProperty("rythmeCardiaque",          String.valueOf(config.rythmeCardiaque));
        proprietes.setProperty("altitude",                 String.valueOf(config.altitude));

        try (FileOutputStream fluxSortie = new FileOutputStream(fichier)) {
            proprietes.store(fluxSortie, "Configuration SmartWatch");
        }
    }

    public static ConfigurationMontre charger(File fichier) throws IOException {
        Properties proprietes = new Properties();
        try (FileInputStream fluxEntree = new FileInputStream(fichier)) {
            proprietes.load(fluxEntree);
        }

        ConfigurationMontre config = new ConfigurationMontre();

        config.modeAffichage = ModeAffichage.valueOf(proprietes.getProperty("modeAffichage", config.modeAffichage.name()));
        config.formeBoitier  = FormeBoitier.valueOf(proprietes.getProperty("formeBoitier",   config.formeBoitier.name()));
        config.modeFond      = ModeFond.valueOf(proprietes.getProperty("modeFond",             config.modeFond.name()));
        config.modeSecondes  = ModeSecondes.valueOf(proprietes.getProperty("modeSecondes",     config.modeSecondes.name()));

        config.couleurFond1           = new Color(Integer.parseInt(proprietes.getProperty("couleurFond1",           String.valueOf(config.couleurFond1.getRGB()))));
        config.couleurFond2           = new Color(Integer.parseInt(proprietes.getProperty("couleurFond2",           String.valueOf(config.couleurFond2.getRGB()))));
        config.couleurContour         = new Color(Integer.parseInt(proprietes.getProperty("couleurContour",         String.valueOf(config.couleurContour.getRGB()))));
        config.couleurAiguilleHeures   = new Color(Integer.parseInt(proprietes.getProperty("couleurAiguilleHeures",   String.valueOf(config.couleurAiguilleHeures.getRGB()))));
        config.couleurAiguilleMinutes  = new Color(Integer.parseInt(proprietes.getProperty("couleurAiguilleMinutes",  String.valueOf(config.couleurAiguilleMinutes.getRGB()))));
        config.couleurAiguilleSecondes = new Color(Integer.parseInt(proprietes.getProperty("couleurAiguilleSecondes", String.valueOf(config.couleurAiguilleSecondes.getRGB()))));
        config.couleurTexteNumerique   = new Color(Integer.parseInt(proprietes.getProperty("couleurTexteNumerique",   String.valueOf(config.couleurTexteNumerique.getRGB()))));

        config.rayonBoitier             = Integer.parseInt(proprietes.getProperty("rayonBoitier",             String.valueOf(config.rayonBoitier)));
        config.longueurAiguilleHeures   = Integer.parseInt(proprietes.getProperty("longueurAiguilleHeures",   String.valueOf(config.longueurAiguilleHeures)));
        config.longueurAiguilleMinutes  = Integer.parseInt(proprietes.getProperty("longueurAiguilleMinutes",  String.valueOf(config.longueurAiguilleMinutes)));
        config.epaisseurAiguilleHeures   = Integer.parseInt(proprietes.getProperty("epaisseurAiguilleHeures",   String.valueOf(config.epaisseurAiguilleHeures)));
        config.epaisseurAiguilleMinutes  = Integer.parseInt(proprietes.getProperty("epaisseurAiguilleMinutes",  String.valueOf(config.epaisseurAiguilleMinutes)));
        config.epaisseurAiguilleSecondes = Integer.parseInt(proprietes.getProperty("epaisseurAiguilleSecondes", String.valueOf(config.epaisseurAiguilleSecondes)));
        config.taillePoliceNumerique    = Integer.parseInt(proprietes.getProperty("taillePoliceNumerique",    String.valueOf(config.taillePoliceNumerique)));
        config.famillePoliceNumerique   = proprietes.getProperty("famillePoliceNumerique",  config.famillePoliceNumerique);
        config.formatDate               = proprietes.getProperty("formatDate",               config.formatDate);
        config.cheminImageFond          = proprietes.getProperty("cheminImageFond",          "");
        config.utiliserHeureSysteme     = Boolean.parseBoolean(proprietes.getProperty("utiliserHeureSysteme", String.valueOf(config.utiliserHeureSysteme)));
        config.heurePersonnalisee       = Integer.parseInt(proprietes.getProperty("heurePersonnalisee",   String.valueOf(config.heurePersonnalisee)));
        config.minutePersonnalisee      = Integer.parseInt(proprietes.getProperty("minutePersonnalisee",  String.valueOf(config.minutePersonnalisee)));
        config.niveauBatterie           = Integer.parseInt(proprietes.getProperty("niveauBatterie",       String.valueOf(config.niveauBatterie)));
        config.rythmeCardiaque          = Integer.parseInt(proprietes.getProperty("rythmeCardiaque",      String.valueOf(config.rythmeCardiaque)));
        config.altitude                 = Integer.parseInt(proprietes.getProperty("altitude",              String.valueOf(config.altitude)));

        return config;
    }
}
