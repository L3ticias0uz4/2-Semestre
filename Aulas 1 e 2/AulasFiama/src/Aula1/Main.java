package Aula1;

public class Main {

	public static void main(String[] args) {
	
			Pessoa p1 = new Pessoa("Adriely",13);
			

			p1.Genero ="Feminino";
			p1.Idade = 13;
			p1.Peso = 53.0;
			p1.Altura = 1.63;
			
			System.out.println(" O IMC é: " + p1.calculoImc);
			
			System.out.println(p1.toString());
			

	}

}
