/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simuladordeemergencia;

/**
 *
 * @author JefryED
 */
public class ListaHistorial {
    // Referencias principales de la lista
    private NodoHistorial inicio;
    private NodoHistorial fin;
    private NodoHistorial actual;

    // Insertar una emergencia atendida
    public void insertar(Emergencia emergencia) {

        if (emergencia == null) {
            return;
        }

        NodoHistorial nuevo =
                new NodoHistorial(emergencia);

        // CASO 1: Lista vacia
        if (inicio == null) {

            inicio = nuevo;
            fin = nuevo;
            actual = nuevo;

            // El nodo se conecta consigo mismo
            nuevo.siguiente = nuevo;
            nuevo.anterior = nuevo;

        } else {

            // CASO 2: Lista con registros
            nuevo.anterior = fin;
            nuevo.siguiente = inicio;

            fin.siguiente = nuevo;
            inicio.anterior = nuevo;

            // Actualizar ultimo nodo
            fin = nuevo;
        }
    }

    // Consultar el primer registro
    public Emergencia primera() {

        if (inicio == null) {
            return null;
        }

        actual = inicio;
        return actual.emergencia;
    }

    // Consultar el ultimo registro
    public Emergencia ultima() {

        if (fin == null) {
            return null;
        }

        actual = fin;
        return actual.emergencia;
    }

    // Avanzar circularmente
    public Emergencia siguiente() {

        if (actual == null) {
            return null;
        }

        actual = actual.siguiente;
        return actual.emergencia;
    }

    // Retroceder circularmente
    public Emergencia anterior() {

        if (actual == null) {
            return null;
        }

        actual = actual.anterior;
        return actual.emergencia;
}
    public boolean estaVacia() {
    return inicio == null;
}
}
