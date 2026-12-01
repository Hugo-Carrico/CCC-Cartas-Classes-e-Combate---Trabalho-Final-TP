import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        CCC jogo = new CCC();

        do {

            ArrayList<Jogador> jogadores = jogo.iniciarJogo();

            while (!jogo.jogoAcabou()) {

                jogo.jogarTurno(jogadores.get(0));

            }

            jogo.mostrarVencedor();

        } while (jogo.jogarNovamente() == true); //(Hugo) Joga uma partida, e enquanto os jogadores não quiserem fechar o programa, as partidas continuam

        System.out.println("Obrigado por jogar!");

    }

}
