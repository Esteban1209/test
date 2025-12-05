/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tower_defense.game;

/**
 *
 * @author hp
 */
public class Jugador {
    private String nombre;
    private int recursos;
    private int batallasGanadas;
    private Castillo castillo;
    
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.recursos = 100;
        this.batallasGanadas = 0;
        this.castillo = new Castillo("Jugador");
    }
    
    public void ganarBatalla() {
        batallasGanadas++;
        recursos += 50;
        System.out.println(nombre + " gana batalla! Recursos: " + recursos);
    }
    
    public boolean gastarRecursos(int costo) {
        if (recursos >= costo) {
            recursos -= costo;
            return true;
        }
        return false;
    }
    
    // GETTERS
    public String getNombre() { return nombre; }
    public int getRecursos() { return recursos; }
    public int getBatallasGanadas() { return batallasGanadas; }
    public Castillo getCastillo() { return castillo; }
}