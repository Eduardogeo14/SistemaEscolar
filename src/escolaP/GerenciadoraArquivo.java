package escolaP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;

public class GerenciadoraArquivo {

	private final Gerenciadora gerenciadora;

	public GerenciadoraArquivo(Gerenciadora gerenciadora) {
		if (gerenciadora == null) {
			throw new IllegalArgumentException("A gerenciadora de memória não pode ser nula.");
		}
		this.gerenciadora = gerenciadora;
	}

	public void salvarTudo() {
		salvarCursos();
		salvarAlunos();
		salvarProfessores();
		salvarTurmas();
		salvarMatriculas();
	}

	private void salvarCursos() {
		Path caminho = Path.of("cursos.csv"); 
		try (BufferedWriter bw = Files.newBufferedWriter(caminho)) {
			
			bw.write("idCurso;nomeCurso;cargaHoraria;valorBase;isPresencial");
			bw.newLine();
			
			for (Turma t : gerenciadora.getTurmas()) {
				Curso c = t.getCurso();
				bw.write(c.gerarLinha());
				bw.newLine();
			}
		} catch (IOException e) {
			System.err.println("Erro ao salvar cursos: " + e.getMessage());
		}
	}

	private void salvarAlunos() {
		Path caminho = Path.of("alunos.csv");
		try (BufferedWriter bw = Files.newBufferedWriter(caminho)) {
			bw.write("nome;cpf;email;matriculaAluno");
			bw.newLine();
			
			for (Aluno a : gerenciadora.getAlunos()) {
				bw.write(a.gerarLinha()); 
				bw.newLine();
			}
		} catch (IOException e) {
			System.err.println("Erro ao salvar alunos: " + e.getMessage());
		}
	}

	private void salvarProfessores() {
		Path caminho = Path.of("professores.csv");
		try (BufferedWriter bw = Files.newBufferedWriter(caminho)) {
			
			// Atualizado para incluir a coluna "ativo" no cabeçalho
			bw.write("nome;cpf;email;especialidade;ativo");
			bw.newLine();
			
			for (Professor p : gerenciadora.getProfessores()) {
				bw.write(p.gerarLinha());
				bw.newLine();
			}
		} catch (IOException e) {
			System.err.println("Erro ao salvar professores: " + e.getMessage());
		}
	}

	private void salvarTurmas() {
		Path caminho = Path.of("turmas.csv");
		try (BufferedWriter bw = Files.newBufferedWriter(caminho)) {
			
			bw.write("idTurma;identificador;idCurso;cpfProfessor;dataInicio;dataFim;horarioInicio;horarioFim");
			bw.newLine();
			
			for (Turma t : gerenciadora.getTurmas()) {
				bw.write(t.gerarLinha());
				bw.newLine();
			}
		} catch (IOException e) {
			System.err.println("Erro ao salvar turmas: " + e.getMessage());
		}
	}

	private void salvarMatriculas() {
		Path caminho = Path.of("matriculas.csv");
		try (BufferedWriter bw = Files.newBufferedWriter(caminho)) {
			bw.write("idMatricula;cpfAluno;idTurma;dataMatricula;ativa;notaFinal;totalFaltas;situacao");
			bw.newLine();
			
			for (Matricula m : gerenciadora.getMatriculas()) {
				bw.write(m.gerarLinha()); 
				bw.newLine();
			}
		} catch (IOException e) {
			System.err.println("Erro ao salvar matrículas: " + e.getMessage());
		}
	}

	public void carregarTudo() {
		carregarCursos(); 
		carregarAlunos();
		carregarProfessores();
		carregarTurmas(); 
		carregarMatriculas();
	}

	private void carregarAlunos() {
		Path caminho = Path.of("alunos.csv");
		
		if (!Files.exists(caminho)) {
			return; 
		}

		try (BufferedReader br = Files.newBufferedReader(caminho)) {
			String linha;
			boolean primeiraLinha = true;

			while ((linha = br.readLine()) != null) {
				if (primeiraLinha) {
					primeiraLinha = false;
					continue;
				}

				String[] dados = linha.split(";");

				if (dados.length >= 4) {
					String nome = dados[0];
					String cpf = dados[1];
					String email = dados[2];
					int matricula = Integer.parseInt(dados[3]); 

					Aluno aluno = new Aluno(nome, cpf, email, matricula);
					gerenciadora.getAlunos().add(aluno); 
				}
			}
		} catch (IOException | NumberFormatException e) {
			System.err.println("Erro ao carregar alunos: " + e.getMessage());
		}
	}

