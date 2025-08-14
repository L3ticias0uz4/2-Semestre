package Aula2;

public class Frutas {
	
		String Nome;
		double Peso;
		String Cor;
		String Nutrientes;
		
		public Frutas(String Nome, Double Peso) {
		
			this.Peso = Peso;
			this.Nome = Nome;
			
}

		public Frutas() {
			super();
			
		}

		public Frutas(String nome, String cor) {
			super();
			Nome = nome;
			Cor = cor;
		}

    }