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
        if (nom==null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        if (email==null || !email.trim().contains("@")) {
            throw new IllegalArgumentException("L'email doit contenir un '@' et ne peut pas être vide");
        }
        this.nom = nom;
        this.email = email;
    }
    /**
     * Methode abstraite pour obtenir le rôle de la personne (étudiant ou enseignant).
     * Declaré en abstraite, car elle sera définie dans les classes filles
     * */
    public abstract String role();

    /***
     * Methode concrete d'identite qui retourne une chaîne de caractères avec le nom et l'email
     */
    public String identite() {
        return "Nom: " + nom + ", Email: " + email;
    }

    /**
     * Methode definissant le format d'affichage de l'identite d'une personne
     */
    public final String carte(){
        return "ROLE: "+role()+
                "\nIDENTITE: "+nom+
                "\nCONTACT: "+email;
    }
}
