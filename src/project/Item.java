package project;

/**
 * Classe base abstrata para todos os itens que podem ser distribuídos e encontrados
 * nos ambientes da casa.
 */
public abstract class Item {

    /**
     * Construtor usado pelas subclasses de Item.
     */
    protected Item() {
    }
    
    /**
     * Retorna o nome de exibição do item.
     *
     * @return Nome do item.
     */
    public abstract String getNome();

    /**
     * Executa o efeito de coleta quando o item é encontrado pelo caçador.
     *
     * @param cacador jogador que encontrou o item.
     * @return Mensagem informando o ocorrido, ou null se o item não puder ser coletado.
     */
    public abstract String serEncontrado(Cacador cacador);

    /**
     * Indica se este item é o tesouro principal do jogo.
     *
     * @return true se for o tesouro, false por padrão.
     */
    public boolean ehTesouro(){
        return false;
    }

    /**
     * Retorna a descrição formatada do item para registro no arquivo de gabarito.
     *
     * @return Texto descritivo do item para o gabarito.
     */
    public abstract String getDescricaoGabarito();
}