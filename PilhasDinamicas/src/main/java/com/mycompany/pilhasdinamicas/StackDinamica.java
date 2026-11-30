/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pilhasdinamicas;

/**
 *
 * @author laisg
 */
public class StackDinamica {

    private No top;

    public StackDinamica() {
        this.top = null;
    }

    public boolean isEmpty() {

        return this.top == null;
    }

    public void push(int num) {

        No Celula = new No();

        Celula.setDado(num);

        Celula.setAnterior(this.top);

        this.top = Celula;
    }

    public Integer pop() {

        if (!isEmpty()) {

            int valor = this.top.getDado();

            this.top = this.top.getAnterior();

            return valor;

        } else {

            return null;
        }
    }

    public Integer top() {

        if (isEmpty()) {

            return null;

        } else {

            return this.top.getDado();
        }
    }

    public void imprimir() {

        No p = this.top;

        if (isEmpty()) {

            System.out.println("Pilha Vazia!");

        } else {

            System.out.print("Topo -> ");

            while (p != null) {

                System.out.print(p.getDado() + " -> ");

                p = p.getAnterior();
            }

            System.out.println("Base");
        }
    }

    public void inverter() {

        inverterRecursivo();
    }

    private void inverterRecursivo() {

        if (isEmpty()) {

            return;
        }

        int valor = pop();

        inverterRecursivo();

        inserirNaBase(valor);
    }

    private void inserirNaBase(int valor) {

        if (isEmpty()) {

            push(valor);

            return;
        }
        
        int temporario = pop();

        inserirNaBase(valor);
        
        push(temporario);
    }

     public void liberar() {

        while (!isEmpty()) {

            pop();
        }
    }
}

