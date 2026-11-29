package project;

/**
 * Classe base abstrata para todos os itens que podem ser distribuídos e encontrados
 * nos ambientes da casa.
 */
public abstract class Item {
    
    /**
     * Retorna o nome de exibição do item.
     *
     * @return Nome do item.
     */
    public abstract String getNome();

    /**
     * Executa o efeito de recolher quando o item é encontrado pelo caçador.
     *
     * @param cacador jogador que encontrou o item.
     * @return Mensagem a informar o ocorrido, ou null se o item não puder ser recolhido.
     */
    public abstract String serEncontrado(Cacador cacador);

    /**
     * Indica se este item é o tesouro principal do jogo.
     *
     * @return true se for o tesouro.
     */
    public boolean ehTesouro(){
        return false;
    }

    /**
     * Retorna a descrição do item para registo no gabarito.
     *
     * @return Texto descritivo do item para o gabarito.
     */
    public abstract String getDescricaoGabarito();
}