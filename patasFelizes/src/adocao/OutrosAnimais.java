package adocao;

public class OutrosAnimais extends Animal {
    public OutrosAnimais(String nome, int idade, String especie, String historicoSaude, String statusAdocao) {
        super(nome, idade, especie, historicoSaude, statusAdocao);
    }

    @Override
    public String emitirSom() {
        return "Som nao definido";
    }
}