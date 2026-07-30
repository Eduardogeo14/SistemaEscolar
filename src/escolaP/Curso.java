package escolaP; 

import java.util.ArrayList;
import java.util.Random;

public class Curso {

	protected int idCurso;
	protected int cargaHoraria;
	protected String nomeCurso;
	protected double valorBase;
	protected boolean isPresencial;
	protected ArrayList<Material> lista;

	public Curso(int cargaHoraria, String nomeCurso, double valorBase, boolean isPresencial) {
		setCargaHoraria(cargaHoraria);
		setNomeCurso(nomeCurso);
		setValorBase(valorBase);
		gerarIdAleatorio();
		this.lista = new ArrayList<Material>();
		this.isPresencial = isPresencial;
	}

	public Curso(int idCurso, int cargaHoraria, String nomeCurso, double valorBase, boolean isPresencial) {
		setIdCurso(idCurso);
		setCargaHoraria(cargaHoraria);
		setNomeCurso(nomeCurso);
		setValorBase(valorBase);
		this.lista = new ArrayList<Material>();
		this.isPresencial = isPresencial;
	}

	public void cadastrarMaterial(String titulo, String autor, boolean isImpresso) {
		Material novoMaterial = new Material(titulo, autor, isImpresso);
		this.lista.add(novoMaterial);
	}

	// setters

	public void setIdCurso(int idCurso) {
		if (idCurso <= 0) {
			throw new IllegalArgumentException("ID do curso inválido");
		} else {
			this.idCurso = idCurso;
		}
	}

	public void setCargaHoraria(int cargaHoraria) {
		if (cargaHoraria <= 0) {
			throw new IllegalArgumentException("Carga horária inválida");
		} else {
			this.cargaHoraria = cargaHoraria;
		}
	}

	public void setNomeCurso(String nomeCurso) {
		if (nomeCurso == null || nomeCurso.isEmpty()) {
			throw new IllegalArgumentException("Nome do curso Inválido");
		} else {
			this.nomeCurso = nomeCurso;
		}
	}

	public void setValorBase(double valorBase) {
		if (valorBase <= 0) {
			throw new IllegalArgumentException("Valor inválido");
		} else {
			this.valorBase = valorBase;
		}
	}

	public double calculaValor() {
		double total = this.valorBase;

		if (getIsPresencial()) {
			total = total + 150; // se for presecial tem acréscimo de R$ 150,00
		}

		for (Material m : lista) {
			if (m.isImpresso()) {
				total = total * 1.10; // se o material for impresso tem acrésc. de 10%
			}
		}
		return total;
	}

	private void gerarIdAleatorio() {
		Random r = new Random();
		this.idCurso = r.nextInt(10000) + 1;
	}

	// getters

	public String getNomeCurso() {
		return this.nomeCurso;
	}

	public int getCargaHoraria() {
		return this.cargaHoraria;
	}

	public int getIdCurso() {
		return this.idCurso;
	}

	public boolean getIsPresencial() {
		return this.isPresencial;
	}

	public ArrayList<Material> getLista() {
		return this.lista;
	}

	public String gerarLinha() {
		return this.idCurso + ";" + this.nomeCurso + ";" + this.cargaHoraria + ";" + this.valorBase + ";"
				+ this.isPresencial;
	}

	@Override
	public String toString() {
		return "Curso: " + getNomeCurso() + " | Carga Horária: " + getCargaHoraria() + "hs | Valor: R$ "
				+ String.format("%.2f", calculaValor()) + " | ID Curso: " + getIdCurso() + " | Presencial: "
				+ getIsPresencial();
	}
}