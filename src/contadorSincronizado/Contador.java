package contadorSincronizado;

public class Contador {
	private long cuenta; /* estado */
	public Contador (long valorInicial) {
		cuenta = valorInicial;
	}
	public synchronized void incrementar () {
		cuenta++; /* modifica el estado */
	}
	public synchronized long valor () { /* devuelve el valor */
		return cuenta;
	}	
}

