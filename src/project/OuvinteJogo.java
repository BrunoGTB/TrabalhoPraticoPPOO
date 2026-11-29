package project;

/**
 * Interface ouvinte para receber notificações sobre eventos e mudanças
 * de estado ocorridos durante a partida do jogo.
 */
public interface OuvinteJogo {

    /**
     * Notifica o ouvinte para exibir uma mensagem textual ao jogador.
     *
     * @param texto conteúdo da mensagem a ser apresentada.
     */
    void exibirMensagem(String texto);

    /**
     * Notifica que o caçador se deslocou de um ambiente para outro.
     *
     * @param origem ambiente de onde o caçador saiu.
     * @param destino ambiente em que o caçador entrou.
     */
    void cacadorMoveu(Ambiente origem, Ambiente destino);

    /**
     * Notifica que houve atualização no estado atual do caçador (como tentativas,
     * dicas coletadas ou durabilidade da chave).
     *
     * @param cacador instância atualizada do jogador.
     */
    void estadoAtualizado(Cacador cacador);

    /**
     * Notifica que a partida foi encerrada (por vitória, derrota ou saída).
     */
    void jogoEncerrado();
}