# ASDL2324 — Progetto Parte 1: AVLTree e Algoritmo di Nussinov

Progetto per il corso di **Algoritmi e Strutture Dati e Laboratorio** — Università di Camerino.  
**Autore:** Alessandro Massimo Mermali

---

## 1. Cos'è questo progetto

Il progetto è suddiviso in due parti:

1. **Parte 1 — `AVLTree`**: implementazione di un albero binario di ricerca (AVL) generico con gestione della molteplicità degli elementi.
2. **Parte 2 — `NussinovFolder` e `SecondaryStructure`**: implementazione dell'algoritmo di **Nussinov-Jacobson** tramite Programmazione Dinamica per il folding di sequenze di RNA (massimizzazione dei legami deboli senza pseudonodi).

---

## 2. Parte 1 — `AVLTree`

Un **AVLTree** è un **albero binario di ricerca (BST) autobilanciante**.

### Proprietà fondamentali
* **Proprietà BST:** per ogni nodo con chiave $x$, tutti gli elementi nel sottoalbero sinistro sono strettamente minori di $x$ e tutti quelli nel sottoalbero destro sono strettamente maggiori di $x$.
* **Invariante di bilanciamento AVL:** per ogni nodo dell'albero, il **fattore di bilanciamento** (*balance factor*), definito come:
  $$\text{BF}(n) = h(\text{sinistro}) - h(\text{destro})$$
  deve essere sempre compreso nell'intervallo $\{-1, 0, +1\}$.

Grazie a questa invariante, l'altezza dell'albero rimane sempre logaritmica rispetto al numero di nodi ($h = O(\log n)$), garantendo che ricerca, inserimento, minimo, massimo, predecessore e successore abbiano complessità temporale **$O(\log n)$** anche nel caso peggiore.

### Ribilanciamento tramite rotazioni
Quando un inserimento viola la condizione $|\text{BF}(n)| \le 1$ lungo il cammino dalla foglia inserita alla radice, l'albero viene ribilanciato tramite una o due **rotazioni** locali in tempo $O(1)$:

1. **Rotazione semplice a destra (caso Sinistra-Sinistra, $\text{BF} > 1$ e $\text{BF}(\text{left}) \ge 0$)**
2. **Rotazione semplice a sinistra (caso Destra-Destra, $\text{BF} < -1$ e $\text{BF}(\text{right}) \le 0$)**
3. **Rotazione doppia Sinistra-Destra ($\text{BF} > 1$ e $\text{BF}(\text{left}) < 0$):** rotazione a sinistra sul figlio sinistro seguita da rotazione a destra sul nodo.
4. **Rotazione doppia Destra-Sinistra ($\text{BF} < -1$ e $\text{BF}(\text{right}) > 0$):** rotazione a destra sul figlio destro seguita da rotazione a sinistra sul nodo.

---

## 3. Parte 2 — Algoritmo di Nussinov

L'**algoritmo di Nussinov-Jacobson** (1978) risolve il problema della predizione della **struttura secondaria dell'RNA** mediante **Programmazione Dinamica**.

### Il problema biologico e computazionale
Data una sequenza primaria $S$ di lunghezza $n$ composta da nucleotidi dell'alfabeto $\{\text{A}, \text{U}, \text{C}, \text{G}\}$, si vuole trovare un insieme di appaiamenti (*legami deboli*) $(i, j)$ con $1 \le i < j \le n$ che **massimizzi il numero totale di legami**, rispettando due vincoli:
1. **Basi compatibili:** sono ammessi solo gli appaiamenti Watson-Crick (`A-U`, `U-A`, `G-C`, `C-G`) e wobble (`G-U`, `U-G`).
2. **Assenza di pseudonodi (struttura annidata):** non possono esistere due legami $(i, j)$ e $(i', j')$ che si incrociano, ovvero tali che $i < i' < j < j'$. Ogni base può partecipare al più a un legame.

### Formulazione con Programmazione Dinamica
Si costruisce una matrice quadrata $M$ di dimensione $(n+1) \times (n+1)$ dove $M[i][j]$ rappresenta il **numero massimo di legami deboli** ottenibili nella sottosequenza $S[i \dots j]$.

* **Casi base:**
  $$M[i][i] = 0 \quad \text{e} \quad M[i][i-1] = 0 \quad \forall i \in \{1, \dots, n\}$$
* **Passo ricorsivo** (per sottosequenze di lunghezza crescente $\text{len} = j - i$ da $1$ a $n-1$):  
  Per calcolare $M[i][j]$ si considerano tutte le scelte ottime per la base $j$:
  $$M[i][j] = \max \begin{cases} M[i][j-1] & \text{(la base } j \text{ resta spaiata)} \\ \max\limits_{\substack{i \le k < j \\ (S[k], S[j]) \text{ consentito}}} \big(M[i][k-1] + M[k+1][j-1] + 1\big) & \text{(la base } j \text{ si appaia con } k\text{)} \end{cases}$$

### Ricostruzione della soluzione (Traceback)
Una volta riempita la matrice $M$, il valore ottimo globale è $M[1][n]$. Per ottenere effettivamente i legami della struttura secondaria (`Set<WeakBond>`), si esegue un **traceback ricorsivo** partendo da $(1, n)$:
* Se $M[i][j] = M[i+1][j]$, la base $i$ è spaiata $\rightarrow$ ricorsione su $(i+1, j)$.
* Se $M[i][j] = M[i][j-1]$, la base $j$ è spaiata $\rightarrow$ ricorsione su $(i, j-1)$.
* Se $(S[i], S[j])$ è consentito e $M[i][j] = M[i+1][j-1] + 1$, si aggiunge il legame $(i, j)$ $\rightarrow$ ricorsione su $(i+1, j-1)$.
* Altrimenti si cerca un punto di biforcazione $k$ ($i < k < j$) tale che $M[i][j] = M[i][k] + M[k+1][j]$ e si procede ricorsivamente sui due sottoproblemi indipendenti $(i, k)$ e $(k+1, j)$.

La struttura risultante può essere espressa in **notazione dot-bracket** tramite `SecondaryStructure.getDotBracketNotation()`, dove `.` indica una base spaiata, `(` l'estremo sinistro di un legame e `)` l'estremo destro.
