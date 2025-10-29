package com.devotus;

import com.devotus.model.Item;
import com.devotus.service.Inventario;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inventario inventario = new Inventario();


        while (true) {

            System.out.println("\n === ESCOLHA UMA OPÇÃO ===");
            System.out.println("1. Listar itens existentes");
            System.out.println("2. Adicionar itens");
            System.out.println("3. Deletar itens");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = sc.nextLine();

            switch (opcao) {
                case "1":
                    inventario.listarItems();
                    break;
                case "2":

                    System.out.println("Digite o nome do item: ");
                    String nome = sc.nextLine();

                    System.out.println("Digite a quantidade do item: ");
                    int quantidade = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Digite o preço do item: ");
                    double preco = sc.nextDouble();
                    sc.nextLine();

                    Item item = new Item(nome, quantidade, preco);
                    inventario.adicionarItem(item);

                    System.out.println("Item adicionado com sucesso!");
                    break;

                case "3":
                    if (inventario.estaVazio()) {
                        System.out.println("Inventário vazio!");
                        break;
                    }

                    inventario.listarItems();
                    System.out.print("Digite o nome do item que deseja remover:");
                    String itemRemover = sc.nextLine();

                    boolean removido = inventario.removerItemPorNome(itemRemover);

                    if (removido) {
                        System.out.println("Item removido com sucesso!");
                        inventario.listarItems();
                    } else {
                        System.out.println("Item não encontrado!");
                    }
                    break;
                case "0":
                    System.out.println("Saindo do sistema... Até a próxima!");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("\n Opção inválida! Tente novamente!");
            }
        }


    }
}
