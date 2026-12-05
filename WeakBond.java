package it.unicam.cs.asdl2324.pt1;

/**
 * Rappresenta un legame debole tra due nucleotidi di una sequenza primaria di RNA,
 * identificati dai rispettivi indici 1-based {@code i} e {@code j} con {@code i < j}.
 *
 * @author Luca Tesei (ricostruita dai riferimenti del progetto)
 */
public class WeakBond {

    private final int i;
    private final int j;

    /**
     * Costruisce un legame debole tra le posizioni {@code i} e {@code j}.
     *
     * @param i indice 1-based del primo nucleotide
     * @param j indice 1-based del secondo nucleotide
     * @throws IllegalArgumentException se {@code i < 1}, {@code j < 1} oppure {@code i >= j}
     */
    public WeakBond(int i, int j) {
        if (i < 1 || j < 1 || i >= j) {
            throw new IllegalArgumentException(
                    "Indici di legame non validi: i=" + i + ", j=" + j + " (richiesti 1 <= i < j)");
        }
        this.i = i;
        this.j = j;
    }

    /**
     * Restituisce l'indice 1-based del primo nucleotide del legame.
     *
     * @return l'indice {@code i}
     */
    public int getI() {
        return i;
    }

    /**
     * Restituisce l'indice 1-based del secondo nucleotide del legame.
     *
     * @return l'indice {@code j}
     */
    public int getJ() {
        return j;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + i;
        result = prime * result + j;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || !(obj instanceof WeakBond))
            return false;
        WeakBond other = (WeakBond) obj;
        return this.i == other.i && this.j == other.j;
    }

    @Override
    public String toString() {
        return "(" + i + ", " + j + ")";
    }
}
