package strategy4.jogo;

public class Voando implements StrategyMover {
    @Override
    public void mover(int x, int y) throws Exception {

            Thread.sleep(100); // chega mais rapido ao destino
            System.out.println("Voando");


    }
}
