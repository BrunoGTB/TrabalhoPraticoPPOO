package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.Timer;

/**
 * Controla a animação passo a passo do deslocamento do jogador no mapa
 * utilizando um temporizador Swing e um algoritmo de busca de caminho.
 */
public class AnimadorJogador implements ActionListener{
    private static final int INTERVALO_MS = 100;
    private final Jogador jogador;
    private final BuscaCaminho buscaCaminho;
    private final PainelMapa painel;
    private final JanelaJogo janela;
    private final Timer timer;
    private List<Posicao> caminho;
    private int indice;

    /**
     * Cria um animador configurado para mover o jogador e atualizar a interface gráfica.
     *
     * @param jogador representação gráfica do jogador no mapa.
     * @param buscaCaminho algoritmo usado para calcular a rota até o destino.
     * @param painel painel onde o mapa e o jogador são redesenhados.
     * @param janela janela principal notificada ao término da animação.
     */
    public AnimadorJogador(Jogador jogador, BuscaCaminho buscaCaminho, PainelMapa painel, JanelaJogo janela){
        this.jogador = jogador;
        this.buscaCaminho = buscaCaminho;
        this.painel = painel;
        this.janela = janela;
        timer = new Timer(INTERVALO_MS, this);
    }

    /**
     * Calcula o caminho da posição atual do jogador até o destino e inicia a animação.
     * Caso não haja rota encontrada, move o jogador diretamente para o destino.
     *
     * @param destino posição alvo no mapa para onde o jogador deve ir.
     */
    public void animar(Posicao destino){
        caminho = buscaCaminho.encontrarCaminho(jogador.getPosicaoOrigem(), destino);
        indice = 0;
        if(caminho.isEmpty()){
            jogador.moverPara(destino);
            painel.repaint();
            janela.animacaoConcluida();
            return;
        }
        timer.start();
    }

    @Override 
    public void actionPerformed(ActionEvent e){
        if(indice >= caminho.size()){
            timer.stop();
            janela.animacaoConcluida();
            return;
        }
        jogador.moverPara(caminho.get(indice));
        indice++;
        painel.repaint();
    }
}