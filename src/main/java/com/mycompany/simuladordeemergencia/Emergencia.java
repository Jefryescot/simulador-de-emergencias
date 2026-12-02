/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simuladordeemergencia;

/**
 *
 * @author JefryED
 */
public class Emergencia {
    int id;
    String tipo;
    Vertice ubicacion;
    String estado;

    Sede sedeSalida;
    Sede sedeRegreso;

    public Emergencia(int id, String tipo, Vertice ubicacion) {

        this.id = id;
        this.tipo = tipo;
        this.ubicacion = ubicacion;

        this.estado = "Pendiente";

        this.sedeSalida = null;
        this.sedeRegreso = null;
    }
}

