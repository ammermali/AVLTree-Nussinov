package it.unicam.cs.asdl2324.pt1;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/**
 * Un oggetto di questa classe rappresenta una struttura secondaria di RNA.
 * 
 * @author Luca Tesei
 *
 */
public class SecondaryStructure {

    private final String primarySequence;

    private Set<WeakBond> bonds;

    /**
     * Costruisce una struttura secondaria con un insieme vuoto di legami
     * deboli.
     * 
     * @param primarySequence
     *                            la sequenza di nucleotidi
     * 
     * @throws IllegalArgumentException
     *                                      se la primarySequence contiene dei
     *                                      codici di nucleotidi sconosciuti
     * @throws NullPointerException
     *                                      se la sequenza di nucleotidi è nulla
     */
    public SecondaryStructure(String primarySequence) {
        if (primarySequence == null)
            throw new NullPointerException(
                    "Tentativo di costruire un solutore Nussinov a partire da una sequenza nulla");
        String seq = primarySequence.toUpperCase().trim();
        // check bases in the primary structure
        for (int i = 0; i < seq.length(); i++)
            switch (seq.charAt(i)) {
            case 'A':
            case 'U':
            case 'C':
            case 'G':
                break;
            default:
                throw new IllegalArgumentException(
                        "INPUT ERROR: primary structure contains an unkwnown nucleotide code at position "
                                + (i + 1));
            }
        this.primarySequence = seq;
        this.bonds = new HashSet<WeakBond>();
    }

    /**
     * Costruisce una struttura secondaria con un insieme dato di legami deboli.
     * 
     * @param primarySequence
     *                            la sequenza di nucleotidi
     * @param bonds
     *                            l'insieme dei legami deboli presenti nella
     *                            struttura
     * 
     * @throws IllegalArgumentException
     *                                       se la primarySequence contiene dei
     *                                       codici di nucleotidi sconosciuti
     * @throws NullPointerException
     *                                       se la sequenza di nucleotidi è
     *                                       nulla
     * @throws NullPointerException
     *                                       se l'insieme dei legami è nullo
     * @throws IndexOutOfBoundsException
     *                                       se almeno uno dei due indici di uno
     *                                       dei legami deboli passati esce
     *                                       fuori dai limiti della sequenza
     *                                       primaria di questa struttura
     * @throws IllegalArgumentException
     *                                       se almeno uno dei legami deboli
     *                                       passati connette due nucleotidi a
     *                                       formare una coppia non consentita.
     * 
     */
    public SecondaryStructure(String primarySequence, Set<WeakBond> bonds) {
        if (primarySequence == null)
            throw new NullPointerException(
                    "Tentativo di costruire un solutore Nussinov a partire da una sequenza nulla");
        String seq = primarySequence.toUpperCase().trim();
        // check bases in the primary structure
        for (int i = 0; i < seq.length(); i++)
            switch (seq.charAt(i)) {
            case 'A':
            case 'U':
            case 'C':
            case 'G':
                break;
            default:
                throw new IllegalArgumentException(
                        "INPUT ERROR: primary structure contains an unkwnown nucleotide code at position "
                                + (i + 1));
            }
        if (bonds.isEmpty()) throw new NullPointerException("Insieme dei legami nullo");
        this.primarySequence = seq;
        this.bonds = new HashSet<WeakBond>();
        for (WeakBond b : bonds){
            if(b.getI() <= 0 || b.getJ() <= 0 || b.getI() > primarySequence.length() || b.getJ() > primarySequence.length())
                throw new IndexOutOfBoundsException("Un indice (o entrambi) esce fuori dai limiti della sequenza primaria.");
            this.addBond(b);
        }
    }

    /**
     * Restituisce la sequenza di nucleotidi di questa struttura secondaria.
     * 
     * @return la sequenza di nucleotidi di questa struttura secondaria
     */
    public String getPrimarySequence() {
        return this.primarySequence;
    }

    /**
     * Restituisce l'insieme dei legami deboli di questa struttura secondaria.
     * 
     * @return l'insieme dei legami deboli di questa struttura secondaria
     */
    public Set<WeakBond> getBonds() {
        return this.bonds;
    }

    /**
     * Determina se questa struttura contiene pseudonodi.
     * 
     * @return true, se in questa struttura ci sono almeno due legami deboli che
     *         si incrociano, false altrimenti
     */

