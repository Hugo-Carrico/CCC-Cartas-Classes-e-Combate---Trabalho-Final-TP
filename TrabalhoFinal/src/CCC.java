import java.util.ArrayList;
import java.lang.Exception;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;

public class CCC implements Jogo {

    protected int rodadas = 0;
    protected int empates = 0;
    protected Jogador jogador1;
    protected Jogador jogador2; //(Hugo) Esses atributos criam e guardam os jogadores pra poder usar mais em baixo
    Scanner teclado = new Scanner(System.in); //(Hugo) Movi o teclado pra cá pra poder usar na classe inteira ao invés de localmente só em iniciarJogo()

    public int getRodadas() {
        return rodadas;
    }

    public boolean setRodadas(int rodadas) {
        if( rodadas > -1 ) {
            this.rodadas = rodadas;
            return true;
        }
        else {
            return false;
        }
    }

    public int getEmpates() {
        return empates;
    }

    public boolean setEmpates(int empates) {
        if( empates > -1 ) {
            this.empates = empates;
            return true;
        }
        else {
            return false;
        }
    }

    // (Matheus) Mostra regras, personagens e habilidades. Jogadores escolhem seu personagem e cria o baralho deles
    public ArrayList<Jogador> iniciarJogo() {

        rodadas = 0;
        empates = 0; //(Hugo) Zera as estatísticas de partida pra caso os jogadores decidam jogar uma nova partida

        Jogador P1 = new Jogador();
        Jogador P2 = new Jogador();
        ArrayList<Jogador> Jogadores = new ArrayList<>();
        int escolha;
        String confirmacao = "N";

        centralizarTexto();
        System.out.println("=================================================================================================================");
        centralizarTexto();
        System.out.println("| BEM VINDOS AO CCC - Cartas, Classes e Combate!                                                                |");
        centralizarTexto();
        System.out.println("| REGRAS DO JOGO:                                                                                               |");
        centralizarTexto();
        System.out.println("| - Cada jogador recebe 10 cartas, com 3 na mão por vez, com valor de 1 a 10 e um elemento: Fogo, Gelo ou Água. |");
        centralizarTexto();
        System.out.println("| - A cada rodada, cada jogador escolhe uma carta em segredo.                                                   |");
        centralizarTexto();
        System.out.println("| - Fogo vence Gelo, Gelo vence Água e Água vence Fogo.                                                         |");
        centralizarTexto();
        System.out.println("| - Com o mesmo elemento, vence o maior número. Mesmo elemento e mesmo número é empate.                         |");
        centralizarTexto();
        System.out.println("| - Quem vence a rodada ganha 1 ponto de vitória.                                                               |");
        centralizarTexto();
        System.out.println("| - Quando as cartas acabarem, vence quem tiver mais pontos.                                                    |");
        centralizarTexto();
        System.out.println("=================================================================================================================\n");
        centralizarTexto();
        System.out.println("                                        PERSONAGENS");
        System.out.println(" 1 - " + new Espada().contarHistoria());
        System.out.println(" 2 - " + new Escudo().contarHistoria());
        System.out.println(" 3 - " + new Cajado().contarHistoria());
        System.out.println("============================================================================================" +
                "================================================");

        // (Matheus) Jogador 1 escolhe seu personagem
        while( confirmacao.equals("N") ) {
            try {
                System.out.print(" Jogador 1, escolha seu personagem: ");
                escolha = teclado.nextInt();
                teclado.nextLine();
            }
            catch( InputMismatchException e1) {
                teclado.nextLine();
                System.out.println("      Escolha apenas 1, 2 ou 3!");
                continue;
            }

            if (P1.setPersonagem(escolha) == false) {
                System.out.println("      Escolha apenas 1, 2 ou 3!");
                continue;
            }

            System.out.println(" Jogador 1 escolheu personagem " + P1.getPersonagem().nome + ".\n Confirmar escolha?" +
                    " [Digite 'S'(Sim) ou 'N'(Não)]");
            confirmacao = teclado.nextLine();

            while( !confirmacao.equals("S") && !confirmacao.equals("N") ) {
                System.out.println(" Digite 'S'(Sim) ou 'N'(Não)");
                confirmacao = teclado.nextLine();
            }

            if( confirmacao.equals("S") ) {
                System.out.println( " Jogador 1: " + P1.getPersonagem().nome + " escolhido" );
            }
        }
        System.out.println("=======================================");
        confirmacao = "N";

        // (Matheus) Jogador 2 escolhe seu personagem
        while( confirmacao.equals("N") ) {
            try {
                System.out.print(" Jogador 2, escolha seu personagem: ");
                escolha = teclado.nextInt();
                teclado.nextLine();
            }
            catch(InputMismatchException e1) {
                teclado.nextLine();
                System.out.println("      Escolha apenas 1, 2 ou 3!");
                continue;
            }

            if (P2.setPersonagem(escolha) == false) {
                System.out.println("      Escolha apenas 1, 2 ou 3!");
                continue;
            }

            if ( P2.getPersonagem().getNome().equals( P1.getPersonagem().getNome() ) ) {
                System.out.println( " Escolha um personagem diferente do Jogador 1!" );
                continue;
            }

            System.out.println(" Jogador 2 escolheu personagem " + P2.getPersonagem().nome + ".\n Confirmar escolha?" +
                    " [Digite 'S'(Sim) ou 'N'(Não)]");
            confirmacao = teclado.nextLine();

            while( !confirmacao.equals("S") && !confirmacao.equals("N") ) {
                System.out.println(" Digite 'S'(Sim) ou 'N'(Não)");
                confirmacao = teclado.nextLine();
            }

            if( confirmacao.equals("S") ) {
                System.out.println(" Jogador 2: " + P2.getPersonagem().nome + " escolhido");
            }
        }
        System.out.println("=======================================");

        // (Matheus) Cria o baralho e adiciona os 2 jogadores pra lista de jogadores.
        P1.setBaralho(criarBaralho());
        Jogadores.add(P1);
        P2.setBaralho(criarBaralho());
        Jogadores.add(P2);

        P1.aplicarEstrategia(P2);
        P2.aplicarEstrategia(P1); //(Hugo) Se forem Cajado ou Escudo, aplicam suas habilidades contra seus adversários

        jogador1 = P1;
        jogador2 = P2; //(Hugo) Lembra dos jogadores criados lá no início? Agora o metodo jogarTurno() consegue usar eles pra fazer os confrontos de forma mais fácil, já que o metodo só recebia um jogador "neutro" e assim podemos diferenciar
        return Jogadores;
    }

