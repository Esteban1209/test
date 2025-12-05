/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tower_defense.game;

/**
 *
 * @author hp
 */
// Cada tropa es como un soldado en el juego
public class Tropa {
    private TipoTropa tipo;
    private double vida;
    private double dano;
    private int caminoId;
    private int posicion;
    private String propietario;
    
    public Tropa(TipoTropa tipo, String propietario) {
        this.tipo = tipo;
        this.propietario = propietario;
        this.vida = 100.0;
        this.dano = obtenerDanoBase();
        this.posicion = 0;
        this.caminoId = -1;
    }
    
    private double obtenerDanoBase() {
        switch (tipo) {
            case ARQUERO: return 1.0;    // Según especificación
            case MAGO: return 1.5;       // Según especificación
            case CABALLERO: return 2.0;  // Según especificación
            default: return 1.0;
        }
    }
    
    public boolean esFuerteContra(Tropa otra) {
        return (this.tipo == TipoTropa.ARQUERO && otra.tipo == TipoTropa.MAGO) ||
               (this.tipo == TipoTropa.MAGO && otra.tipo == TipoTropa.CABALLERO) ||
               (this.tipo == TipoTropa.CABALLERO && otra.tipo == TipoTropa.ARQUERO);
    }
    
    public boolean esDebilContra(Tropa otra) {
        return (this.tipo == TipoTropa.ARQUERO && otra.tipo == TipoTropa.CABALLERO) ||
               (this.tipo == TipoTropa.MAGO && otra.tipo == TipoTropa.ARQUERO) ||
               (this.tipo == TipoTropa.CABALLERO && otra.tipo == TipoTropa.MAGO);
    }
    
    public void recibirDano(double dano) {
        this.vida -= dano;
        if (this.vida < 0) this.vida = 0;
    }
    
    public boolean estaViva() {
        return vida > 0;
    }
    
    public void mover() {
        this.posicion++;
    }
    
    // GETTERS Y SETTERS
    public TipoTropa getTipo() { return tipo; }
    public double getVida() { return vida; }
    public double getDano() { return dano; }
    public int getCaminoId() { return caminoId; }
    public void setCaminoId(int caminoId) { this.caminoId = caminoId; }
    public int getPosicion() { return posicion; }
    public void setPosicion(int posicion) { this.posicion = posicion; }
    public String getPropietario() { return propietario; }
    
    @Override
    public String toString() {
        return tipo + " (" + propietario + ") - Vida: " + vida + ", Camino: " + caminoId;
    }
}