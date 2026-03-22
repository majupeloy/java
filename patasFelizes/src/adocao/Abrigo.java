package adocao;

import java.util.ArrayList;
import java.util.List;

public class Abrigo {
    private List<Animal> animais;

    public Abrigo() {
        this.animais = new ArrayList<>();
    }

    public void adicionarAnimal(Animal animal) {
        animais.add(animal);
    }

    public Animal getAnimal(int indice) {
        return animais.get(indice);
    }

    public boolean estaVazio() {
        return animais.isEmpty();
    }

    public String listarAnimais() {
        if (estaVazio()) {
            return "Nenhum animal cadastrado.";
        }

        String retorno = "=== ANIMAIS CADASTRADOS ===\n";
        for (int i = 0; i < animais.size(); i++) {
            retorno += "Animal " + (i + 1) + "\n";
            retorno += animais.get(i).exibirDados() + "\n";
            retorno += "--------------------\n";
        }
        return retorno;
    }
}