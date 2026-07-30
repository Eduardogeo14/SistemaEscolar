package escolaP;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.util.ArrayList;

public class Gerenciadora {

	private ArrayList<Matricula> matriculas;
	private ArrayList<Aluno> alunos;
	private ArrayList<Turma> turmas;
	private ArrayList<Professor> professores;
	private ArrayList<Curso> cursos;

	public Gerenciadora() {
		this.matriculas = new ArrayList<>();
		this.alunos = new ArrayList<>();
		this.turmas = new ArrayList<>();
		this.professores = new ArrayList<>();
		this.cursos = new ArrayList<>();
	}

	public void matricularAluno(String nome, String cpf, String email, int idTurma)
			throws TurmaCheiaException, HorarioConflitoException, AlunoDuplicadoException {

		Turma turmaDestino = null;
		for (Turma t : turmas) {
			if (t.getIdTurma() == idTurma) {
				turmaDestino = t;
				break;
			}
		}

		if (turmaDestino == null) {
			throw new IllegalArgumentException("Turma com ID " + idTurma + " não encontrada!");
		}

		// Instancia o Aluno deixando ele gerar a matrícula sozinho
		Aluno novoAluno = new Aluno(nome, cpf, email);

		// Chama o método de baixo passando os objetos prontos
		this.adicionarMatricula(novoAluno, turmaDestino);
	}

	public void adicionarMatricula(Aluno aluno, Turma turma)
			throws TurmaCheiaException, HorarioConflitoException, AlunoDuplicadoException {
		if (aluno == null || turma == null) {
			throw new IllegalArgumentException("Aluno ou Turma não podem ser nulos.");
		}

		if (turma.getVagasDisponiveis() <= 0) {
			throw new TurmaCheiaException("Turma cheia!");
		}

		for (Matricula m : matriculas) {
			if (m.getAluno().getCpf().equals(aluno.getCpf()) && m.isAtiva()) {
				Turma turmaExistente = m.getTurma();

				if (turmaExistente.getCurso().equals(turma.getCurso())) {
					throw new AlunoDuplicadoException("Aluno já está matriculado nesse curso/turma");
				}

				boolean conflitoData = turmaExistente.getDataInicio().isBefore(turma.getDataFim())
						&& turma.getDataInicio().isBefore(turmaExistente.getDataFim());

				boolean conflitoHorario = turmaExistente.getHorarioInicio().isBefore(turma.getHorarioFim())
						&& turma.getHorarioInicio().isBefore(turmaExistente.getHorarioFim());

				if (conflitoData && conflitoHorario) {
					throw new HorarioConflitoException("Houve um conflito de datas e horários com outra turma ativa!");
				}
			}
		}

		Matricula novaMatricula = new Matricula(aluno, turma);
		this.matriculas.add(novaMatricula);

		turma.adicionarMatricula(novaMatricula);

		// Evita duplicar o registro do Aluno na lista do sistema
		boolean encontrou = false;
		for (Aluno a : alunos) {
			if (a.getCpf().equalsIgnoreCase(aluno.getCpf())) {
				encontrou = true;
				break;
			}
		}

		if (!encontrou) {
			this.alunos.add(aluno);
		}
		System.out.println("Matrícula efetuada com sucesso!");
	}

	public void cancelarMatricula(Aluno aluno, Turma turma) {
		if (aluno == null || turma == null)
			return;

		boolean encontrou = false;
		for (Matricula m : matriculas) {
			if (m.getAluno().getCpf().equals(aluno.getCpf()) && m.getTurma().getIdTurma() == turma.getIdTurma()
					&& m.isAtiva()) {

				m.cancelarMatricula();
				encontrou = true;
				break;
			}
		}

		if (!encontrou) {
			System.out.println("Matrícula ativa não encontrada.");
		}
	}

	public void buscarPorMatrícula(int matricula) {
		boolean encontrou = false;
		System.out.println("--- Relatório de matrícula ---");

		for (Matricula m : matriculas) {
			if (m.getAluno().getMatriculaAluno() == matricula && m.isAtiva()) {
				encontrou = true;

				// Printa os dados básicos do aluno
				System.out.println(m.getAluno().toString());

				System.out.println("Turma: " + m.getTurma().getIdentificador());
				System.out.println("Nota Final: " + m.getNotaFinal());
				System.out.println("Total de Faltas: " + m.getTotalFaltas());

				System.out.printf("Frequência: %.2f%%\n", m.calcularPorcentagemPresenca());

				System.out.println("Situação: " + m.obterSituacaoAluno());

				System.out.println("---------------------------------");
			}
		}

		if (!encontrou) {
			System.out.println("Matrícula não encontrada ou encontra-se cancelada.");
		}
	}

