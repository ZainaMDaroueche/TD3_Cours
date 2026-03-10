package sn.zainamdaroueche.l2gl.app.model;

public class Enseignant extends Personne {
    private final String numeroSomme;

    public Enseignant(String nom, String email, String numeroSomme) {
        super(nom, email);
        if (numeroSomme==null || numeroSomme.trim().isEmpty()) {
            throw new IllegalArgumentException("Le numéro de somme ne peut pas être vide");
        }
        this.numeroSomme = numeroSomme;
    }

    @Override
    public String role() {
        return "ENSEIGNANT";
    }
}
