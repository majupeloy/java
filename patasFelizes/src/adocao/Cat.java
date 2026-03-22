package adocao;

public class Cat extends Animal {
    public Cat(String nome, int idade, String historicoSaude, String statusAdocao) {
        super(nome, idade, "Gato", historicoSaude, statusAdocao);
    }

    @Override
    public String emitirSom() {
        return "Miau";
    }
}