	public void buscarAlunoPorNome(String nomeAluno) {
		boolean encontrou = false;
		System.out.println("--- Resultado da busca pelo aluno: " + nomeAluno);

		for (Matricula m : matriculas) {

			if (m.getAluno().getNome().equalsIgnoreCase(nomeAluno) && m.isAtiva()) {
				encontrou = true;

				// printa dados do aluno
				System.out.println(m.getAluno().toString());

				// printa dados da turma
				System.out.println("Vinculado à " + m.getTurma().toString());

				System.out.println("--- --- ---");
			}
		}

		if (!encontrou) {
			System.out.println("Aluno não encontrado ou sem matrículas ativas no momento.");
		}
	}

	public void listarTurmasPorProfessor(String nomeProfessor) {
		boolean encontrou = false;
		System.out.println("--- Turmas do professor: " + nomeProfessor);
		for (Turma t : turmas) {
			if (t.getProfessor().getNome().equalsIgnoreCase(nomeProfessor)) {
				encontrou = true;
				System.out.println(t.toString());
				System.out.println("--- --- ---");
			}
		}

		if (!encontrou) {
			System.out.println("Professor não encontrado");
		}
	}

	public Curso buscarCursoPorId(int idCurso) {
		for (Curso c : this.cursos) {
			if (c.getIdCurso() == idCurso) {
				return c;
			}
		}
		return null;
	}

	public void cadastrarProfessor(Professor professor) {
		if (professor == null) {
			throw new IllegalArgumentException("Professor nulo ou inválido");
		}

		for (Professor p : professores) {
			if (p.getCpf().equalsIgnoreCase(professor.getCpf())) {
				throw new IllegalArgumentException("Já existe um professor cadastrado com este CPF!");
			}
		}

		this.professores.add(professor);
		System.out.println("Professor cadastrado com sucesso!");
	}

	// Método para inativar um professor cadastrado
	public void inativarProfessor(String cpf) {
		if (cpf == null || cpf.isEmpty()) {
			throw new IllegalArgumentException("CPF inválido para inativação.");
		}

		Professor professorEncontrado = null;
		for (Professor p : professores) {
			if (p.getCpf().equals(cpf)) {
				professorEncontrado = p;
				break;
			}
		}

		if (professorEncontrado != null) {
			if (!professorEncontrado.isAtivo()) {
				System.out.println("Este professor já se encontra inativo no sistema.");
			} else {
				professorEncontrado.inativar();
				System.out.println("Professor " + professorEncontrado.getNome() + " inativado com sucesso!");
			}
		} else {
			System.out.println("Erro: Professor com CPF " + cpf + " não foi localizado.");
		}
	}

	public void criarTurmaComMaterial(String identificador, Curso curso, String cpfProfessor, LocalDate dataInicio,
			LocalDate dataFim, LocalTime horarioInicio, LocalTime horarioFim,
			String tituloMat, String autorMat, boolean impressoMat) 
			throws TurmaSemProfessorException, HorarioConflitoException {

		Professor profTurma = null;
		for (Professor p : professores) {
			if (p.getCpf().equals(cpfProfessor)) {
				profTurma = p;
				break;
			}
		}

		if (profTurma == null) {
			throw new TurmaSemProfessorException("Professor com CPF " + cpfProfessor + " não foi encontrado!");
		}

		// Valida se o professor está ativo antes de associá-lo à nova turma
		if (!profTurma.isAtivo()) {
			throw new IllegalArgumentException("Não é possível criar uma turma com um professor inativo!");
		}

		for (Turma turmaExistente : this.turmas) {
			if (turmaExistente.getProfessor().getCpf().equals(cpfProfessor)) {
				boolean conflitoData = turmaExistente.getDataInicio().isBefore(dataFim) && dataInicio.isBefore(turmaExistente.getDataFim());
				boolean conflitoHorario = turmaExistente.getHorarioInicio().isBefore(horarioFim) && horarioInicio.isBefore(turmaExistente.getHorarioFim());
				
				if (conflitoData && conflitoHorario) {
					throw new HorarioConflitoException("Erro de Agenda do Professor...");
				}
			}
		}

		curso.cadastrarMaterial(tituloMat, autorMat, impressoMat);

		Turma novaTurma = new Turma(identificador, curso, profTurma, dataInicio, dataFim, horarioInicio, horarioFim);
		this.turmas.add(novaTurma);
		System.out.println("Turma e Material adicionados com sucesso!");
	}

	public void adicionarMaterialAoCurso(int idTurma, String titulo, String autor, boolean impresso) {
		Turma turmaEncontrada = null;
		for (Turma t : turmas) {
			if (t.getIdTurma() == idTurma) {
				turmaEncontrada = t;
				break;
			}
		}

		if (turmaEncontrada != null) {
			turmaEncontrada.getCurso().cadastrarMaterial(titulo, autor, impresso);
			System.out.println("Material cadastrado com sucesso");
		} else {
			System.out.println("Turma não encontrada.");
		}
	}

