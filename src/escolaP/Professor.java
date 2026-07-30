package escolaP;

public class Professor extends Pessoa {

    private String especialidade;
    private boolean ativo;

    // Construtor para novos cadastros (entra ativo por padrão)
    public Professor(String nome, String cpf, String email, String especialidade) {
        super(nome, cpf, email);
        setEspecialidade(especialidade);
        this.ativo = true;
    }

    // Construtor para reconstrução via arquivo CSV
    public Professor(String nome, String cpf, String email, String especialidade, boolean ativo) {
        super(nome, cpf, email);
        setEspecialidade(especialidade);
        this.ativo = ativo;
    }

    public void setEspecialidade(String especialidade) {
        if (especialidade == null || especialidade.isEmpty()) {
            throw new IllegalArgumentException("Especialidade inválida");
        } else {
            this.especialidade = especialidade;
        }
    }

    public String getEspecialidade() {
        return this.especialidade;
    }

    public boolean isAtivo() {
        return this.ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public void inativar() {
        this.ativo = false;
    }

    @Override
    public String gerarLinha() {
        return super.gerarLinha() + ";" + this.especialidade + ";" + this.ativo;
    }

    @Override
    public String toString() {
        String status = this.ativo ? "Ativo" : "Inativo";
        return super.toString() + " | Especialidade: " + getEspecialidade() + " | Status: " + status;
    }
}