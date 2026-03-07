package sn.zainamdaroueche.l2gl.app.model;

public abstract class Personne {
    private String nom;
    private String email;


    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public Personne(String nom, String email) {
        if (nom==null || nom.isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        if (email==null || email.isEmpty()) {
            throw new IllegalArgumentException("L'email ne peut pas être vide");
        }
        this.nom = nom;
        this.email = email;
    }
    public abstract String role();
}
