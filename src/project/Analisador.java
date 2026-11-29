package project;
import java.util.Scanner;

/**
 * Responsável por interpretar uma linha de texto e convertê-la
 * em um objeto Comando compreensível pelo jogo.
 */
public class Analisador 
{
    private PalavrasComando palavrasDeComando;

    /**
     * Inicializa o analisador com o dicionário de comandos válidos do jogo.
     */
    public Analisador() 
    {
        palavrasDeComando = new PalavrasComando();
    }

    /**
     * Analisa uma linha de texto, separa a primeira palavra e o restante
     * do conteúdo e retorna o comando correspondente.
     *
     * @param linha texto inserido pelo jogador para ser interpretado.
     * @return Um objeto Comando contendo a ação identificada (ou null se inválida) e o seu complemento.
     */
    public Comando analisar(String linha){
        String palavra1 = null;
        String palavra2 = null;
        Scanner tokenizer = new Scanner(linha);
        if(tokenizer.hasNext()){
            palavra1 = tokenizer.next();
            if(tokenizer.hasNext()){
                palavra2 = tokenizer.nextLine().trim();
            }
        }
        if(palavrasDeComando.ehComando(palavra1)){
            return new Comando(palavra1, palavra2);
        }
        return new Comando(null, palavra2);
    }

    /**
     * Retorna todas as palavras de comando aceitas pelo jogo.
     *
     * @return String com os comandos válidos.
     */
    public String mostrarComandos(){
        return palavrasDeComando.mostrarComandos();
    }
}