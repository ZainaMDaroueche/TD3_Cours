package sn.zainamdaroueche.l2gl.app.model;

public class TableauxUtils {

    public static <T> int indexOf(T[] tab, T cible) {
        if (tab == null) {
            throw new IllegalArgumentException("Le tableau ne peut pas être null");
        }
        for (int i = 0; i < tab.length; i++) {
            if (cible==null){
                if (tab[i] == null) {
                    return i;
                }
            }
            if (tab[i].equals(cible)) {
                return i;
            }
        }
        return -1; // Retourne -1 si la cible n'est pas trouvée

    }
}
