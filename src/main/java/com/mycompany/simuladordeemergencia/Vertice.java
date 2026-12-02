/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simuladordeemergencia;

/**
 *
 * @author JefryED
 */
import java.util.ArrayList;

public class Vertice {
    
    int id;
    int x;
    int y;
ArrayList<Arista> calles;
   
   
    public Vertice(int id, int x, int y) {
        this.id = id;
        this.x = x;
        this.y = y;
        calles = new ArrayList<>();
}
}