       public boolean isPseudoknotted() {
        for (WeakBond b : bonds){
            for(WeakBond b2: bonds){
                if(b.equals(b2)) continue; // salta il confronto tra due legami se sono lo stesso
                // una struttura secondaria presenta pseudonodi se esiste almeno una coppia di legami che si sovrappongono, cioè per cui valgono le seguenti relazioni:
                // i < i' < j < i'
                if(b.getI() < b2.getI() && b2.getI() < b.getJ() && b.getJ() < b2.getJ()) return true;
                // i' < i < j' < i
                if(b2.getI() < b.getI() && b.getI() < b2.getJ() && b2.getJ() < b.getJ()) return true;
            }
        }
        return false;
    }

    /**
     * Aggiunge un legame debole a questa struttura.
     * 
     * @param b
     *              il legame debole da aggiungere
     * @return true se il legame è stato aggiunto, false se era già presente
     * 
     * @throws NullPointerException
     *                                       se il legame passato è nullo
     * @throws IndexOutOfBoundsException
     *                                       se almeno uno uno dei due indici
     *                                       del legame debole passato esce
     *                                       fuori dai limiti della sequenza
     *                                       primaria di questa struttura
     * @throws IllegalArgumentException
     *                                       se il legame debole passato
     *                                       connette due nucleotidi a formare
     *                                       una coppia non consentita.
     */
    public boolean addBond(WeakBond b) {
        if(b == null) throw new NullPointerException("Il legame passato è nullo.");
        if(b.getI() <= 0 || b.getJ() <= 0 || b.getI() > primarySequence.length() || b.getJ() > primarySequence.length())
            throw new IndexOutOfBoundsException("Un indice (o entrambi) esce fuori dai limiti della sequenza primaria.");
        if(bonds.contains(b)) return false; // se è già contenuto restituisce false
        if(!bondIsAllowed(this.primarySequence, b)) throw new IllegalArgumentException("Legame debole non consentito.");
        bonds.add(b);
        return true;
    }

    /**
     * Restituisce il numero di legami deboli presenti in questa struttura.
     * 
     * @return il numero di legami deboli presenti in questa struttura
     */
    public int getCardinality() {
        return bonds.size();
    }

    /**
     * Restituisce una stringa contenente la rappresentazione nella notazione
     * dot-bracket di questa struttura secondaria.
     * 
     * @return una stringa contenente la rappresentazione nella notazione
     *         dot-bracket di questa struttura secondaria
     * 
     * @throws IllegalStateException
     *                                   se questa struttura secondaria contiene
     *                                   pseudonodi
     */
    public String getDotBracketNotation() {
        if(this.isPseudoknotted()) throw new IllegalArgumentException("La struttura secondaria fornita presenta pseudonodi.");
        StringBuffer buffer = new StringBuffer();
        for (int i = 0; i < primarySequence.length(); i++)
            buffer.append('.');
        for (WeakBond b: bonds) {
            buffer.setCharAt(b.getI() - 1, '(');
            buffer.setCharAt(b.getJ() - 1, ')');
        }
        for (int i = 50; i <= primarySequence.length(); i+=50)
            buffer.insert(i, '\n'); 
        return buffer.toString();
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((bonds == null) ? 0 : bonds.hashCode());
        result = prime * result
                + ((primarySequence == null) ? 0 : primarySequence.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (!(obj instanceof SecondaryStructure))
            return false;
        SecondaryStructure other = (SecondaryStructure) obj;
        if (bonds == null) {
            if (other.bonds != null)
                return false;
        } else if (!bonds.equals(other.bonds))
            return false;
        if (primarySequence == null) {
            if (other.primarySequence != null)
                return false;
        } else if (!primarySequence.equals(other.primarySequence))
            return false;
        return true;
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("{");
        Iterator<WeakBond> i = this.bonds.iterator();
        if (i.hasNext()) {
            WeakBond current = i.next();
            while (i.hasNext()) {
                WeakBond next = i.next();
                sb.append(current.toString() + ", ");
                if (!i.hasNext()) {
                    sb.append(next.toString());
                    break;
                }
                current = next;
            }
        }
        sb.append("}");
        return sb.toString();
    }

    // metodi ausiliario per valutare se un legame è consentito
    private boolean bondIsAllowed(String S, WeakBond b){
        int i = b.getI() - 1;
        int j = b.getJ() - 1;
        // legami consentiti: A-U, U-A, G-C, C-G, U-G, G-U
        if((S.charAt(i) == 'A' && S.charAt(j) == 'U') ||
                (S.charAt(i) == 'U' && S.charAt(j) == 'A') ||
                (S.charAt(i) == 'G' && S.charAt(j) == 'C') ||
                (S.charAt(i) == 'C' && S.charAt(j) == 'G') ||
                (S.charAt(i) == 'U' && S.charAt(j) == 'G') ||
                (S.charAt(i) == 'G' && S.charAt(j) == 'U'))
            return true;
        else return false;
    }

}
