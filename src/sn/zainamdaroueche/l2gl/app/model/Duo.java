package sn.zainamdaroueche.l2gl.app.model;

import java.util.Objects;

public final class Duo<A, B> {
    private final A a;
    private final B b;

    public Duo(A a, B b) {
        if (a == null) {
            throw new IllegalArgumentException("Le premier élément ne peut pas être null");
        }
        if (b == null) {
            throw new IllegalArgumentException("Le deuxième élément ne peut pas être null");
        }
        this.a = a;
        this.b = b;
    }

    public A getA() {
        return a;
    }

    public B getB() {
        return b;
    }

    @Override
    public String toString() {
        return "Duo{" + "a:" + a +", b: " + b +'}';
    }

    /**
     * Redéfinition de equals pour comparer les duos en fonction de leurs éléments
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Duo<?, ?> other = (Duo<?, ?>) obj;
        return a.equals(other.a) && b.equals(other.b);
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b);
    }

}
