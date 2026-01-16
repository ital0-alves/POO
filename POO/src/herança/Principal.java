package herança;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		pessoa pess = new pessoa();
		aluno alun = new aluno();
		professor prof = new professor();
		funcionario func = new funcionario();
		Bolsista bol = new Bolsista();
		bol.pagarmensalidade();
		pess.nome = ("Aluisio");
		alun.nome = ("italo");
		prof.nome = ("Denis");
		func.nome = ("Kelvin");
		pess.idade = 20;
		alun.idade = 21;
		prof.idade = 25;
		func.idade = 30;
		pess.sexo = ("Masculino");
		alun.sexo = ("Masculino");
		prof.sexo = ("Masculino");
		func.sexo = ("Masculino");

		System.out.print(pess.nome + "-");
		System.out.print(pess.idade + "-");
		System.out.println(pess.sexo);
		
		
		System.out.print(alun.nome + "-");
		System.out.print(alun.idade + "-");
		System.out.println(alun.sexo);
		alun.matricula = 2506;
		alun.curso = "Programador de sistema";
		System.out.println(alun.matricula);
		System.out.println(alun.curso);
		alun.fazerAniversario();
		System.out.println(alun.idade);
		alun.cancelarMatricula();
		
		System.out.print(prof.nome + "-");
		System.out.print(prof.idade + "-");
		System.out.println(prof.sexo);
		
		System.out.print(func.nome + "-");
		System.out.print(func.idade + "-");
		System.out.println(func.sexo);

	}

}
