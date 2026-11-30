/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pilhasdinamicas;

/**
 *
 * @author laisg
 */
public class No {

    private int num;
    private No anterior;

    public No() {
        this.num = 0;
        this.anterior = null;
    }

    public No(int num, No anterior) {
        this.num = num;
        this.anterior = anterior;
    }

    public int getDado() {
        return this.num;
    }

    public void setDado(int num) {
        this.num = num;
    }

    public No getAnterior() {
        return this.anterior;
    }

    public void setAnterior(No anterior) {
        this.anterior = anterior;
    }
}
