package poo;

public class main {

	public static void main(String[] args) {
		Pincel p1 = new Pincel();
		p1.cor = "azul";
		p1.carga = 100;
		p1.setModelo("Bic");
		System.out.println(p1.getModelo());
		p1.tampada = false;
		p1.status();
		p1.destampar();
		p1.rabiscar();
		String info = p1.funcao("quadro branco");
		System.out.println(p1.funcao("Permanente"));

		Pincel p2 = new Pincel();
		//p2.modelo = "Masterprint";
		p2.cor = "Vermelha";
		p2.carga = 20;
		p2.tampada = true;
		p2.status();

	}

}