	private void carregarProfessores() {
		Path caminho = Path.of("professores.csv");
		if (!Files.exists(caminho)) return;

		try (BufferedReader br = Files.newBufferedReader(caminho)) {
			br.readLine(); 
			String linha;
			while ((linha = br.readLine()) != null) {
				String[] dados = linha.split(";");
				
				if (dados.length >= 4) {
					String nome = dados[0];
					String cpf = dados[1];
					String email = dados[2];
					String especialidade = dados[3];
					
					// Lê o campo ativo se existir, se não, assume true (retrocompatibilidade)
					boolean ativo = (dados.length >= 5) ? Boolean.parseBoolean(dados[4]) : true;
					
					Professor prof = new Professor(nome, cpf, email, especialidade, ativo);
					gerenciadora.getProfessores().add(prof);
				}
			}
		} catch (Exception e) {
			System.err.println("Erro ao carregar professores: " + e.getMessage());
		}
	}

	private void carregarTurmas() {
		Path caminho = Path.of("turmas.csv");
		if (!Files.exists(caminho)) return;

		try (BufferedReader br = Files.newBufferedReader(caminho)) {
			br.readLine(); 
			String linha;
			while ((linha = br.readLine()) != null) {
				String[] dados = linha.split(";");
				
				int idTurma = Integer.parseInt(dados[0]);
				String identificador = dados[1];
				
				int idCursoSalvo = Integer.parseInt(dados[2]);
				Curso curso = gerenciadora.buscarCursoPorId(idCursoSalvo); 
				
				Professor prof = null;
				for (Professor p : gerenciadora.getProfessores()) {
					if (p.getCpf().equals(dados[3])) {
						prof = p;
						break;
					}
				}
				
				if (curso == null) {
					curso = new Curso(idCursoSalvo, 40, "Curso Não Encontrado", 500.0, true);
				}

				LocalDate inicio = LocalDate.parse(dados[4]); 
				LocalDate fim = LocalDate.parse(dados[5]);
				LocalTime horaIn = LocalTime.parse(dados[6]);
				LocalTime horaFim = LocalTime.parse(dados[7]);

				Turma turma = new Turma(idTurma, identificador, curso, prof, inicio, fim, horaIn, horaFim);
				gerenciadora.getTurmas().add(turma);
			}
		} catch (Exception e) {
			System.err.println("Erro ao carregar turmas: " + e.getMessage());
		}
	}
	
	private void carregarMatriculas() {
		Path caminho = Path.of("matriculas.csv");
		if (!Files.exists(caminho)) return;

		try (BufferedReader br = Files.newBufferedReader(caminho)) {
			br.readLine(); 
			String linha;
			while ((linha = br.readLine()) != null) {
				String[] dados = linha.split(";");
				
				int idMatricula = Integer.parseInt(dados[0]);
				
				Aluno aluno = null;
				for (Aluno a : gerenciadora.getAlunos()) {
					if (a.getCpf().equals(dados[1])) {
						aluno = a;
						break;
					}
				}
				
				Turma turma = null;
				for (Turma t : gerenciadora.getTurmas()) {
					if (t.getIdTurma() == Integer.parseInt(dados[2])) {
						turma = t;
						break;
					}
				}

				LocalDate dataMat = LocalDate.parse(dados[3]);
				boolean ativa = Boolean.parseBoolean(dados[4]);

				double notaSalva = Double.parseDouble(dados[5]);
				int faltasSalvas = Integer.parseInt(dados[6]);

				if (aluno != null && turma != null) {
					Matricula mat = new Matricula(idMatricula, aluno, turma, dataMat, ativa, notaSalva, faltasSalvas);
					
					gerenciadora.getMatriculas().add(mat);
					turma.getListaMatriculas().add(mat);
				}
			}
		} catch (Exception e) {
			System.err.println("Erro ao carregar matrículas: " + e.getMessage());
		}
	}
	
	private void carregarCursos() {
		Path caminho = Path.of("cursos.csv");
		if (!Files.exists(caminho)) return;

		try (BufferedReader br = Files.newBufferedReader(caminho)) {
			br.readLine(); 
			String linha;
			while ((linha = br.readLine()) != null) {
				String[] dados = linha.split(";");
				
				if (dados.length >= 5) {
					int idCurso = Integer.parseInt(dados[0]);
					String nomeCurso = dados[1];
					int cargaHoraria = Integer.parseInt(dados[2]);
					double valorBase = Double.parseDouble(dados[3]);
					boolean isPresencial = Boolean.parseBoolean(dados[4]);

					Curso curso = new Curso(idCurso, cargaHoraria, nomeCurso, valorBase, isPresencial);
					gerenciadora.getCursos().add(curso);
				}
			}
		} catch (Exception e) {
			System.err.println("Erro ao carregar cursos: " + e.getMessage());
		}
	}
}