package strategy4;

import strategy4.jogo.Andando;
import strategy4.jogo.Combatendo;
import strategy4.jogo.Mecha;
import strategy4.jogo.Voando;

public class Jogo {

	public static void main(String[] args) throws Exception {
		System.out.println("Iniciou");
		
		Mecha m1 = new Mecha(1);
		m1.mover(10, 30,new Andando());
		m1.mover(30, 50,new Combatendo());
		

		
		m1.mover(40, 80, new Combatendo());
		m1.mover(20, 10,new Voando());
		



	}

}
