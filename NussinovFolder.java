/**
 * 
 */
package it.unicam.cs.asdl2324.pt1;

import java.util.HashSet;
import java.util.Set;


//ATTENZIONE: è vietato includere import a pacchetti che non siano della Java SE


/**
 * Implementazione dell'algoritmo di Nussinov-Jacobson per trovare, data una
 * sequenza di nucleotidi, una struttura secondaria senza pseudonodi che ha un
 * numero massimo di legami deboli.
 * 
 * @author Luca Tesei
 *
 */
public class NussinovFolder implements FoldingAlgorithm {

    private final String primarySequence;
    private boolean isFolded; // flag che segnala se il folding è avvenuto o meno
    private int[][] nussinovMatrix; // matrice di Nussinov
    private SecondaryStructure optimalStructure; // struttura ottimale resituita dal folder
    private int length; // lunghezza della sequenza primaria


    /**
     * Costruisce un solver che utilizza l'algoritmo di Nussinov-Jacobson.
     *
     * @param primarySequence la sequenza di nucleotidi di cui fare il
     *                        folding
     * @throws IllegalArgumentException se la primarySequence contiene dei
     *                                  codici di nucleotidi sconosciuti
     * @throws NullPointerException     se la sequenza di nucleotidi è nulla
     */
    public NussinovFolder(String primarySequence) {
        if (primarySequence == null)
            throw new NullPointerException(
                    "Tentativo di costruire un solutore Nussinov a partire da una sequenza nulla");
        String seq = primarySequence.toUpperCase().trim();
        // check bases in the primary structure - IUPAC nucleotide codes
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
        isFolded = false;
        length = primarySequence.length();
        nussinovMatrix = new int[length + 1][length + 1]; // crea la matrice di Nussinov NxN
        optimalStructure = new SecondaryStructure(primarySequence);
    }

    public String getName() {
        return "NussinovFolder";
    }

    @Override
    public String getSequence() {
        return this.primarySequence;
    }

    @Override
    public SecondaryStructure getOneOptimalStructure() {
        if (!isFolded) throw new IllegalStateException("Folding non ancora avvenuto.");
        traceback(1, length);
        return optimalStructure;
    }

    @Override
    public void fold() {
        for (int i = 0; i < length + 1; i++)
            for (int j = 0; j < length + 1; j++)
                nussinovMatrix[i][j] = -1; // inizializza l'intera matrice a -1

        for (int i = 1; i < length + 1; i++) {
            nussinovMatrix[i][i] = 0;
            nussinovMatrix[i][i - 1] = 0;
        }
        for (int len = 1; len < length; len++) { // scorre le lunghezze delle sotto-sequenze
            for (int i = 1; i < length - len + 1; i++) {
                int j = i + len;
                for (int k = i; k < j; k++) {
                    int maxBonds = -1;
                    if (bondIsAllowed(primarySequence.charAt(k - 1), primarySequence.charAt(j - 1))) { // valuta se il legame è consentito
                        maxBonds = nussinovMatrix[i][k - 1] + nussinovMatrix[k + 1][j - 1] + 1; // se lo è, il numero massimo di legami per questa sotto-sequenza è
                        // M(i,k-1) + M(k+1,j-1) + 1, cioè il numero di legami nella (i,k-1)-sequenza e nella
                        // (k+1,j-1)-sequenza, a cui aggiunge il legame k-1, j-1
                        if (maxBonds > nussinovMatrix[i][j - 1]) nussinovMatrix[i][j] = maxBonds;
                    } else nussinovMatrix[i][j] = Math.max(nussinovMatrix[i][j], nussinovMatrix[i][j - 1]);
                }
            }
        }
        isFolded = true;
    }

    @Override
    public boolean isFolded() {
        return isFolded;
    }


    // metodo ausiliario per verificare se un legame sia permesso o meno
    private boolean bondIsAllowed(char a, char b) {
        // legami consentiti: A-U, U-A, G-C, C-G, U-G, G-U
        if ((a == 'A' && b == 'U') ||
                (a == 'U' && b == 'A') ||
                (a == 'G' && b == 'C') ||
                (a == 'C' && b == 'G') ||
                (a == 'U' && b == 'G') ||
                (a == 'G' && b == 'U'))
            return true;
        else return false;
    }

    // metodo ausiliario per il traceback della matrice di Nussinov
    private void traceback(int i, int j){
        if(i>=j) return;
        if(nussinovMatrix[i][j] == nussinovMatrix[i+1][j]) // verifica se il valore è uguale a quello sottostante nella matrice di Nussinov
            traceback(i+1,j); // se i valori delle due caselle sono uguali, allora S[i] non è soggetto ad alcun legame
        else if(nussinovMatrix[i][j] == nussinovMatrix[i][j-1]) // verifica se il valore è uguale a quello alla sua sinistra nella matrice di Nussinov
            traceback(i, j-1); // se i valori delle due caselle sono uguali, allora S[j] non è soggetto ad alcun legame
        // se nessuna delle due precedenti condizioni è verificata, allora sia i che j possono potenzialmente aver formato un legame
        // verifica che il legame tra S[i] ed S[j] sia formabile
        // verifica inoltre se il valore di questa casella è uguale a quello della casella corrispondente alla sottosequenza senza i e j + 1
        else if(bondIsAllowed(primarySequence.charAt(i-1), primarySequence.charAt(j-1)) && nussinovMatrix[i][j] == nussinovMatrix[i + 1][j - 1] + 1){
            // (i,j) è un legame ottimale
            optimalStructure.addBond(new WeakBond(i, j));
            // continua il traceback sulla sottosequenza che non contiene i e j
            traceback(i+1, j-1);
        }else {
            // se nessuna delle precedenti condizioni è vera, verifica se esiste un valore k (compreso tra i e j-1) tale che M(i,j) = M(i,k) + M(k+1,i)
            for (int k = i + 1; k < j; k++) {
                if (nussinovMatrix[i][j] == nussinovMatrix[i][k] + nussinovMatrix[k + 1][j]) {
                    traceback(i, k);
                    traceback(k + 1, j);
                    break;
                }
            }
        }
    }
}