package strategy4.jogo;

public class Combatendo implements StrategyMover {
    @Override
    public void mover(int x, int y )throws Exception {


            Thread.sleep(2000); // demora ainda mais para chegar ao destino
            System.out.println("Combatendo");


    }
}
