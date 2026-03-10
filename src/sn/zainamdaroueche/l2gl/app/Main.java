package sn.zainamdaroueche.l2gl.app;

import sn.zainamdaroueche.l2gl.app.model.*;
import sn.zainamdaroueche.l2gl.app.model.Module;

public class Main {
    public static void main(String[] args) {
//        Personne p = new Etudiant("Zaina", "zainamdisidk@groupeisi.com", "2024-001");
//        System.out.println("Identite overide "+p.identite());
//        On aura une erreur de compilation si on essaye d'appeler la méthode identite(String prefixe) car elle n'est pas définie dans la classe Personne, même si l'objet est en réalité une instance d'Etudiant.
//        System.out.println("Identite avec prefixe"+p.identite("Etudiant"));
        // Test de la classe Note
        Etudiant etudiant = new Etudiant("Zaina", "zainamdisidk@groupeisi.com", "2024-001");
        Module module = new Module(1, "Programmation Orientée Objet");
        Note note = new Note(etudiant, module, 18);
        System.out.println("L'etudiant " + etudiant.getNom() + " a obtenu la note " + note.getValeur() + " en " + module.getLibelle());
        System.out.println(note.estValidee()?"a validé le module avec mention"+note.mention():"n'a pas validé le module");
//      utilisation de la methode carte() de la classe Personne pour afficher les informations de l'étudiant
        System.out.println(etudiant.carte());

        Etudiant e1 = new Etudiant("Zaina","z@g.com","2024-001");
        Etudiant e2 = new Etudiant("Ali","a@g.com","2024-002");

        Module m1 = new Module(1,"POO");
        Module m2 = new Module(2,"Structures");

        Affichable[] elements = new Affichable[3];
        elements[0] = e1;
        elements[1] = m1;
        elements[2] = m2;

        // Affichage des éléments en utilisant la méthode afficher() de l'interface Affichable
        System.out.println("Affichage des éléments:");
        for(Affichable a : elements){
            System.out.println(a.afficher());
        }

        // Test de la classe Note avec les étudiants et modules créés
        Note n1 = new Note(e1,m1,15);
        Note n2 = new Note(e1,m2,18);

        System.out.println("Mention du module "+n1.getModule().getLibelle()+": "+n1.mention());
        System.out.println("Mention du module "+n2.getModule().getLibelle()+": "+n2.mention());

        // Test de la classe Registre
        Registre<Etudiant> registre = new Registre<>(10);

        registre.ajouter(e1);
        registre.ajouter(e2);

        System.out.println(registre.chercherParId("2024-001").getNom());

        // Test de la classe TableauxUtils
        String[] tab = {"A","B","C"};
        System.out.println(TableauxUtils.indexOf(tab,"B"));

    }
}
