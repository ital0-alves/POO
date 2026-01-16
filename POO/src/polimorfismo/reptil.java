package polimorfismo;

public class reptil extends animal {
	public String corEscama;

	@Override
	public void locomover() {
		System.out.println("Rastejando");

	}

	@Override
	public void alimentar() {
		System.out.println("Comendo vegetal");

	}

	@Override
	public void emitirSom() {
		System.out.println("Som de réptil");

	}

}
