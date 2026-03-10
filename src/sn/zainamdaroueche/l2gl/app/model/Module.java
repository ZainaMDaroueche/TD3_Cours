package sn.zainamdaroueche.l2gl.app.model;

import java.util.Objects;

/**
 * Classe représentant un module d'enseignement dans le système de gestion des notes.
 * Un module est identifié par un code unique et un libellé descriptif.
 * Identité de Module = code uniquement
 * La classe implémente l'interface Affichable pour fournir une représentation textuelle du module.
 */
public class Module implements Affichable, Identifiable {
    private final int code;
    private final String libelle;

    public Module(int code, String libelle) {
        if(libelle==null || libelle.trim().isEmpty()){
            throw new IllegalArgumentException("Le libellé ne peut pas être vide");
        }
        this.code = code;
        this.libelle = libelle;
    }

    public int getCode() {
        return code;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String afficher() {
        return "Code: " + code + ", Libellé: " + libelle;
    }

    /**
    * Redéfinition de la méthode equals pour comparer les modules en fonction de leur code.
    * @param obj   the reference module with which to compare.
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
        Module other = (Module) obj;
        return code == other.code;
    }

    /**
     * Redéfinition de la méthode hashCode pour assurer la cohérence avec la méthode equals.
     * @return a hash code value for this object.
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(code);
    }

    @Override
    public String identifiant() {
        return String.valueOf(code);
    }
}
