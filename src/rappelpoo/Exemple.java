
package rappelpoo;

import java.awt.*;

public class Exemple extends Frame {

    Exemple() {

        // Titre et disposition
        setTitle("Exemple");
        setLayout(new BorderLayout());

        // Création des panneaux
        Panel p1 = new Panel();
        Panel p2 = new Panel();

        // Positionnement des panneaux
        add(p1, BorderLayout.NORTH);
        add(p2, BorderLayout.SOUTH);

        // Composants du premier panneau
        p1.add(new Label("Nom"));
        p1.add(new TextField(8));

        // Composants du deuxième panneau
        p2.add(new Button("OK"));
        p2.add(new Button("ANNULER"));

        // Création de la barre de menus
        MenuBar mb = new MenuBar();

        // Création des menus
        Menu mf = new Menu("Fichier");
        Menu me = new Menu("Edition");
        Menu ma = new Menu("Aide");

        // Création des éléments du menu Fichier
        MenuItem mouv = new MenuItem("Ouvrir");
        MenuItem mferm = new MenuItem("Fermer");

        mf.add(mouv);
        mf.add(mferm);

        // Ajout des menus dans la barre
        mb.add(mf);
        mb.add(me);
        mb.add(ma);

        // Installer la barre de menus
        this.setMenuBar(mb);

        // Ajuster la taille
        pack();

        // Afficher la fenêtre
        setVisible(true);

        // Fermer la fenêtre
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public static void main(String args[]) {
        Exemple e = new Exemple();
    }
}
