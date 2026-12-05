public class Espada extends Personagem {

    public Espada() {
        super("A Espada", "Lendária Guerreira com foco no ataque.\nHabilidade: Ataque Crítico - Rodadas " +
                "vencidas com cartas de valor maior ou igual a três que o número da carta do oponente contam em dobro.\n");
    }

    // (Matheus) Diferença de números igual ou maior que 3 = Dano crítico
    public static boolean modificaRegra( Carta a, Carta b ) {
        if( a.getValor() >= b.getValor() + 3 ) {
            return true;
        }
        else {
            return false;
        }
    }

}
