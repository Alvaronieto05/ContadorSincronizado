package contadorSincronizado;

public class PruebaContador {
	public static void main(String[] args) throws InterruptedException {
		Contador contador = new Contador(0);
		Thread hebra1 = new Incrementa(contador);
		Thread hebra2 = new Incrementa(contador);
		/* las dos hebras comparten el objeto contador */
		hebra1.start();
		hebra2.start();
		hebra1.join();
		hebra2.join();
		System.out.println(contador.valor());			
	}
}
