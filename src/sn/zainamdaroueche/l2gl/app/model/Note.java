package sn.zainamdaroueche.l2gl.app.model;

import java.util.Objects;

/***
 * Classe représentant une note obtenue par un étudiant dans un module.
 * Elle contient deux attributs : etudiant et module qui difinisent l'identité de la note, et un attribut valeur qui représente la
 * La classe inclut des méthodes pour valider la note.
 * Identité de Note = couple (etudiant, module)
 */
public class Note {
    private final Etudiant etudiant;
    private final Module module;
    private double valeur;

    public Note(Etudiant etudiant, Module module, double valeur) {
        if (etudiant == null) {
            throw new IllegalArgumentException("L'étudiant ne peut pas être null");
        }
        if (module == null) {
            throw new IllegalArgumentException("Le module ne peut pas être null");
        }
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit être comprise entre 0 et 20");
        }
        this.etudiant = etudiant;
        this.module = module;
        this.valeur = valeur;
    }

    public boolean estValidee() {
        return valeur >= 10;
    }

    public String mention() {
        if (valeur < 10) {
            return "Ajourné";
        }
        if (valeur < 12) {
            return "Passable";
        }
        if (valeur < 14) {
            return "Assez Bien";
        }
        if (valeur < 16) {
            return "Bien";
        }
        return "Très Bien";

    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit être comprise entre 0 et 20");
        }
        this.valeur = valeur;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Module getModule() {
        return module;
    }

    /**
     * Redéfinition de la méthode equals pour comparer les notes en fonction de l'étudiant et du module.
     *
     * @param obj the reference note with which to compare.
     * @return true if this object is the same as the obj argument; false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Note other = (Note) obj;
        return etudiant.equals(other.etudiant) && module.equals(other.module);
    }

    /**
     * Redéfinition de la méthode hashCode pour assurer la cohérence avec la méthode equals.
     *
     * @return a hash code value for this object.
     */
    @Override
    public int hashCode() {
        return Objects.hash(etudiant,module);
    }
}
