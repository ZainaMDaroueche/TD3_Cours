package sn.zainamdaroueche.l2gl.app.model;

public class Etudiant extends Personne{
    private final String matricule;

    public Etudiant(String nom, String email, String matricule) {
        super(nom, email);
        if (matricule==null || matricule.isEmpty() || !matricule.matches("\\d{4}-\\d{3}")) {
            throw new IllegalArgumentException("Le matricule ne peut pas être vide et doit être au format YYYY-NNN");
        }
        this.matricule = matricule;
    }

    public String getMatricule() {
        return matricule;
    }

    @Override
    public String role() {
        return "Etudiant";
    }

}
