package escolaP;

public class Pessoa {

	protected String nome;
	protected String cpf;
	protected String email;

	public Pessoa(String nome, String cpf, String email) {
		setNome(nome);
		setCpf(cpf);
		setEmail(email);
	}

	public void setNome(String nome) {
		if (nome == null || nome.isEmpty()) {
			throw new IllegalArgumentException("Nome inválido");
		} else {
			this.nome = nome;
		}
	}

	public void setCpf(String cpf) {
		if (cpf == null || cpf.isEmpty()) {
			throw new IllegalArgumentException("CPF inválido");
		} else {
			this.cpf = cpf;
		}
	}

	public void setEmail(String email) {
		if (email == null || !email.contains("@")) {
			throw new IllegalArgumentException("Email inválido");
		} else {
			this.email = email;
		}
	}

	public String getNome() {
		return this.nome;
	}

	public String getCpf() {
		return this.cpf;
	}

	public String getEmail() {
		return this.email;
	}

	public String gerarLinha() {
		return this.nome + ";" + this.cpf + ";" + this.email;
	}

	@Override
	public String toString() {
		return "Nome: " + this.nome + " | CPF: " + this.cpf + " | Email: " + this.email;
	}
}