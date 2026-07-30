package escolaP;

public class CursoIdioma extends Curso {

	private String nivel;

	public CursoIdioma(int cargaHoraria, String nomeCurso, double valorBase, boolean isPresencial, String nivel) {
		super(cargaHoraria, nomeCurso, valorBase, isPresencial);
		setNivel(nivel);
	}

	public CursoIdioma(int idCurso, int cargaHoraria, String nomeCurso, double valorBase, boolean isPresencial,
			String nivel) {
		super(idCurso, cargaHoraria, nomeCurso, valorBase, isPresencial);
		setNivel(nivel);
	}

	public void setNivel(String nivel) {
		if (nivel == null) {
			throw new IllegalArgumentException("Nível não pode ser nulo");
		}

		if (nivel.equalsIgnoreCase("Basico") || nivel.equalsIgnoreCase("Intermediario")
				|| nivel.equalsIgnoreCase("Avançado")) {
			this.nivel = nivel;
		} else {
			throw new IllegalArgumentException("Nível inválido");
		}
	}

	public String getNivel() {
		return this.nivel;
	}

	@Override
	public double calculaValor() {
		double total = 0;

		if (getNivel().equalsIgnoreCase("Basico")) {
			total = super.calculaValor() * 0.90; // desconto para nível básico
		} else if (getNivel().equalsIgnoreCase("Intermediario")) {
			total = super.calculaValor() * 1.05;
		} else {
			total = super.calculaValor() * 1.10;
		}
		return total;
	}

	@Override
	public String gerarLinha() {
		return super.gerarLinha() + ";" + this.nivel;
	}

	@Override
	public String toString() {
		return super.toString() + " | Nivel: " + getNivel();
	}
}