package escolaP;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Random;

public class Turma {

    private int idTurma;
    private String identificador;
    private Curso curso;
    private Professor professor;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private LocalTime horarioInicio;
    private LocalTime horarioFim;
    private ArrayList<Matricula> listaMatriculas;

    // Construtor padrão (Usa setProfessor, barrando professor inativo)
    public Turma(String identificador, Curso curso, Professor professor, LocalDate dataInicio, LocalDate dataFim,
            LocalTime horarioInicio, LocalTime horarioFim) {
        setIdentificador(identificador);
        setCurso(curso);
        setProfessor(professor);
        setDataInicio(dataInicio);
        setDataFim(dataFim);
        setHorarioInicio(horarioInicio);
        setHorarioFim(horarioFim);
        gerarIdAleatorio();
        this.listaMatriculas = new ArrayList<>();
    }

    // Construtor exclusivo para leitura do CSV (atribuição direta permite carregar histórico antigo)
    public Turma(int idTurma, String identificador, Curso curso, Professor professor, LocalDate dataInicio,
            LocalDate dataFim, LocalTime horarioInicio, LocalTime horarioFim) {
        setIdTurma(idTurma);
        setIdentificador(identificador);
        setCurso(curso);
        this.professor = professor; 
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        setHorarioInicio(horarioInicio);
        setHorarioFim(horarioFim);
        this.listaMatriculas = new ArrayList<>();
    }

    public void adicionarMatricula(Matricula novaMatricula) {
        if (novaMatricula == null) {
            throw new IllegalArgumentException("Matrícula inválida");
        }
        this.listaMatriculas.add(novaMatricula);
    }

    public int getVagasDisponiveis() {
        int capacidadeMaxima = 2; 

        int matriculasAtivas = 0;
        for (Matricula m : this.listaMatriculas) {
            if (m.isAtiva()) {
                matriculasAtivas++;
            }
        }
        return capacidadeMaxima - matriculasAtivas;
    }

    // Setters
    public void setIdTurma(int idTurma) {
        if (idTurma <= 0) {
            throw new IllegalArgumentException("ID da turma inválido");
        } else {
            this.idTurma = idTurma;
        }
    }

    public void setIdentificador(String identificador) {
        if (identificador == null || identificador.isEmpty()) {
            throw new IllegalArgumentException("Identificador inválido");
        } else {
            this.identificador = identificador;
        }
    }

    public void setCurso(Curso curso) {
        if (curso == null) {
            throw new IllegalArgumentException("Curso inválido");
        } else {
            this.curso = curso;
        }
    }

    public void setProfessor(Professor professor) {
        if (professor == null) {
            throw new IllegalArgumentException("Professor inválido");
        } else if (!professor.isAtivo()) {
            throw new IllegalArgumentException("Este professor está inativo e não pode ser vinculado a novas turmas!");
        } else {
            this.professor = professor;
        }
    }

    public void setDataInicio(LocalDate dataInicio) {
        if (dataInicio == null) {
            throw new IllegalArgumentException("Data de início inválida");
        } else {
            this.dataInicio = dataInicio;
        }
    }

    public void setDataFim(LocalDate dataFim) {
        if (dataFim == null || dataFim.isBefore(this.dataInicio)) {
            throw new IllegalArgumentException("A data de término deve ser após a data de início");
        } else {
            this.dataFim = dataFim;
        }
    }

    public void setHorarioInicio(LocalTime horarioInicio) {
        if (horarioInicio == null) {
            throw new IllegalArgumentException("Horário de início inválido");
        } else {
            this.horarioInicio = horarioInicio;
        }
    }

    public void setHorarioFim(LocalTime horarioFim) {
        if (horarioFim == null || horarioFim.isBefore(this.horarioInicio)) {
            throw new IllegalArgumentException("O horário de término deve ser após o horário de início");
        } else {
            this.horarioFim = horarioFim;
        }
    }

    private void gerarIdAleatorio() {
        Random r = new Random();
        this.idTurma = r.nextInt(10000) + 1;
    }

    // Getters
    public int getIdTurma() { return this.idTurma; }
    public String getIdentificador() { return this.identificador; }
    public Curso getCurso() { return this.curso; }
    public Professor getProfessor() { return this.professor; }
    public LocalDate getDataInicio() { return this.dataInicio; }
    public LocalDate getDataFim() { return this.dataFim; }
    public LocalTime getHorarioInicio() { return this.horarioInicio; }
    public LocalTime getHorarioFim() { return this.horarioFim; }
    public ArrayList<Matricula> getListaMatriculas() { return this.listaMatriculas; }

    public String gerarLinha() {
        return this.idTurma + ";" + this.identificador + ";" + this.curso.getIdCurso() + ";" + this.professor.getCpf()
                + ";" + this.dataInicio + ";" + this.dataFim + ";" + this.horarioInicio + ";" + this.horarioFim;
    }

    @Override
    public String toString() {
        return "Turma ID: " + getIdTurma() + " | Ref: " + getIdentificador() + " | Curso: " + curso.getNomeCurso()
                + " | Prof: " + professor.getNome() + " | Período: " + dataInicio + " até " + dataFim + " | Horário: "
                + horarioInicio + " às " + horarioFim;
    }
}