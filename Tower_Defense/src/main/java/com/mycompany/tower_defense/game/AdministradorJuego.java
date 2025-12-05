/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tower_defense.game;
import com.mycompany.tower_defense.Data.ListaEnlazada;

/**
 *
 * @author hp
 */
public class AdministradorJuego {
    private Jugador jugador;
    private CPU[] oponentes; //Editar
    private Batalla batallaActual;
    private int indiceBatallaActual;
    private ListaEnlazada<Batalla> batallas;
    
    public AdministradorJuego(String nombreJugador) {
        this.jugador = new Jugador(nombreJugador);
        
        this.oponentes = new CPU[3];
        this.oponentes[0] = new CPU("Lord Cedric");
        this.oponentes[1] = new CPU("Lady Isolde");
        this.oponentes[2] = new CPU("Rey Magnus");
        
        this.batallas = new ListaEnlazada<>();
        this.indiceBatallaActual = 0;
        
        System.out.println("Juego creado para: " + nombreJugador);
    }
    
    public void iniciarJuego() {
        System.out.println("Iniciando campana de invasion...");
        iniciarSiguienteBatalla();
    }
    
    private void iniciarSiguienteBatalla() {
        if (indiceBatallaActual < 3) {
            batallaActual = new Batalla(indiceBatallaActual + 1);
            batallas.agregar(batallaActual);
            System.out.println("Comenzando Batalla " + (indiceBatallaActual + 1));
        } else {
            System.out.println("Campana completada!");
        }
    }
    
    public void procesarSeleccionTropas(ListaEnlazada<Tropa> tropasJugador) {
        if (batallaActual == null) return;
        
        batallaActual.prepararRonda(tropasJugador);
    }
    
    public void ejecutarTurnoBatalla() {
        if (batallaActual == null) return;
        
        batallaActual.ejecutarTurno();
        
        if (batallaActual.estaTerminada()) {
            if (batallaActual.ganoJugador()) {
                jugador.ganarBatalla();
                indiceBatallaActual++;
                if (indiceBatallaActual < 3) {
                    iniciarSiguienteBatalla();
                }
            }
        }
    }
    
    public void siguienteRonda() {
        if (batallaActual == null) return;
        batallaActual.siguienteRonda();
    }
    
    // GETTERS
    public Jugador getJugador() { return jugador; }
    public Batalla getBatallaActual() { return batallaActual; }
    public int getIndiceBatallaActual() { return indiceBatallaActual; }
    public boolean juegoCompletado() { return indiceBatallaActual >= 3; }
}