	public void lancarNota(int matriculaAluno, int idTurma, double nota) {
		boolean encontrou = false;

		for (Matricula m : matriculas) {
			// Busca a matrícula ativa cruzando a matrícula do aluno E o ID da turma
			if (m.getAluno().getMatriculaAluno() == matriculaAluno && m.getTurma().getIdTurma() == idTurma
					&& m.isAtiva()) {

				m.lancarNota(nota); // Chama o método na classe Matricula
				encontrou = true;
				break;
			}
		}

		if (!encontrou) {
			System.out.println("Erro: Não foi encontrada uma matrícula ativa para o Aluno " + matriculaAluno + " nesta turma.");
		}
	}

	public void lancarFalta(int matriculaAluno, int idTurma) {
		boolean encontrou = false;

		for (Matricula m : matriculas) {
			// Busca a matrícula ativa cruzando a matrícula do aluno E o ID da turma
			if (m.getAluno().getMatriculaAluno() == matriculaAluno && m.getTurma().getIdTurma() == idTurma
					&& m.isAtiva()) {

				m.incrementarFalta(); // Chama o método que soma +1 falta na classe Matricula
				encontrou = true;
				break;
			}
		}

		if (!encontrou) {
			System.out.println("Erro: Não foi encontrada uma matrícula ativa para o Aluno " + matriculaAluno + " nesta turma.");
		}
	}

	public void exibirInformacoesProximaTurma() {
		Turma turmaMaisProxima = null;

		// Procura a turma futura com vagas disponíveis
		for (Turma t : turmas) {
			if (t.getDataInicio().isAfter(LocalDate.now()) && t.getVagasDisponiveis() > 0) {
				if (turmaMaisProxima == null || t.getDataInicio().isBefore(turmaMaisProxima.getDataInicio())) {
					turmaMaisProxima = t;
				}
			}
		}

		if (turmaMaisProxima != null) {

			Period periodo = Period.between(LocalDate.now(), turmaMaisProxima.getDataInicio());

			System.out.println("\n --- TURMA MAIS PRÓXIMA COM VAGAS ---");
			System.out.println(turmaMaisProxima);
			System.out.println("Vagas restantes: " + turmaMaisProxima.getVagasDisponiveis());
			System.out.println("Tempo restante para o início: " + periodo.getMonths() + " mês(es) e "
					+ periodo.getDays() + " dia(s).");
		} else {
			System.out.println("\nNenhuma turma futura com vagas disponíveis foi localizada no sistema.");
		}
	}

	public void listarTodasTurmasEmandamento() {
		boolean encontrou = false;
		for (Turma t : turmas) {
			if (t.getDataFim().isAfter(LocalDate.now())) {
				encontrou = true;
				System.out.println(t.toString());
			}
		}

		if (!encontrou) {
			System.out.println("Nenhuma turma em andamento encontrada");
		}
	}

	public void listarEstatisticas() {
		int turmasEmAndamento = 0;
		int turmasConcluidas = 0;
		double totalFaturamento = 0;
		int totalAlunosAtivos = 0;

		for (Turma t : turmas) {
			if (t.getDataFim().isAfter(LocalDate.now())) {
				turmasEmAndamento++;
			} else {
				turmasConcluidas++;
			}
		}

		for (Matricula m : matriculas) {
			if (m.isAtiva()) {
				totalAlunosAtivos++;

				totalFaturamento += m.getTurma().getCurso().calculaValor();
			}
		}

		System.out.println("Total de turmas em Andamento: " + turmasEmAndamento);
		System.out.println("Total de turmas concluídas: " + turmasConcluidas);
		System.out.println("Total de alunos/matrículas ativas: " + totalAlunosAtivos);
		System.out.println("Total de faturamento: R$ " + totalFaturamento);
	}

	public void buscarFaturamentoPorMes(int mes, int ano) {
		double total = 0;

		if (mes < 1 || mes > 12) {
			throw new IllegalArgumentException("Erro: Mês inválido!");
		}
		if (ano < 1980 || ano > LocalDate.now().getYear()) {
			throw new IllegalArgumentException("Erro: Ano inválido!");
		}

		System.out.println("Mês e ano válidos! Calculando faturamento...");

		for (Turma t : turmas) {
			for (Matricula m : t.getListaMatriculas()) {
				if (m.isAtiva() && m.getDataMatricula().getMonthValue() == mes
						&& m.getDataMatricula().getYear() == ano) {

					total += t.getCurso().calculaValor();
				}
			}
		}
		System.out.println("Total de faturamento do mês/ano: R$ " + total);
	}

	public ArrayList<Aluno> getAlunos() {
		return this.alunos;
	}

	public ArrayList<Professor> getProfessores() {
		return this.professores;
	}

	public ArrayList<Turma> getTurmas() {
		return this.turmas;
	}

	public ArrayList<Matricula> getMatriculas() {
		return this.matriculas;
	}

	public ArrayList<Curso> getCursos() {
		return this.cursos;
	}
}