/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simuladordeemergencia;

/**
 *
 * @author JefryED
 */
public class NodoHistorial {
    
    // Emergencia que vamos a almacenar
    Emergencia emergencia;

    // Referencia al siguiente nodo
    NodoHistorial siguiente;

    // Referencia al nodo anterior
    NodoHistorial anterior;

    // Constructor
    public NodoHistorial(Emergencia emergencia) {

        this.emergencia = emergencia;

        this.siguiente = null;
        this.anterior = null;
    }
}
