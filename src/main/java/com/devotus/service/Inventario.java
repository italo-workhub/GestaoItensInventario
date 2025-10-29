package com.devotus.service;

import com.devotus.model.Item;

import java.util.ArrayList;
import java.util.List;

public class Inventario {

    List<Item> itens = new ArrayList<>();

    public void adicionarItem(Item item) {
        itens.add(item);
    }

    public boolean removerItemPorNome(String nome) {
        for (Item item : itens) {
            if (item.getNome().equalsIgnoreCase(nome)) {
                itens.remove(item);
                return true;
            }

        }
        return false;
    }

    public void listarItems() {
        if (itens.isEmpty()) {
            System.out.println("O inventário está vazio!");
            return;
        }

        System.out.println("\n=== LISTA DE ITENS ===");
        System.out.printf("%-20s %-10s %-10s\n", "NOME", "QTD", "PREÇO");
        System.out.println("-------------------------------------------");

        for (Item item : itens) {
            System.out.printf("%-20s %-10d R$ %-10.2f\n",
                    item.getNome(), item.getQuantidade(), item.getPreco());
        }
    }

    public boolean estaVazio() {
        return itens.isEmpty();
    }
}
