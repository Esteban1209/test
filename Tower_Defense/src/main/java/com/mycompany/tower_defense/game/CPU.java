/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tower_defense.game;
import com.mycompany.tower_defense.Data.Pila;
import com.mycompany.tower_defense.Data.ListaEnlazada;

/**
 *
 * @author hp
 */
public class CPU {
    private String nombre;
    private Pila<Tropa> tropasVisibles;
    private Pila<Tropa> tropasOcultas;
    
    public CPU(String nombre) {
        this.nombre = nombre;
        this.tropasVisibles = new Pila<>();
        this.tropasOcultas = new Pila<>();
    }
    
    public ListaEnlazada<Tropa> generarTropas(int numeroRonda) {
        ListaEnlazada<Tropa> tropas = new ListaEnlazada<>();
        int cantidadTropas = numeroRonda; // SEGÚN ESPECIFICACIÓN: 1 tropa menos que jugador
        
        this.tropasVisibles = new Pila<>();
        this.tropasOcultas = new Pila<>();
        
        System.out.println(nombre + " generando " + cantidadTropas + " tropas...");
        
        for (int i = 0; i < cantidadTropas; i++) {
            TipoTropa tipoAleatorio = generarTipoAleatorio();
            Tropa tropa = new Tropa(tipoAleatorio, "CPU");
            tropas.agregar(tropa);
            
            if (i < 3) {
                tropasVisibles.apilar(tropa);
            } else {
                tropasOcultas.apilar(tropa);
            }
        }
        
        return tropas;
    }
    
    public int[] asignarTropasACaminos(ListaEnlazada<Tropa> tropas) {
        int[] asignaciones = new int[tropas.obtenerTamaño()];
        int contadorCamino0 = 0;
        int maximoCamino0 = (int) Math.ceil(tropas.obtenerTamaño() * 0.75);
        
        for (int i = 0; i < tropas.obtenerTamaño(); i++) {
            int caminoId;
            
            if (contadorCamino0 < maximoCamino0) {
                caminoId = (Math.random() > 0.5) ? 0 : 1;
            } else {
                caminoId = 1;
            }
            
            if (caminoId == 0) contadorCamino0++;
            asignaciones[i] = caminoId;
            
            Tropa tropa = tropas.obtener(i);
            if (tropa != null) {
                tropa.setCaminoId(caminoId);
            }
        }
        
        System.out.println("CPU asigno " + contadorCamino0 + " al camino 0, " + 
                          (tropas.obtenerTamaño() - contadorCamino0) + " al camino 1");
        return asignaciones;
    }
    
    private TipoTropa generarTipoAleatorio() {
        TipoTropa[] tipos = TipoTropa.values();
        int indice = (int)(Math.random() * tipos.length);
        return tipos[indice];
    }
    
    // GETTERS
    public String getNombre() { return nombre; }
    public Pila<Tropa> getTropasVisibles() { return tropasVisibles; }
    public Pila<Tropa> getTropasOcultas() { return tropasOcultas; }
}