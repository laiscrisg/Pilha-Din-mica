/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pilhasdinamicas;

/**
 *
 * @author laisg
 */

import java.util.Scanner;

public class PilhasDinamicas {
    
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        StackDinamica pilha = new StackDinamica();

        int opcao;

        do {

            System.out.println("\n===== MENU DA PILHA =====");
            System.out.println("1 - Empilhar um numero.");
            System.out.println("2 - Desempilhar um numero.");
            System.out.println("3 - Consultar o topo.");
            System.out.println("4 - Exibir a pilha.");
            System.out.println("5 - Inverter a pilha.");
            System.out.println("6 - Encerrar o programa.");
            System.out.print("Escolha uma opcao: ");
            opcao = entrada.nextInt();

            switch (opcao) {

                case 1:

                    System.out.print("Digite um numero inteiro: ");
                    int numero = entrada.nextInt();

                    pilha.push(numero);

                    System.out.println("Numero empilhado com sucesso!");

                    break;

                case 2:

                    Integer removido = pilha.pop();

                    if (removido == null) {

                        System.out.println("Pilha vazia! Nao ha elementos para remover.");

                    } else {

                        System.out.println("Elemento removido: " + removido);
                    }

                    break;

                case 3:

                    Integer topo = pilha.top();

                    if (topo == null) {

                        System.out.println("A pilha esta vazia!");

                    } else {

                        System.out.println("Elemento do topo: " + topo);
                    }

                    break;

                case 4:

                    pilha.imprimir();

                    break;

                case 5:

                    pilha.inverter();

                    System.out.println("Inversao realizada!");

                    pilha.imprimir();

                    break;

                case 6:

                    pilha.liberar();

                    System.out.println("Pilha liberada!");
                    System.out.println("Programa encerrado.");

                    break;

                default:

                    System.out.println("Opcao invalida! Escolha de 1 a 6.");
            }

        } while (opcao != 6);
    
        entrada.close();
    }
}


