/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simuladordeemergencia;

/**
 *
 * @author JefryED
 */
public class Arista {
    Vertice destino;
    int peso;

    public Arista(Vertice destino, int peso) {
        this.destino = destino;
        this.peso = peso;
    }
}