    // (Matheus) Metodo interno, usar dentro de IniciarJogo(). Cria as cartas dos jogadores
    public ArrayList<Carta> criarBaralho() {
        ArrayList<Carta> baralho = new ArrayList<>();

        for( int i = 0; i < 10; i++ ) {
            int elemento = Jogo.criarNumeroAleatorio(1, 4);
            switch(elemento) {
                case 1:
                    baralho.add( new Carta(Jogo.criarNumeroAleatorio(1, 11), "FOGO") );
                    break;
                case 2:
                    baralho.add( new Carta(Jogo.criarNumeroAleatorio(1, 11), "GELO") );
                    break;
                case 3:
                    baralho.add( new Carta(Jogo.criarNumeroAleatorio(1, 11), "ÁGUA") );
                    break;
            }
        }

        return baralho;
    }

    public void limparTela() { //(Hugo) Pra impedir que os jogadores vejam as cartas e escolhas uns dos outros antes da rodada acabar

        for (int i = 0; i < 50; i++) {

            System.out.println();

        } //(Hugo) Originalmente só tinha o print acima, mas pesquisei como deletar do terminal (do PC, não do IntelliJ pq nn dá eu acho) e achei a solução abaixo

        System.out.print("\033[H\033[2J\033[3J"); //(Hugo) Isso faz a limpeza total do terminal através de comandos em octal, chamado "código de escape ANSI"
        System.out.flush(); //(Hugo) Isso força que a limpeza seja imediata, e não depois de um novo comando

    } //(Hugo) Essas duas ultimas linhas desse metodo só fazem algo se o jogo rodar como uma executável separada no terminal, rodando no IntelliJ elas não fazem nada, por isso mantive o print de 50 linhas se forem jogar no IntelliJ

