package escolaP;

public class CursoProgramacao extends Curso {

	private String linguagemProgramacao;

	public CursoProgramacao(int cargaHoraria, String nomeCurso, double valorBase, boolean isPresencial,
			String linguagemProgramacao) {
		super(cargaHoraria, nomeCurso, valorBase, isPresencial);
		setLinguagemProgramacao(linguagemProgramacao);
	}

	public CursoProgramacao(int idCurso, int cargaHoraria, String nomeCurso, double valorBase, boolean isPresencial,
			String linguagemProgramacao) {
		super(idCurso, cargaHoraria, nomeCurso, valorBase, isPresencial);
		setLinguagemProgramacao(linguagemProgramacao);
	}

	public void setLinguagemProgramacao(String linguagemProgramacao) {
		if (linguagemProgramacao == null || linguagemProgramacao.isEmpty()) {
			throw new IllegalArgumentException("Linguagem de programação inválida");
		} else {
			this.linguagemProgramacao = linguagemProgramacao;
		}
	}

	public String getLinguagemProgramacao() {
		return this.linguagemProgramacao;
	}

	@Override
	public double calculaValor() {
		double total = 0;
		total = super.calculaValor() * 1.05; // curso de programação tem 5% a mais no valor
		return total;
	}

	@Override
	public String gerarLinha() {
		return super.gerarLinha() + ";" + this.linguagemProgramacao;
	}

	@Override
	public String toString() {
		return super.toString() + " | Linguagem de programação: " + getLinguagemProgramacao();
	}
}