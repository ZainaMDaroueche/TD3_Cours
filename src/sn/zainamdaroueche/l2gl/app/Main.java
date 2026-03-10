package sn.zainamdaroueche.l2gl.app;

import sn.zainamdaroueche.l2gl.app.model.*;
import sn.zainamdaroueche.l2gl.app.model.Module;

public class Main {
    public static void main(String[] args) {
        Personne p = new Etudiant("Zaina", "zainamdisidk@groupeisi.com", "2024-001");
        System.out.println("Identite overide "+p.identite());
//        On aura une erreur de compilation si on essaye d'appeler la méthode identite(String prefixe) car elle n'est pas définie dans la classe Personne, même si l'objet est en réalité une instance d'Etudiant.
//        System.out.println("Identite avec prefixe"+p.identite("Etudiant"));

        // Initialisation d'un tableau d'Affichable avec des instances d'Etudiant et de Module
        Affichable[] elements = new Affichable[] {
                new Etudiant("Zaina", "zainamdisidk@groupeisi.com", "2024-001"),
                new Module(1, "Programmation Orientée Objet"),
                new Module(2, "Structures de Données")
        };
        System.out.println("Affichage des éléments via appele de la methode afficher():");
        for (int i = 0; i < 3; i++) {
            System.out.println(elements[i].afficher());
        }

        // Test de la classe Note
        Etudiant etudiant = new Etudiant("Zaina", "zainamdisidk@groupeisi.com", "2024-001");
        Module module = new Module(1, "Programmation Orientée Objet");
        Note note = new Note(etudiant, module, 18);
        System.out.println("L'etudiant " + etudiant.getNom() + " a obtenu la note " + note.getValeur() + " en " + module.getLibelle());
        System.out.println(note.estValidee()?"a validé le module avec mention"+note.mention():"n'a pas validé le module");

    }
}
