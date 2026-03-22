package adocao;

public class Dog extends Animal {
    public Dog(String nome, int idade, String historicoSaude, String statusAdocao) {
        super(nome, idade, "Cachorro", historicoSaude, statusAdocao);
    }

    @Override
    public String emitirSom() {
        return "Au au";
    }
}
