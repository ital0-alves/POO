package polimorfismo;

public class mamifero extends animal {
	public String corPele;

	@Override
	public void locomover() {
		System.out.println("locomovendo");

	}

	@Override
	public void alimentar() {
		System.out.println("mamando");

	}

	@Override
	public void emitirSom() {
		System.out.println("som de mamifero");
	}
}