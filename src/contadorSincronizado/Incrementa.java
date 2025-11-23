package contadorSincronizado;

public class Incrementa extends Thread{
	Contador contador;
	public Incrementa (Contador c) {
		contador = c;
	}
	public void run() {
		for(int i= 0;i<10000;i++)
			contador.incrementar();
	}
}