    public void esperarEnter(String mensagem) { //(Hugo) Pede uma confirmação antes de passar a vez, pra dar tempo do jogador parar de olhar a tela e deixar o outro jogar

        System.out.println(mensagem);
        teclado.nextLine();

    }

    public void jogarTurno(Jogador jogador) {

        Jogador adversario;

        if (jogador == jogador1) {

            adversario = jogador2;

        } else {

            adversario = jogador1;

        }//(Hugo) Esse trecho acima determina quem é quem pra poder comparar as cartas
         //(Hugo) Já esse trecho abaixo permite que os jogadores escolham as suas cartas, mostrando elemento e número, e caso eles digitem um valor inválido cai numa exceção até digitar um valor valido, removendo ao fim a carta das suas mãos

        ArrayList<Carta> baralho = jogador.getBaralho();
        ArrayList<Carta> baralhoAdversario = adversario.getBaralho();

        int escolha;

        esperarEnter("\n" + jogador.getPersonagem().getNome() + ", pressione Enter para ver suas cartas...");

        System.out.println("\n" + jogador.getPersonagem().getNome() + " - Escolha sua carta:");

        for (int i = 0; i < 3; i++) {

            if( i == baralho.size()) {
                break;
            }
            else {
                System.out.printf("[%d]------+\n", i + 1);
                if (baralho.get(i).getElemento().equals("X")) {
                    System.out.printf(" |   %s   |\n", baralho.get(i).getElemento());
                } else {
                    System.out.printf(" | %s  |\n", baralho.get(i).getElemento());
                }
                System.out.printf(" |   %-2s  |\n", baralho.get(i).getValor());
                System.out.println(" |       |");
                System.out.println(" +-------+\n");
            }
        }

        if(baralho.size() > 3) {
            System.out.println("Cartas restantes: " + (baralho.size() - 3));
        }
        else {
            System.out.println("Cartas restantes: 0");
        }

        int cartasNaMao = Math.min(3, baralho.size());

        do {

            System.out.print("Digite o número da carta: ");

            try {

                escolha = teclado.nextInt();

            }

            catch (InputMismatchException e) {

                teclado.nextLine();
                escolha = 0;

            }

            if (escolha < 1 || escolha > cartasNaMao) {

                System.out.println("Escolha uma carta válida!");

            }

        } while (escolha < 1 || escolha > cartasNaMao);

        teclado.nextLine();
        limparTela();
        esperarEnter(adversario.getPersonagem().getNome() + ", pressione Enter para ver suas cartas...");

        Carta cartaJogador = baralho.remove(escolha - 1);

        System.out.println("\n" + adversario.getPersonagem().getNome() + " - Escolha sua carta:");

        for (int i = 0; i < 3; i++) {

            if(i == baralhoAdversario.size()) {
                break;
            }
            else {
                System.out.printf("[%d]------+\n", i + 1);
                if (baralhoAdversario.get(i).getElemento().equals("X")) {
                    System.out.printf(" |   %s   |\n", baralhoAdversario.get(i).getElemento());
                } else {
                    System.out.printf(" | %s  |\n", baralhoAdversario.get(i).getElemento());
                }
                System.out.printf(" |   %-2s  |\n", baralhoAdversario.get(i).getValor());
                System.out.println(" |       |");
                System.out.println(" +-------+\n");
            }
        }

        if(baralhoAdversario.size() > 3) {
            System.out.println("Cartas restantes: " + (baralhoAdversario.size() - 3));
        }
        else {
            System.out.println("Cartas restantes: 0");
        }

        int cartasNaMaoAdversario = Math.min(3, baralhoAdversario.size());

        do {

            System.out.print("Digite o número da carta: ");

            try {

                escolha = teclado.nextInt();

            }

            catch (InputMismatchException e) {

                teclado.nextLine();
                escolha = 0;

            }

            if (escolha < 1 || escolha > cartasNaMaoAdversario) {

                System.out.println("Escolha uma carta válida!");

            }

        } while (escolha < 1 || escolha > cartasNaMaoAdversario);

        teclado.nextLine();
        limparTela();

        Carta cartaAdversario = baralhoAdversario.remove(escolha - 1);

        //(Hugo) Confronto em si e exibição do vencedor abaixo
        int vitoriasJogador = jogador.getVitorias();
        int vitoriasAdversario = adversario.getVitorias();

        int resultado = Batalha.resultado(jogador, cartaJogador, adversario, cartaAdversario);

        jogador.setUltimoTurno("Não");
        adversario.setUltimoTurno("Não");

        Jogador vencedor = null;

        if (resultado != 0) {

            if (jogador.getVitorias() > vitoriasJogador) {

                vencedor = jogador;

            } else {

                vencedor = adversario;

            }

            vencedor.setUltimoTurno("Sim");

            if (resultado == -2) {

                System.out.println("\n" + vencedor.getPersonagem().getNome() + " venceu com ataque crítico!");

            } else {

                System.out.println("\n" + vencedor.getPersonagem().getNome() + " venceu!");

            }

        } else {

            empates++;
            System.out.println("\nEmpate!");

        }

        rodadas++;

        //(Hugo) Atualização de quem está ganhando e exibição das cartas jogadas
        if (jogador.getVitorias() > adversario.getVitorias()) {

            jogador.setGanhando("Sim");
            adversario.setGanhando("Não");

        } else if (jogador.getVitorias() < adversario.getVitorias()) {

            jogador.setGanhando("Não");
            adversario.setGanhando("Sim");

        } else {

            jogador.setGanhando("Não");
            adversario.setGanhando("Não");

        }

        System.out.println("\nCarta jogada: " + cartaJogador.getValor() + " (" + cartaJogador.getElemento() + ")");
        System.out.println("Carta adversária: " + cartaAdversario.getValor() + " (" + cartaAdversario.getElemento() + ")");

        pontuacao(jogador1, jogador2);

    }

