package sn.zainamdaroueche.l2gl.app.model;

public class Registre <T extends Identifiable> {
    private final T[] elements;
    private int taille;

    @SuppressWarnings("unchecked")
    public Registre(int taille) {
        if (taille <= 0 ) {
            throw new IllegalArgumentException("La taille doit être un entier positif");
        }
        this.elements = (T[]) new Identifiable[taille];
        this.taille = 0;
    }

    public void ajouter(T element) {
        if (element == null) {
            throw new IllegalArgumentException("L'élément ne peut pas être null");
        }
        if (taille >= elements.length) {
            throw new IllegalStateException("Le registre est plein");
        }
        // Vérifier que l'élément n'existe pas déjà dans le registre en comparant les identifiants
        for (T t : elements) {
            if (t==null) break; // Arrete la boucle si on atteint une case vide, car les éléments sont ajoutés de manière séquentielle
            if (element.identifiant().equals(t.identifiant())) {
                throw new IllegalArgumentException("Un élément avec le même identifiant existe déjà dans le registre");
            }
        }
        elements[taille++] = element;
    }




    public T chercherParId(String id) {
       for (T t : elements) {
           if (t != null && t.identifiant().equals(id)) {
               return t;
           }
       }
         return null; // Retourne null si aucun élément avec l'identifiant donné n'est trouvé
    }

    public int taille() {
        return taille;
    }
}
