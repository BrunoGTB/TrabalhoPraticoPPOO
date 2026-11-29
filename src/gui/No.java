package gui;

/**
 * Nó usado pelo A*: guarda uma posição, o nó anterior no caminho,
 * o custo G (desde a origem) e o custo H (estimativa até o destino).
 */
public class No {

    private final Posicao posicao;
    private final No pai;

    private final int custoG;
    private final int custoH;

    /**
     * Cria um nó da busca A*.
     * @param posicao posição do mapa representada por este nó
     * @param pai nó anterior no caminho, ou null se for a origem
     * @param custoG custo do caminho desde a origem até este nó
     * @param custoH estimativa de custo deste nó até o destino
     */
    public No(Posicao posicao, No pai, int custoG, int custoH) {
        this.posicao = posicao;
        this.pai = pai;
        this.custoG = custoG;
        this.custoH = custoH;
    }

    /**
     * Retorna a posição representada por este nó.
     * @return posição do nó no mapa
     */
    public Posicao getPosicao() {
        return posicao;
    }

    /**
     * Retorna o nó anterior no caminho, usado para reconstruí-lo no final da busca.
     * @return nó pai, ou null se este nó for a origem
     */
    public No getPai() {
        return pai;
    }

    /**
     * Retorna o custo do caminho desde a origem até este nó.
     * @return custo G
     */
    public int getCustoG() {
        return custoG;
    }

    /**
     * Retorna a estimativa de custo deste nó até o destino (heurística).
     * @return custo H
     */
    public int getCustoH() {
        return custoH;
    }

    /**
     * Retorna o custo total estimado do caminho passando por este nó (G + H).
     * @return custo F
     */
    public int getCustoF() {
        return custoG + custoH;
    }
}