    public boolean jogoAcabou() {

        return jogador1.getBaralho().isEmpty() && jogador2.getBaralho().isEmpty();

    } //(Hugo) Checa se o jogo acabou se ambas as mãos estiverem vazias

    public void mostrarVencedor() { //(Hugo) Autoexplicativo

        System.out.println("FIM DE JOGO!");

        if (jogador1.getVitorias() > jogador2.getVitorias()) {

            System.out.println("Jogador 1 (" + jogador1.getPersonagem().getNome() + ") venceu a partida!");

        } else if (jogador1.getVitorias() < jogador2.getVitorias()) {

            System.out.println("Jogador 2 (" + jogador2.getPersonagem().getNome() + ") venceu a partida!");

        } else {

            System.out.println("A partida terminou empatada!");

        }

    }

    public boolean jogarNovamente() { //(Hugo) Permite jogar mais partidas antes de fechar o programa se os jogadores desejarem

        String resposta;

        do {

            System.out.print("\nDeseja jogar outra partida? [Digite 'S'(Sim) ou 'N'(Não)]: ");
            resposta = teclado.nextLine();

        } while (!resposta.equals("S") && !resposta.equals("N"));

        return resposta.equals("S");

    }

    public void pontuacao(Jogador j1, Jogador j2) {

        System.out.println("==============================================================================================");
        System.out.println("                Personagem:  | Vitórias: | Derrotas: | Venceu Último Turno: | Está Ganhando: |");

        System.out.printf("- Jogador 1:     %8s    |    %2d     |    %2d     |          %s         |       %s      |\n",
                j1.getPersonagem().getNome(), j1.getVitorias(), j1.getDerrotas(), j1.getUltimoTurno(), j1.getGanhando());

        System.out.println("----------------------------------------------------------------------------------------------");

        System.out.printf("- Jogador 2:     %8s    |    %2d     |    %2d     |          %s         |       %s      |\n",
                j2.getPersonagem().getNome(), j2.getVitorias(), j2.getDerrotas(), j2.getUltimoTurno(), j2.getGanhando());

        System.out.println("==============================================================================================");

        System.out.println("- Partida: " + getRodadas() + " Rodadas e " + getEmpates() + " empates");
        System.out.println("==============================================================================================");

    }

    public void centralizarTexto() { // (Matheus) Apenas pra deixar o print mais curto
        System.out.print("                                                              ");
    }

}
