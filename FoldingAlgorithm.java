package it.unicam.cs.asdl2324.pt1;

/**
 * Interfaccia per un algoritmo di folding di sequenze primarie di RNA.
 *
 * @author Luca Tesei (ricostruita dai riferimenti del progetto)
 */
public interface FoldingAlgorithm {

    /**
     * Restituisce il nome dell'algoritmo di folding.
     *
     * @return il nome dell'algoritmo
     */
    String getName();

    /**
     * Restituisce la sequenza primaria di nucleotidi su cui opera l'algoritmo.
     *
     * @return la sequenza primaria
     */
    String getSequence();

    /**
     * Esegue l'algoritmo di folding sulla sequenza primaria.
     */
    void fold();

    /**
     * Indica se il folding della sequenza è già stato eseguito.
     *
     * @return {@code true} se il folding è stato eseguito, {@code false} altrimenti
     */
    boolean isFolded();

    /**
     * Restituisce una struttura secondaria ottimale trovata dall'algoritmo.
     *
     * @return una struttura secondaria ottimale
     * @throws IllegalStateException se il folding non è ancora stato eseguito
     */
    SecondaryStructure getOneOptimalStructure();
}
