package escolaP;

import java.time.LocalDate;
import java.util.Random;
import java.time.temporal.ChronoUnit;

public class Matricula {

	private int idMatricula;
	private Aluno aluno;
	private Turma turma;
	private LocalDate dataMatricula;
	private boolean ativa;

	private double notaFinal;
	private int totalFaltas;

	public Matricula(Aluno aluno, Turma turma) {
		setAluno(aluno);
		setTurma(turma);
		gerarIdAleatorio();
		this.dataMatricula = LocalDate.now();
		this.ativa = true; // Toda matrícula nova começa como verdadeira (true)
		this.notaFinal = 0.0; // Começa com nota zero
		this.totalFaltas = 0; // Começa com zero faltas
	}

	public Matricula(int idMatricula, Aluno aluno, Turma turma, LocalDate dataMatricula, boolean ativa,
			double notaFinal, int totalFaltas) {
		setIdMatricula(idMatricula);
		setAluno(aluno);
		setTurma(turma);
		this.dataMatricula = dataMatricula;
		this.ativa = ativa;
		setNotaFinal(notaFinal);
		setTotalFaltas(totalFaltas);
	}

	public void lancarNota(double nota) {
		setNotaFinal(nota);
		System.out.println("Nota " + nota + " lançada para o aluno " + aluno.getNome());
	}

	public void incrementarFalta() {
		this.totalFaltas++;
		System.out.println("Falta adicionada! Total de faltas atual: " + this.totalFaltas);
	}

	public double calcularPorcentagemPresenca() {
		if (this.turma.getDataInicio() == null || this.turma.getDataFim() == null) {
			return 0.0;
		}

		long diasTotaisCorridos = ChronoUnit.DAYS.between(this.turma.getDataInicio(), this.turma.getDataFim()) + 1;
		int diasTotais = (int) diasTotaisCorridos;

		if (diasTotais <= 0)
			return 0.0;

		int diasPresente = diasTotais - this.totalFaltas;
		return ((double) diasPresente / diasTotais) * 100.0;
	}

	public String obterSituacaoAluno() {
		if (!this.ativa) {
			return "MATRÍCULA CANCELADA";
		}

		if (java.time.LocalDate.now().isBefore(this.turma.getDataFim())) {
			return "EM ANDAMENTO";
		}

		double frequencia = calcularPorcentagemPresenca();

		if (this.notaFinal >= 7.0 && frequencia >= 75.0) {
			return "APROVADO";
		} else if (frequencia < 75.0) {
			return "REPROVADO POR FREQUÊNCIA";
		} else {
			return "REPROVADO POR NOTA";
		}
	}

	public void setNotaFinal(double notaFinal) {
		if (notaFinal < 0 || notaFinal > 10) {
			throw new IllegalArgumentException("A nota deve ser entre 0.0 e 10.0");
		}
		this.notaFinal = notaFinal;
	}

	public void setTotalFaltas(int totalFaltas) {
		if (totalFaltas < 0) {
			throw new IllegalArgumentException("Quantidade de faltas não pode ser negativa");
		}
		this.totalFaltas = totalFaltas;
	}

	public void setIdMatricula(int idMatricula) {
		if (idMatricula <= 0) {
			throw new IllegalArgumentException("ID de matrícula inválido");
		} else {
			this.idMatricula = idMatricula;
		}
	}

	public void setAluno(Aluno aluno) {
		if (aluno == null) {
			throw new IllegalArgumentException("Aluno inválido");
		} else {
			this.aluno = aluno;
		}
	}

	public void setTurma(Turma turma) {
		if (turma == null) {
			throw new IllegalArgumentException("Turma inválida");
		} else {
			this.turma = turma;
		}
	}

	public void cancelarMatricula() {
		this.ativa = false;
	}

	public void ativarMatricula() {
		this.ativa = true;
	}

	private void gerarIdAleatorio() {
		Random r = new Random();
		this.idMatricula = r.nextInt(10000) + 1;
	}

	public int getIdMatricula() {
		return this.idMatricula;
	}

	public Aluno getAluno() {
		return this.aluno;
	}

	public Turma getTurma() {
		return this.turma;
	}

	public LocalDate getDataMatricula() {
		return this.dataMatricula;
	}

	public boolean isAtiva() {
		return this.ativa;
	}

	public double getNotaFinal() {
		return this.notaFinal;
	}

	public int getTotalFaltas() {
		return this.totalFaltas;
	}

	public String gerarLinha() {
		return this.idMatricula + ";" + this.aluno.getCpf() + ";" + this.turma.getIdTurma() + ";" + this.dataMatricula
				+ ";" + this.ativa + ";" + this.notaFinal + ";" + this.totalFaltas + ";" + obterSituacaoAluno();
	}

	@Override
	public String toString() {
		return "Matrícula ID: " + getIdMatricula() + " | Aluno: " + aluno.getNome() + " | Turma: "
				+ turma.getIdentificador() + " | Nota: " + notaFinal + " | Faltas: " + totalFaltas
				+ String.format(" | Frequência: %.1f%%", calcularPorcentagemPresenca()) + " | Situação: "
				+ obterSituacaoAluno();
	}
}