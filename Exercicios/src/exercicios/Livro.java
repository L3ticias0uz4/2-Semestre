package exercicios;

public class Livro {
	
	private String livro;
	private String Autor;
	private int numeroDePaginas;
	
	public Livro(String livro, String Autor, int numeroDePaginas) {
	this.livro = livro;
	this.Autor = Autor;
	
	setNumeroDePaginas(numeroDePaginas);
	
	}
	
	public String getLivro() {
		return livro;
	}

	public void setLivro(String livro) {
		this.livro = livro;
	}

	public String getAutor() {
		return Autor;
	}

	public void setAutor(String autor) {
		Autor = autor;
	}

	public int getNumeroDePaginas() {
		return numeroDePaginas;
	}

	public void setNumeroDePaginas(int numeroDePaginas) {
		if (numeroDePaginas < 5) {
			this.numeroDePaginas = numeroDePaginas;
			System.out.println("Número de paginas inválido! o numero não pode ser menor que 5");
		}else {
			this.numeroDePaginas = numeroDePaginas;
		}
	}
}
