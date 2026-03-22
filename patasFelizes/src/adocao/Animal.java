package adocao;

public abstract class Animal {
    private String nome;
    private int idade;
    private String especie;
    private String historicoSaude;
    private String statusAdocao;

    public Animal(String nome, int idade, String especie, String historicoSaude, String statusAdocao) {
        this.nome = nome;
        this.idade = idade;
        this.especie = especie;
        this.historicoSaude = historicoSaude;
        this.statusAdocao = statusAdocao;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getEspecie() {
        return especie;
    }

    public String getHistoricoSaude() {
        return historicoSaude;
    }

    public String getStatusAdocao() {
        return statusAdocao;
    }

    public void setHistoricoSaude(String historicoSaude) {
        this.historicoSaude = historicoSaude;
    }

    public void setStatusAdocao(String statusAdocao) {
        this.statusAdocao = statusAdocao;
    }

    public abstract String emitirSom();

    public String exibirDados() {
        return "Nome: " + nome
                + "\nIdade: " + idade
                + "\nEspecie: " + especie
                + "\nHistorico de saude: " + historicoSaude
                + "\nStatus de adocao: " + statusAdocao
                + "\nSom: " + emitirSom();
    }
}