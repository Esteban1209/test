/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tower_defense.game;
import com.mycompany.tower_defense.Data.Cola;

/**
 *
 * @author hp
 */
// El camino por donde se mueven las tropas
public class Camino {
    private int caminoId;
    private Cola<Tropa> tropas;
    private int longitud;
    
    public Camino(int caminoId) {
        this.caminoId = caminoId;
        this.tropas = new Cola<>();
        this.longitud = 10;
    }
    
    public void agregarTropa(Tropa tropa) {
        tropa.setCaminoId(caminoId);
        tropa.setPosicion(0);
        tropas.encolar(tropa);
    }
    
    public Tropa sacarTropa() {
        return tropas.desencolar();
    }
    
    public Tropa verPrimeraTropa() {
        return tropas.verFrente();
    }
    
    public void moverTropas() {
        int cantidadTropas = tropas.obtenerTamaño();
        Cola<Tropa> nuevasTropas = new Cola<>();
        
        for (int i = 0; i < cantidadTropas; i++) {
            Tropa tropa = tropas.desencolar();
            if (tropa != null && tropa.estaViva()) {
                tropa.mover();
                nuevasTropas.encolar(tropa);
            }
        }
        
        this.tropas = nuevasTropas;
    }
    
    public boolean hayTropaAlFinal() {
        Tropa primera = tropas.verFrente();
        return primera != null && primera.getPosicion() >= longitud;
    }
    
    public Tropa obtenerTropaAlFinal() {
        if (hayTropaAlFinal()) {
            return tropas.desencolar();
        }
        return null;
    }
    
    // GETTERS
    public boolean estaVacio() { return tropas.estaVacia(); }
    public int getCaminoId() { return caminoId; }
    public int getLongitud() { return longitud; }
    public Cola<Tropa> getTropas() { return tropas; }
}