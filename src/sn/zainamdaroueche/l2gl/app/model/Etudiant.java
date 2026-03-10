package sn.zainamdaroueche.l2gl.app.model;

/**
 * La classe Etudiant représente un étudiant dans le système. Elle hérite de la classe Personne
 * et implémente l'interface Affichable pour fournir une méthode d'affichage spécifique aux étudiants.
 * Identité metier
 * Etudiant = matricule uniquement
 */
public class Etudiant extends Personne implements Affichable, Identifiable{
    private final String matricule;

    public Etudiant(String nom, String email, String matricule) {
        super(nom, email);
        if (matricule==null || matricule.trim().isEmpty() || !matricule.matches("\\d{4}-\\d{3}")) {
            throw new IllegalArgumentException("Le matricule ne peut pas être vide et doit être au format YYYY-NNN");
        }
        this.matricule = matricule;
    }

    public String getMatricule() {
        return matricule;
    }

    @Override
    public String role() {
        return "ETUDIANT";
    }

    @Override
    public String identite() {
        return super.identite() + ", Matricule: " + matricule;
    }

    public String identite(String prefixe){
        return prefixe + " " + identite();
    }

    @Override
    public String afficher() {
        return "Etudiant "+getNom()+" a le matricule: " + matricule ;
    }


    /**
     * Redéfinition de la méthode equals pour comparer les étudiants en fonction de leur matricule.
     * @param obj   the reference etudiant with which to compare.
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
        Etudiant other = (Etudiant) obj;
        return matricule.equals(other.matricule);
    }

    /**
     * Redéfinition de la méthode hashCode pour générer un code de hachage basé sur le matricule.
     * @return a hash code value for this object.
     */
    @Override
    public int hashCode() {
        return matricule.hashCode();
    }

    @Override
    public String identifiant() {
        return matricule;
    }
}
