package tela;

import java.util.Scanner;

import adocao.Abrigo;
import adocao.Animal;
import adocao.Cat;
import adocao.Dog;
import adocao.OutrosAnimais;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Abrigo abrigo = new Abrigo();
        int opt;

        do {
            System.out.println("=== Sistema do Abrigo Patas Felizes ===");
            System.out.println("1 - Cadastrar Dog");
            System.out.println("2 - Cadastrar Cat");
            System.out.println("3 - Cadastrar outro animal");
            System.out.println("4 - Listar animais");
            System.out.println("0 - Sair");
            System.out.print("Digite sua opcao: ");

            opt = Integer.parseInt(sc.nextLine());

            if (opt >= 1 && opt <= 3) {
                Animal animal = cadastrarAnimal(sc, opt);
                abrigo.adicionarAnimal(animal);
                System.out.println("Animal cadastrado com sucesso.\n");
            } else if (opt == 4) {
                System.out.println(abrigo.listarAnimais());
            } else if (opt != 0) {
                System.out.println("Opcao invalida.\n");
            }
        } while (opt != 0);

        sc.close();
    }

    private static Animal cadastrarAnimal(Scanner sc, int opt) {
        System.out.print("Digite o nome do animal: ");
        String nome = sc.nextLine();

        System.out.print("Digite a idade: ");
        int idade = Integer.parseInt(sc.nextLine());

        System.out.print("Digite o historico de saude: ");
        String historicoSaude = sc.nextLine();

        System.out.print("Digite o status de adocao: ");
        String statusAdocao = sc.nextLine();

        if (opt == 1) {
            return new Dog(nome, idade, historicoSaude, statusAdocao);
        }

        if (opt == 2) {
            return new Cat(nome, idade, historicoSaude, statusAdocao);
        }

        System.out.print("Digite a especie do animal: ");
        String especie = sc.nextLine();
        return new OutrosAnimais(nome, idade, especie, historicoSaude, statusAdocao);
    }
}