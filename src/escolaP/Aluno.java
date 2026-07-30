package escolaP;

import java.time.LocalDate;
import java.util.Random;

public class Aluno extends Pessoa {

	private int matriculaAluno;

	public Aluno(String nome, String cpf, String email) {
		super(nome, cpf, email);
		gerarMatriculaAleatoria();
	}

	// prof. Usei sobrecarga no construtor
	public Aluno(String nome, String cpf, String email, int matriculaAluno) {
		super(nome, cpf, email);
		setMatriculaAluno(matriculaAluno);
	}

	public void setMatriculaAluno(int matriculaAluno) {
		if (matriculaAluno <= 0) {
			throw new IllegalArgumentException("Matrícula inválida");
		} else {
			this.matriculaAluno = matriculaAluno;
		}
	}

	public int getMatriculaAluno() {
		return this.matriculaAluno;
	}

	private void gerarMatriculaAleatoria() {
		int anoAtual = LocalDate.now().getYear();
		Random r = new Random();
		int numeroAleatorio = r.nextInt(9000) + 1000;
		this.matriculaAluno = (anoAtual * 10000) + numeroAleatorio;
	}

	@Override
	public String gerarLinha() {
		return super.gerarLinha() + ";" + this.matriculaAluno;
	}

	@Override
	public String toString() {
		return super.toString() + " | Matrícula: " + getMatriculaAluno();
	}
}