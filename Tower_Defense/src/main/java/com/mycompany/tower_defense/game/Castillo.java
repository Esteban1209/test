/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tower_defense.game;

/**
 *
 * @author hp
 */
// El castillo que hay que defender
public class Castillo {
    private double puntosVida;
    private double vidaMaxima;
    private String propietario;
    
    public Castillo(String propietario) {
        this.propietario = propietario;
        this.vidaMaxima = 10.0;  // SEGÚN ESPECIFICACIÓN: 10 puntos
        this.puntosVida = vidaMaxima;
    }
    
    public void recibirAtaque(double dano) {
        puntosVida -= dano;
        if (puntosVida < 0) {
            puntosVida = 0;
        }
        System.out.println("Castillo " + propietario + " recibe " + dano + " de dano. Vida: " + puntosVida);
    }
    
    public boolean estaDestruido() {
        return puntosVida <= 0;
    }
    
    // GETTERS
    public double getPuntosVida() { return puntosVida; }
    public String getPropietario() { return propietario; }
    public double getVidaMaxima() { return vidaMaxima; }
    
    public void restaurar() {
        puntosVida = vidaMaxima;
    }
}