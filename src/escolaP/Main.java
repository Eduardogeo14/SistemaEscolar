package escolaP;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);

		Gerenciadora gerenciadora = new Gerenciadora();
		GerenciadoraArquivo gerenciadoraArquivo = new GerenciadoraArquivo(gerenciadora);

		System.out.println("Carregando dados do sistema...");
		try {
			gerenciadoraArquivo.carregarTudo();
			System.out.println("Dados carregados com sucesso!\n");
		} catch (Exception e) {
			System.err.println("Erro: Banco de dados inicial vazio ou inacessível.");
		}

		int opcao = -1;

		do {
			System.out.println("--- SISTEMA ESCOLAR ---");
			System.out.println("1 - Cadastrar Professor");
			System.out.println("2 - Criar Nova Turma");
			System.out.println("3 - Matricular Aluno em uma Turma");
			System.out.println("4 - Cancelar Matrícula");
			System.out.println("5 - Lançar Nota");
			System.out.println("6 - Lançar Falta");
			System.out.println("7 - Buscar Relatório de Matrícula");
			System.out.println("8 - Buscar Aluno por Nome");
			System.out.println("9 - Listar Estatísticas Gerais");
			System.out.println("10 - Listar Todas as Turmas");
			System.out.println("11 - Buscar Faturamento por Mês e Ano");
			System.out.println("12 - Buscar Turmas por Professor");
			System.out.println("13 - Verificar Turma Mais Próxima e Tempo Restante");
			System.out.println("14 - Listar Turmas em Andamento");
			System.out.println("15 - Gerar Histórico Escolar em PDF (Por CPF do Aluno)");
			System.out.println("16 - Inativar Professor");
			System.out.println("0 - Salvar e Sair");
			System.out.print("Escolha uma opção: ");

			try {
				opcao = Integer.parseInt(teclado.nextLine());
			} catch (NumberFormatException e) {
				opcao = -1;
			}

			System.out.println("---------------------------------");

			switch (opcao) {
			case 1:
				System.out.println("[ NOVO PROFESSOR ]");
				System.out.print("Nome: ");
				String nomeProf = teclado.nextLine();
				System.out.print("CPF: ");
				String cpfProf = teclado.nextLine();
				System.out.print("Email: ");
				String emailProf = teclado.nextLine();
				System.out.print("Especialidade: ");
				String espProf = teclado.nextLine();

				Professor novoProf = new Professor(nomeProf, cpfProf, emailProf, espProf);

				try {
					gerenciadora.cadastrarProfessor(novoProf);
				} catch (IllegalArgumentException e) {
					System.out.println("Erro no cadastro: " + e.getMessage());
				}
				break;

			case 2:
				System.out.println("\n--- [ 2 - CRIAR NOVA TURMA ] ---");
				System.out.print("Identificador da Turma (Ex: Java-01): ");
				String idenTurma = teclado.nextLine();

				System.out.println("--- Cadastro de Curso ---");
				System.out.print("Nome do Curso: ");
				String nomeCurso = teclado.nextLine();

				System.out.print("Carga Horária (em horas): ");
				int cargaHoraria = Integer.parseInt(teclado.nextLine());

				System.out.print("Valor Base do Curso: R$ ");
				double valorBase = Double.parseDouble(teclado.nextLine());

				System.out.print("O curso é presencial? (true para Sim / false para Não): ");
				boolean presencial = Boolean.parseBoolean(teclado.nextLine());

				System.out.println("Escolha o segmento do curso:");
				System.out.println("1 - Programação / TI");
				System.out.println("2 - Idiomas");
				System.out.print("Opção: ");
				int tipoCurso = Integer.parseInt(teclado.nextLine());

				Curso curso;

				if (tipoCurso == 1) {
					System.out.print("Linguagem de Programação (Ex: Java): ");
					String linguagem = teclado.nextLine();
					curso = new CursoProgramacao(cargaHoraria, nomeCurso, valorBase, presencial, linguagem);
				} else {
					System.out.print("Nível do Curso (Básico/Intermediário/Avançado): ");
					String nivel = teclado.nextLine();
					curso = new CursoIdioma(cargaHoraria, nomeCurso, valorBase, presencial, nivel);
				}

				System.out.println("\n-- Adicionar Material ao Curso --");
				System.out.print("Título do Material: ");
				String tituloMat = teclado.nextLine();
				System.out.print("Autor do Material: ");
				String autorMat = teclado.nextLine();
				System.out.print("O material é impresso? (true/false): ");
				boolean ehImpresso = Boolean.parseBoolean(teclado.nextLine());

				System.out.print("\n CPF do Professor Responsável: ");
				String cpfProfTurma = teclado.nextLine();

				try {
					System.out.println("\n-- Datas e Horários da Turma --");
					System.out.print("Data de Início (AAAA-MM-DD): ");
					LocalDate inicio = LocalDate.parse(teclado.nextLine());
					System.out.print("Data de Término (AAAA-MM-DD): ");
					LocalDate fim = LocalDate.parse(teclado.nextLine());
					System.out.print("Horário de Início (HH:mm): ");
					LocalTime horaIn = LocalTime.parse(teclado.nextLine());
					System.out.print("Horário de Término (HH:mm): ");
					LocalTime horaFim = LocalTime.parse(teclado.nextLine());

					gerenciadora.criarTurmaComMaterial(
						idenTurma, curso, cpfProfTurma, inicio, fim, horaIn, horaFim, tituloMat, autorMat, ehImpresso
					);
				} catch (TurmaSemProfessorException e) {
					System.out.println("Erro de Negócio (Exception 1): " + e.getMessage());

				} catch (HorarioConflitoException e) {
					System.out.println("Erro de Agenda do Professor (Exception 2): " + e.getMessage());

				} catch (IllegalArgumentException e) {
					System.out.println("Erro de Validação de Dados: " + e.getMessage());

				} catch (Exception e) {
					System.out.println("Erro: Formato de dados inválido. Certifique-se de usar AAAA-MM-DD e HH:mm");
				}
				break;

			case 3:
				System.out.println("\n--- [ 3 - MATRICULAR ALUNO EM UMA TURMA ] ---");
				System.out.print("Nome do Aluno: ");
				String nomeAluno = teclado.nextLine();
				System.out.print("CPF do Aluno: ");
				String cpfAluno = teclado.nextLine();
				System.out.print("Email do Aluno: ");
				String emailAluno = teclado.nextLine();

				System.out.print("Digite o ID da Turma para realizar a matrícula: ");
				int idTurmaMatricula = Integer.parseInt(teclado.nextLine());

				try {
					gerenciadora.matricularAluno(nomeAluno, cpfAluno, emailAluno, idTurmaMatricula);
					System.out.println(" Matrícula efetuada com sucesso! ");
					System.out.println("\n--- Dados da Matrícula Recém-Criada ---");
					gerenciadora.buscarAlunoPorNome(nomeAluno);
				} catch (AlunoDuplicadoException e) {
					System.out.println("Erro de Duplicidade (Exception 3): " + e.getMessage());
				} catch (TurmaCheiaException e) {
					System.out.println("Erro de Capacidade (Exception 4): " + e.getMessage());
				} catch (HorarioConflitoException e) {
					System.out.println("Erro de Agenda do Aluno (Exception 2): " + e.getMessage());
				} catch (Exception e) {
					System.out.println("Erro ao realizar matrícula: " + e.getMessage());
				}
				break;

			case 4:
				System.out.println("[ CANCELAR MATRÍCULA ]");
				System.out.print("CPF do Aluno: ");
				String cpfCancela = teclado.nextLine();
				System.out.print("ID da Turma: ");
				int idTurmaCancela = Integer.parseInt(teclado.nextLine());

				Aluno alunoCancela = null;
				for (Aluno a : gerenciadora.getAlunos()) {
					if (a.getCpf().equals(cpfCancela)) {
						alunoCancela = a;
						break;
					}
				}

				Turma turmaCancela = null;
				for (Turma t : gerenciadora.getTurmas()) {
					if (t.getIdTurma() == idTurmaCancela) {
						turmaCancela = t;
						break;
					}
				}

				gerenciadora.cancelarMatricula(alunoCancela, turmaCancela);
				System.out.println("Matrícula alterada com sucesso.");
				break;

			case 5:
				System.out.println("[ LANÇAMENTO DE NOTAS ]");
				System.out.print("Número da Matrícula do Aluno : ");
				int matNota = Integer.parseInt(teclado.nextLine());
				System.out.print("ID da Turma: ");
				int idTurmaNota = Integer.parseInt(teclado.nextLine());
				System.out.print("Nota a ser lançada: ");
				double nota = Double.parseDouble(teclado.nextLine());

				gerenciadora.lancarNota(matNota, idTurmaNota, nota);
				break;

			case 6:
				System.out.println("[ REGISTRAR FALTA ]");
				System.out.print("Número da Matrícula do Aluno : ");
				int matFalta = Integer.parseInt(teclado.nextLine());
				System.out.print("ID da Turma: ");
				int idTurmaFalta = Integer.parseInt(teclado.nextLine());

				gerenciadora.lancarFalta(matFalta, idTurmaFalta);
				break;

			case 7:
				System.out.println("[ CONSULTAR ALUNO POR MATRÍCULA ]");
				System.out.print("Digite a Matrícula do Aluno: ");
				int matConsultada = Integer.parseInt(teclado.nextLine());
				gerenciadora.buscarPorMatrícula(matConsultada);
				break;

			case 8:
				System.out.print("Digite o nome exato do aluno para buscar as turmas dele: ");
				String nomeBusca = teclado.nextLine();
				gerenciadora.buscarAlunoPorNome(nomeBusca);
				break;

			case 9:
				System.out.println("--- INDICADORES DE DESEMPENHO DA INSTITUIÇÃO ---");
				gerenciadora.listarEstatisticas();
				break;

			case 10:
				System.out.println("--- LISTA DE TODAS AS TURMAS ---");
				for (Turma t : gerenciadora.getTurmas()) {
					System.out.println(t);
				}
				break;

			case 11:
				System.out.println("[ CONSULTAR FATURAMENTO MENSAL ]");
				System.out.print("Digite o Mês (1-12): ");
				int mes = Integer.parseInt(teclado.nextLine());
				System.out.print("Digite o Ano (AAAA): ");
				int ano = Integer.parseInt(teclado.nextLine());
				gerenciadora.buscarFaturamentoPorMes(mes, ano);
				break;

			case 12:
				System.out.println("[ BUSCAR TURMAS POR PROFESSOR ]");
				System.out.print("Digite o nome do Professor: ");
				String nomeProfessor = teclado.nextLine();
				gerenciadora.listarTurmasPorProfessor(nomeProfessor);
				break;

			case 13:
				System.out.println("[ CONSULTAR PRÓXIMA TURMA DISPONÍVEL ]");
				gerenciadora.exibirInformacoesProximaTurma();
				break;
				
			case 14: 
				System.out.println("--- LISTA DE TURMAS EM ANDAMENTO ---");
				gerenciadora.listarTodasTurmasEmandamento();
				break;

			case 15:
				System.out.println("[ GERAR HISTÓRICO ESCOLAR EM PDF ]");
				System.out.print("Digite o CPF do Aluno: ");
				String cpfHist = teclado.nextLine();

				Aluno alunoHist = null;
				for (Aluno a : gerenciadora.getAlunos()) {
					if (a.getCpf().equalsIgnoreCase(cpfHist)) {
						alunoHist = a;
						break;
					}
				}

				if (alunoHist == null) {
					System.out.println("Aluno não encontrado para o CPF informado.");
				} else {
					ArrayList<Matricula> matriculasHist = new ArrayList<>();
					for (Matricula m : gerenciadora.getMatriculas()) {
						if (m.getAluno().getCpf().equalsIgnoreCase(cpfHist)) {
							matriculasHist.add(m);
						}
					}

					if (matriculasHist.isEmpty()) {
						System.out.println("Nenhuma matrícula associada a este aluno.");
					} else {
						ImpressoraHistorico.gerarEAbrirHistorico(alunoHist, matriculasHist);
					}
				}
				break;

			case 16:
			    System.out.println("[ INATIVAR PROFESSOR ]");
			    System.out.print("Digite o CPF do Professor a ser inativado: ");
			    String cpfInativar = teclado.nextLine();
			    
			    gerenciadora.inativarProfessor(cpfInativar);
			    break;
	

			case 0:
				System.out.println("Salvando todas as listas nos arquivos CSV...");
				try {
					gerenciadoraArquivo.salvarTudo();
					System.out.println("Sistema encerrado de forma segura. Até logo!");
				} catch (Exception e) {
					System.out.println("Erro ao salvar arquivos: " + e.getMessage());
				}
				break;

			default:
				System.out.println("Opção inexistente. Tente novamente.");
			}
			System.out.println("---------------------------------\n");

		} while (opcao != 0);

		teclado.close();
	}
}