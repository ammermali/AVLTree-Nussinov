package it.unicam.cs.asdl2324.pt1;

import javax.lang.model.type.NullType;
import java.util.ArrayList;
import java.util.List;

/**
 * Un AVLTree è un albero binario di ricerca che si mantiene sempre bilanciato.
 * In questa particolare classe si possono inserire elementi ripetuti di tipo
 * {@code E} e non si possono inserire elementi {@code null}.
 * 
 * @param E
 *              il tipo degli elementi che possono essere inseriti in questo
 *              AVLTree. La classe {@code E} deve avere un ordinamento naturale
 *              definito tra gli elementi.
 * 
 * @author Alessandro Massimo Mermali
 *         alessandroma.mermali@studenti.unicam.it
 *
 */
public class AVLTree<E extends Comparable<E>> {
    private AVLTreeNode root;
    private int size;
    private int numberOfNodes;

    /**
     * Costruisce un AVLTree vuoto.
     */
    public AVLTree() {
        root = null;
        size = 0;
        numberOfNodes = 0;
    }

    /**
     * Costruisce un AVLTree che consiste solo di un nodo radice.
     * 
     * @param rootElement
     *                        l'informazione associata al nodo radice
     * @throws NullPointerException
     *                                  se l'elemento passato è null
     */
    public AVLTree(E rootElement) {
        if(rootElement == null) throw new NullPointerException("Radice nulla.");
        root = new AVLTreeNode(rootElement);
        size = 1;
        numberOfNodes = 1;
    }

    /**
     * Determina se questo AVLTree è vuoto.
     * 
     * @return true, se questo AVLTree è vuoto.
     */
    public boolean isEmpty() {
        return (this.root == null);
    }

    /**
     * Restituisce il numero di elementi contenuti in questo AVLTree. In caso di
     * elementi ripetuti essi vengono contati più volte.
     * 
     * @return il numero di elementi di tipo {@code E} presenti in questo
     *         AVLTree.
     */
    public int getSize() {
        return this.size;
    }

    /**
     * Restituisce il numero di nodi in questo AVLTree.
     * 
     * @return il numero di nodi in questo AVLTree.
     */
    public int getNumberOfNodes() {
        return this.numberOfNodes;
    }

    /**
     * Restituisce l'altezza di questo AVLTree. Se questo AVLTree è vuoto viene
     * restituito il valore -1.
     * 
     * @return l'altezza di questo AVLTree, -1 se questo AVLTree è vuoto.
     */
    public int getHeight() {
        if(root == null) return -1;
        else return root.getHeight();
    }

    /**
     * @return the root
     */
    public AVLTreeNode getRoot() {
        return root;
    }

    /**
     * @param root
     *                 the root to set
     */
    public void setRoot(AVLTreeNode root) {
        this.root = root;
    }

    /**
     * Determina se questo AVLTree è bilanciato. L'albero è bilanciato se tutti
     * i nodi hanno un fattore di bilanciamento compreso tra -1 e +1. Il fattore
     * di bilanciamento di un nodo si definisce come l'altezza del sottoalbero
     * sinistro meno l'altezza del sottoalbero destro.
     * 
     * @return true, se il fattore di bilanciamento di tutti i nodi dell'albero
     *         è compreso tra -1 e +1.
     */
    public boolean isBalanced() {
        return root.isBalanced();
    }

    /**
     * Inserisce un nuovo elemento in questo AVLTree. Se l'elemento è già
     * presente viene incrementato il suo numero di occorrenze.
     * 
     * @param el
     *               l'elemento da inserire.
     * @return il numero di confronti tra elementi della classe {@code E}
     *         effettuati durante l'inserimento
     * @throws NullPointerException
     *                                  se l'elemento {@code el} è null
     */
    public int insert(E el) {
        if (el == null) throw new NullPointerException("Elemento nullo.");
        if (root == null) {
            root = new AVLTreeNode(el);
            numberOfNodes++;
            size++;
            return 0;
        }else{
            return root.insert(el);
        }
    }
    /**
     * Determina se questo AVLTree contiene un certo elemento.
     * 
     * @param el
     *               l'elemento da cercare
     * @return true se l'elemento è presente in questo AVLTree, false
     *         altrimenti.
     * @throws NullPointerException
     *                                  se l'elemento {@code el} è null
     */
    public boolean contains(E el) {
        if(el == null) throw new NullPointerException("Elemento nullo.");
        return (root.search(el)!=null);
    }

