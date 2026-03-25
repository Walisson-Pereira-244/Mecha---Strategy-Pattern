package strategy4.jogo;

public class Andando implements StrategyMover {
    @Override
    public void mover(int x, int y) throws Exception{

            Thread.sleep(1000); // demora mais para chegar ao destino
            System.out.println("Andando");


    }
}
