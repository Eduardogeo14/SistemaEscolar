package escolaP;

public class Material {

	private String titulo;
	private String autor;
	private boolean isImpresso;

	public Material(String titulo, String autor, boolean isImpresso) {
		setTitulo(titulo);
		setAutor(autor);
		this.isImpresso = isImpresso;
	}

	public void setTitulo(String titulo) {
		if (titulo == null || titulo.isEmpty()) {
			throw new IllegalArgumentException("Título do material inválido");
		} else {
			this.titulo = titulo;
		}
	}

	public void setAutor(String autor) {
		if (autor == null || autor.isEmpty()) {
			throw new IllegalArgumentException("Autor do material inválido");
		} else {
			this.autor = autor;
		}
	}

	public void setIsImpresso(boolean isImpresso) {
		this.isImpresso = isImpresso;
	}

	public String getTitulo() {
		return this.titulo;
	}

	public String getAutor() {
		return this.autor;
	}

	public boolean isImpresso() {
		return this.isImpresso;
	}

	public String gerarLinha() {
		return this.titulo + ";" + this.autor + ";" + this.isImpresso;
	}

	@Override
	public String toString() {
		return "Material: " + getTitulo() + " | Autor: " + getAutor() + " | Impresso: " + isImpresso();
	}
}