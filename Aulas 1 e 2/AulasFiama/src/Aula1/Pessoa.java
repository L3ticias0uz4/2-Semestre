package Aula1;

public class Pessoa {

		public String Nome;
		public int Idade;
		public String Genero;
		public Double Peso;
		double Altura;
		public String getNome() {
			return Nome;
		}
		public void setNome(String nome) {
			Nome = nome;
		}
		public int getIdade() {
			return Idade;
		}
		public void setIdade(int idade) {
			Idade = idade;
		}
		public String getGenero() {
			return Genero;
		}
		public void setGenero(String genero) {
			Genero = genero;
		}
		public Double getPeso() {
			return Peso;
		}
		public void setPeso(Double peso) {
			Peso = peso;
		}
		public double getAltura() {
			return Altura;
		}
		public void setAltura(double altura) {
			Altura = altura;
		}
		public String getCalculoImc() {
			return calculoImc;
		}
		public void setCalculoImc(String calculoImc) {
			this.calculoImc = calculoImc;
		}
		public String calculoImc;
		

		
		public Pessoa(String Nome, int Idade) {
			
			this.Nome = Nome;
			this.Idade = Idade;
			
		}
		public double calculoImc() {
		
		return Peso / (Altura * Altura);
		
   }
	
		public Pessoa(String nome, int idade, String genero, Double peso, double altura) {
			Nome = nome;
			Idade = idade;
			Genero = genero;
			Peso = peso;
			Altura = altura;
			
			
		}
		@Override
		public String toString() {
			return "Pessoa [Nome=" + Nome + ", Idade=" + Idade + ", Genero=" + Genero + ", Peso=" + Peso + ", Altura="
					+ Altura + "]";
		}
}