    /**
     * Determina se un elemento è presente in questo AVLTree e ne restituisce il
     * relativo nodo.
     * 
     * @param el
     *               l'elemento da cercare
     * @return il nodo di questo AVLTree che contiene l'elemento {@code el} e la
     *         sua molteplicità, oppure {@code null} se l'elemento {@code el}
     *         non è presente in questo AVLTree.
     * @throws NullPointerException
     *                                  se l'elemento {@code el} è null
     * 
     */
    public AVLTreeNode getNodeOf(E el) {
        if(el == null) throw new NullPointerException("Elemento nullo.");
        return root.search(el);
    }

    /**
     * Determina il numero di occorrenze di un certo elemento in questo AVLTree.
     * 
     * @param el
     *               l'elemento di cui determinare il numero di occorrenze
     * @return il numero di occorrenze dell'elemento {@code el} in questo
     *         AVLTree, zero se non è presente.
     * @throws NullPointerException
     *                                  se l'elemento {@code el} è null
     */
    public int getCount(E el) {
        if(el == null) throw new NullPointerException("Elemento nullo.");
        AVLTreeNode searchedNode = root.search(el);
        if(searchedNode == null) return 0;
        else return searchedNode.count;
    }

    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        String descr = "AVLTree [root=" + root.el.toString() + ", size=" + size
                + ", numberOfNodes=" + numberOfNodes + "]\n";
        return descr + this.root.toString();
    }

    /**
     * Restituisce la lista degli elementi contenuti in questo AVLTree secondo
     * l'ordine determinato dalla visita in-order. Per le proprietà dell'albero
     * AVL la lista ottenuta conterrà gli elementi in ordine crescente rispetto
     * all'ordinamento naturale della classe {@code E}. Nel caso di elementi
     * ripetuti, essi appaiono più volte nella lista consecutivamente.
     * 
     * @return la lista ordinata degli elementi contenuti in questo AVLTree,
     *         tenendo conto della loro molteplicità.
     */
    public List<E> inOrderVisit() {
        List<E> result = new ArrayList<>();
        root.inOrder(result);
        return result;
    }

    /**
     * Restituisce l'elemento minimo presente in questo AVLTree.
     * 
     * @return l'elemento minimo in questo AVLTree, {@code null} se questo
     *         AVLTree è vuoto.
     */
    public E getMinimum() {
        if(isEmpty()) return null;
        return root.getMinimum().getEl();
    }

    /**
     * Restituisce l'elemento massimo presente in questo AVLTree.
     * 
     * @return l'elemento massimo in questo AVLTree, {@code null} se questo
     *         AVLTree è vuoto.
     */
    public E getMaximum() {
        if(isEmpty()) return null;
        return root.getMaximum().getEl();
    }

    /**
     * Restituisce l'elemento <b>strettamente</b> successore, in questo AVLTree,
     * di un dato elemento. Si richiede che l'elemento passato sia presente
     * nell'albero.
     * 
     * @param el
     *               l'elemento di cui si chiede il successore
     * @return l'elemento <b>strettamente</b> successore, rispetto
     *         all'ordinamento naturale della classe {@code E}, di {@code el} in
     *         questo AVLTree, oppure {@code null} se {@code el} è l'elemento
     *         massimo.
     * @throws NullPointerException
     *                                      se l'elemento {@code el} è null
     * @throws IllegalArgumentException
     *                                      se l'elemento {@code el} non è
     *                                      presente in questo AVLTree.
     */
    public E getSuccessor(E el) {
        if(el == null) throw new NullPointerException("Elemento nullo.");
        if(!this.contains(el)) throw new IllegalArgumentException("Elemento non presente nell'albero.");
        AVLTreeNode successor = root.search(el).getSuccessor();
        return (successor == null) ? null : successor.el;
    }

    /**
     * Restituisce l'elemento <b>strettamente</b> predecessore, in questo
     * AVLTree, di un dato elemento. Si richiede che l'elemento passato sia
     * presente nell'albero.
     * 
     * @param el
     *               l'elemento di cui si chiede il predecessore
     * @return l'elemento <b>strettamente</b> predecessore rispetto
     *         all'ordinamento naturale della classe {@code E}, di {@code el} in
     *         questo AVLTree, oppure {@code null} se {@code el} è l'elemento
     *         minimo.
     * @throws NullPointerException
     *                                      se l'elemento {@code el} è null
     * @throws IllegalArgumentException
     *                                      se l'elemento {@code el} non è
     *                                      presente in questo AVLTree.
     */
    public E getPredecessor(E el) {
        if(el == null) throw new NullPointerException("Elemento nullo.");
        if(!this.contains(el)) throw new IllegalArgumentException("Elemento non presente nell'albero.");
        AVLTreeNode predecessor = root.search(el).getPredecessor();
        return (predecessor == null) ? null : predecessor.el;
    }

    /**
     * Gli elementi di questa classe sono i nodi di un AVLTree, che è la classe
     * "involucro" della struttura dati.
     * 
     * @author Luca Tesei (Template)
     *
     */
    public class AVLTreeNode {
        // etichetta del nodo
        private E el;

        // molteplicità dell'elemento el
        private int count;

        // sottoalbero sinistro
        private AVLTreeNode left;

        // sottoalbero destro
        private AVLTreeNode right;

        // genitore del nodo, null se questo nodo è la radice dell'AVLTree
        private AVLTreeNode parent;

        // altezza del sottoalbero avente questo nodo come radice
        private int height;

        /**
         * Create an AVLTreeNode as a root leaf
         * 
         * @param el
         *               the element
         */
        public AVLTreeNode(E el) {
            this.el = el;
            this.count = 1;
            this.left = null;
            this.right = null;
            this.parent = null;
            this.height = 0;
        }

        /**
         * Create an AVLTreeNode node containing one element to be considered
         * child of the given parent.
         * 
         * @param el
         *                   the element
         * @param parent
         *                   the parent of the node
         */
        public AVLTreeNode(E el, AVLTreeNode parent) {
            this.el = el;
            this.count = 1;
            this.left = null;
            this.right = null;
            this.parent = parent;
            this.height = 0;
        }

        /**
         * Restituisce il nodo predecessore di questo nodo. Si suppone che
         * esista un nodo predecessore, cioè che questo nodo non contenga
         * l'elemento minimo del sottoalbero di cui è radice.
         * 
         * @return il nodo predecessore
         */
        public AVLTreeNode getPredecessor() {
            if(left != null) return left.getMaximum(); // se esiste un sotto-albero sinistro, cerca l'elemento massimo del sotto-albero sinistro
            AVLTreeNode currentNode = this;
            // risale l'albero finché non raggiunge un figlio della radice o un qualsiasi nodo che abbia questo nodo nel suo sotto-albero destro
            // se this si trova nel sotto-albero destro di un nodo, allora il nodo è il predecessore di this (nodo.el < this.el)
            while(currentNode.parent != null && currentNode == currentNode.parent.left)
                currentNode = currentNode.parent;
            return currentNode.parent;
        }

        /**
         * Restituisce il nodo successore di questo nodo. Si suppone che esista
         * un nodo successore, cioè che questo nodo non contenga l'elemento
         * massimo del sottoalbero di cui è radice.
         * 
         * @return il nodo successore
         */
        public AVLTreeNode getSuccessor() {
            // implementazione simmetrica a quella di getSuccessor();
            if(right != null) return right.getMinimum();
            AVLTreeNode currentNode = this;
            while(currentNode.parent != null && currentNode == currentNode.parent.right)
                currentNode = currentNode.parent;
            return currentNode.parent;
        }

        /**
         * Restituisce il nodo contenente l'elemento massimo del sottoalbero di
         * cui questo nodo è radice.
         * 
         * @return il nodo contenente l'elemento massimo del sottoalbero di cui
         *         questo nodo è radice.
         */
        public AVLTreeNode getMaximum() {
            if(right == null) return this;
            return right.getMaximum();
        }

        /**
         * Restituisce il nodo contenente l'elemento minimo del sottoalbero di
         * cui questo nodo è radice.
         * 
         * @return il nodo contenente l'elemento minimo del sottoalbero di cui
         *         questo nodo è radice.
         */
        public AVLTreeNode getMinimum() {
            if(left == null) return this;
            return left.getMinimum();
        }

        /**
         * Determina se questo è un nodo foglia.
         * 
         * @return true se questo nodo non ha figli, false altrimenti.
         */
        public boolean isLeaf() {
            return(left == null && right == null);
        }

        /**
         * Restituisce l'altezza del sottoalbero la cui radice è questo nodo.
         * 
         * @return l'altezza del sotto albero la cui radice è questo nodo.
         */
        public int getHeight() {
            return this.height;
        }

        /**
         * Aggiorna l'altezza del sottoalbero la cui radice è questo nodo
         * supponendo che l'altezza dei nodi figli sia già stata aggiornata.
         */
        public void updateHeight(){
            if(isLeaf()) setHeight(0);
            else if(left == null && right != null) setHeight(right.height + 1);
            else if(right == null && left != null) setHeight(left.height + 1);
            else setHeight(Math.max(left.height, right.height) + 1);
        }

        /**
         * Determina il fattore di bilanciamento di questo nodo. Se il nodo è
         * una foglia il fattore di bilanciamento è 0. Se il nodo ha solo il
         * figlio sinistro allora il fattore di bilanciamento è l'altezza del
         * figlio sinistro + 1. Se il nodo ha solo il figlio destro allora il
         * fattore di bilanciamento è l'altezza del figlio destro + 1,
         * moltiplicata per -1. Se il nodo ha entrambi i figli il fattore di
         * bilanciamento è l'altezza del figlio sinistro meno l'altezza del
         * figlio destro.
         * 
         * @return il fattore di bilanciamento di questo nodo.
         */
        public int getBalanceFactor() {
            int rightHeight = (right == null) ? 0 : right.height + 1;
            int leftHeight = (left == null) ? 0 : left.height + 1;
            return leftHeight - rightHeight;
        }

        /**
         * Determina se questo nodo e tutti i suoi discendenti hanno un fattore
         * di bilanciamento compreso tra -1 e 1.
         * 
         * @return true se questo nodo e tutti i suoi discendenti sono
         *         bilanciati, false altrimenti.
         */
        public boolean isBalanced() {
            // effettua una visita preorder su tutto il sotto-albero finché non trova un nodo non bilanciato
            // la visita pre-order permette di controllare prima la radice e i nodi interni, e solo in seguito le foglie
            if(Math.abs(getBalanceFactor()) > 1) return false;
            if(left != null && !left.isBalanced()) return false;
            if(right != null && !right.isBalanced()) return false;
            return true;
        }

        /**
         * @return the el
         */
        public E getEl() {
            return el;
        }

        /**
         * @param el
         *               the el to set
         */
        public void setEl(E el) {
            this.el = el;
        }

        /**
         * @return the count
         */
        public int getCount() {
            return count;
        }

        /**
         * @param count
         *                  the count to set
         */
        public void setCount(int count) {
            this.count = count;
        }

        /**
         * @return the left
         */
        public AVLTreeNode getLeft() {
            return left;
        }

        /**
         * @param left
         *                 the left to set
         */
        public void setLeft(AVLTreeNode left) {
            this.left = left;
        }

        /**
         * @return the right
         */
        public AVLTreeNode getRight() {
            return right;
        }

        /**
         * @param right
         *                  the right to set
         */
        public void setRight(AVLTreeNode right) {
            this.right = right;
        }

        /**
         * @return the parent
         */
        public AVLTreeNode getParent() {
            return parent;
        }

        /**
         * @param parent
         *                   the parent to set
         */
        public void setParent(AVLTreeNode parent) {
            this.parent = parent;
        }

        /**
         * @param height
         *                   the height to set
         */
        public void setHeight(int height) {
            this.height = height;
        }

        /*
         * (non-Javadoc)
         * 
         * @see java.lang.Object#toString()
         */
        @Override
        public String toString() {
            StringBuffer s = new StringBuffer();
            s.append("(");
            s.append(this.el);
            s.append(", ");
            if (this.left == null)
                s.append("()");
            else
                s.append(this.left.toString());
            s.append(", ");
            if (this.right == null)
                s.append("()");
            else
                s.append(this.right.toString());
            s.append(")");
            return s.toString();
        }

        /**
         * Ricerca un elemento a partire da questo nodo.
         * 
         * @param el
         *               the element to search for
         * 
         * @return the node containing the element or null if the element is not
         *         found
         */
        public AVLTreeNode search(E el) {
            // effettua una visita inorder nell'albero per cercare un nodo dal valore pari a el, se non lo trova restituisce null
            if(this.getEl().compareTo(el) > 0 && getLeft() != null) return getLeft().search(el);
            if(this.getEl().equals(el)) return this;
            if(this.getEl().compareTo(el) < 0 && getRight() != null) return getRight().search(el);
            return null;
        }

        /**
         * Inserisce un elemento nell'albero AVL a partire da questo nodo. Se
         * l'elemento è già presente ne aumenta semplicemente la molteplicità di
         * uno. Se l'elemento non è presente aggiunge un nodo nella opportuna
         * posizione e poi procede al ribilanciamento dell'albero se
         * l'inserimento del nuovo nodo provoca uno sbilanciamento in almeno un
         * nodo.
         * 
         * @param el
         *               l'elemento da inserire
         * 
         * @return il numero di confronti tra elementi della classe {@code E}
         *         effettuati durante l'inserimento.
         */


        public int insert(E el){
            int comparison = this.el.compareTo(el);
            int comparisonsCounter = 1;
            if(comparison > 0){
                if(left == null){
                    setLeft(new AVLTreeNode(el, this));
                    size++;
                    numberOfNodes++;
                }else{
                    comparisonsCounter += left.insert(el); // restituisce il numero di confronti richiesti per inserire el nel sotto-albero sinistro
                }
            }else if(comparison < 0){
                if(right == null){
                    setRight(new AVLTreeNode(el, this));
                    size++;
                    numberOfNodes++;
                }else comparisonsCounter += right.insert(el); // restituisce il numero di confronti richiesti per inserire el nel sotto-albero destro
            }else{ // this.el = el, un nodo contenente el è già presente nell'albero
                setCount(count + 1);
                size++;
                return comparisonsCounter; // il metodo insert() può terminare, non essendoci nuovi nodi non è necessario alcun bilanciamento
            }
            // se ha aggiunto un nuovo nodo, risale ricorsivamente l'albero ed esegue le seguenti istruzioni su ogni nodo tra il nuovo nodo inserito e la radice
            updateHeight();

            int balanceFactor = getBalanceFactor();
            if (balanceFactor > 1) { // l'albero è sbilanciato verso destra
                if (left.getBalanceFactor() < 0) // il sotto-albero sinistro è sbilanciato verso destra
                    rightLeftRotation(); // rotazione DS
                else rightRotation(); // rotazione DD
            }else if(balanceFactor < -1){ // l'albero è sbilanciato verso sinistra
                if (right.getBalanceFactor() > 0) // il sotto-albero destro è sbilanciato verso sinistra
                    leftRightRotation(); // rotazione SD
                else leftRotation(); // rotazione SS
            }
            return comparisonsCounter; // restituisce il numero di confronti effettuati
        }

        // sinistra-sinistra, sinistra-destra, destra-destra e destra-sinistra
        // come metodi private con gli opportuni parametri.
        private void leftRotation() {
            AVLTreeNode child = right;
            setRight(child.left);
            if (child.left != null) child.left.setParent(this);
            child.setParent(parent);
            if(parent == null) setRoot(child); // se il campo parent di this è null, allora this è la radice dell'albero. In tal caso, viene aggiornato il campo root dell'albero
            else if(this == parent.left) parent.setLeft(child);
            else parent.setRight(child);
            child.setLeft(this);
            setParent(child);
            updateHeight();
            child.updateHeight();
        }

        private void rightRotation() {
            AVLTreeNode child = left;
            setLeft(child.right);
            if (child.right != null) child.right.setParent(this);
            child.setParent(parent);
            if(parent == null) setRoot(child);
            else if(this == parent.left) parent.setLeft(child);
            else parent.setRight(child);
            child.setRight(this);
            setParent(child);
            updateHeight();
            child.updateHeight();
        }
        private void rightLeftRotation() {
            left.leftRotation();
            rightRotation();
        }

        private void leftRightRotation() {
            right.rightRotation();
            leftRotation();
        }

        // metodi privati ausiliari

        // metodo ausiliario per la visita inOrder
        private void inOrder(List<E> result) {
            if (this != null) {
                if(left!=null) left.inOrder(result);
                for (int i = 0; i < count; i++) result.add(el);
                if(right!=null) right.inOrder(result);
            }
        }
    }
}
