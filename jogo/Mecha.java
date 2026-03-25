package strategy4.jogo;

public class Mecha {

	private int modo = 2;

    public Mecha(int modo) {
        this.modo = modo;
    }
	public void mover(int x, int y,StrategyMover mover) throws Exception {
		mover.mover(x,y);
	}
	
	public void entrarModoVoo() {
		this.modo = 1;
	}
	
	public void entrarModoAndar() {
		this.modo = 2;
	}
	
	public void entrarModoCombate() {
		this.modo = 3;
	}
	
}
