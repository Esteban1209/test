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
public class Batalla {
    private int numeroBatalla;
    private Castillo castilloJugador;
    private Castillo castilloCPU;
    private ListaEnlazada<Camino> caminos;
    private ListaEnlazada<Tropa> tropasJugador;
    private ListaEnlazada<Tropa> tropasCPU;
    private CPU cpu;
    private int rondaActual;
    private boolean batallaTerminada;
    private int turnoActual;
    private ListaEnlazada<Tropa> tropasPorDesplegarJugador;
    private ListaEnlazada<Tropa> tropasPorDesplegarCPU;
    
    public Batalla(int numeroBatalla) {
        this.numeroBatalla = numeroBatalla;
        this.castilloJugador = new Castillo("Jugador");
        this.castilloCPU = new Castillo("CPU");
        this.caminos = new ListaEnlazada<>();
        this.caminos.agregar(new Camino(0));
        this.caminos.agregar(new Camino(1));
        this.tropasJugador = new ListaEnlazada<>();
        this.tropasCPU = new ListaEnlazada<>();
        this.tropasPorDesplegarJugador = new ListaEnlazada<>();
        this.tropasPorDesplegarCPU = new ListaEnlazada<>();
        this.cpu = new CPU("Rival " + numeroBatalla);
        this.rondaActual = 1;
        this.batallaTerminada = false;
        this.turnoActual = 0;
        
        System.out.println("Batalla " + numeroBatalla + " inicializada");
    }
    
    public void prepararRonda(ListaEnlazada<Tropa> tropasJugador) {
        this.tropasJugador = tropasJugador;
        this.tropasCPU = cpu.generarTropas(rondaActual);
        
        // Preparar listas de despliegue
        this.tropasPorDesplegarJugador = new ListaEnlazada<>();
        this.tropasPorDesplegarCPU = new ListaEnlazada<>();
        
        for (int i = 0; i < tropasJugador.obtenerTamaño(); i++) {
            tropasPorDesplegarJugador.agregar(tropasJugador.obtener(i));
        }
        
        for (int i = 0; i < tropasCPU.obtenerTamaño(); i++) {
            tropasPorDesplegarCPU.agregar(tropasCPU.obtener(i));
        }
        
        // Asignar caminos a las tropas
        int[] asignacionesCPU = cpu.asignarTropasACaminos(tropasCPU);
        for (int i = 0; i < tropasCPU.obtenerTamaño(); i++) {
            Tropa tropa = tropasCPU.obtener(i);
            if (tropa != null) {
                tropa.setCaminoId(asignacionesCPU[i]);
            }
        }
        
        System.out.println("Ronda " + rondaActual + " preparada - Jugador: " + 
                          tropasJugador.obtenerTamaño() + " tropas, CPU: " + 
                          tropasCPU.obtenerTamaño() + " tropas");
    }
    
    public void ejecutarTurno() {
        if (batallaTerminada) return;
        
        System.out.println("Ejecutando turno " + turnoActual + " de batalla...");
        
        // 1. Desplegar tropas (una por jugador por turno)
        desplegarTropas();
        
        // 2. Mover todas las tropas en el campo
        for (int i = 0; i < caminos.obtenerTamaño(); i++) {
            Camino camino = caminos.obtener(i);
            if (camino != null) {
                camino.moverTropas();
            }
        }
        
        // 3. Resolver combates
        resolverCombates();
        
        // 4. Limpiar tropas muertas
        limpiarTropasMuertas();
        
        // 5. Verificar ataques a castillos
        verificarAtaquesCastillos();
        
        // 6. Verificar fin de batalla
        verificarFinBatalla();
        
        turnoActual++;
    }
    
    private void desplegarTropas() {
        // Desplegar una tropa del jugador si hay disponibles
        if (tropasPorDesplegarJugador.obtenerTamaño() > 0) {
            Tropa tropaJugador = tropasPorDesplegarJugador.eliminarPrimero();
            if (tropaJugador != null) {
                Camino camino = obtenerCaminoPorId(tropaJugador.getCaminoId());
                if (camino != null) {
                    camino.agregarTropa(tropaJugador);
                    System.out.println("Jugador despliega " + tropaJugador.getTipo() + " en camino " + tropaJugador.getCaminoId());
                }
            }
        }
        
        // Desplegar una tropa del CPU si hay disponibles
        if (tropasPorDesplegarCPU.obtenerTamaño() > 0) {
            Tropa tropaCPU = tropasPorDesplegarCPU.eliminarPrimero();
            if (tropaCPU != null) {
                Camino camino = obtenerCaminoPorId(tropaCPU.getCaminoId());
                if (camino != null) {
                    camino.agregarTropa(tropaCPU);
                    System.out.println("CPU despliega " + tropaCPU.getTipo() + " en camino " + tropaCPU.getCaminoId());
                }
            }
        }
    }
    
    private Camino obtenerCaminoPorId(int caminoId) {
        for (int i = 0; i < caminos.obtenerTamaño(); i++) {
            Camino camino = caminos.obtener(i);
            if (camino != null && camino.getCaminoId() == caminoId) {
                return camino;
            }
        }
        return null;
    }
    
    private void resolverCombates() {
        for (int i = 0; i < caminos.obtenerTamaño(); i++) {
            Camino camino = caminos.obtener(i);
            if (camino == null) continue;
            
            ListaEnlazada<Tropa> tropasEnCombate = identificarCombates(camino);
            
            for (int j = 0; j < tropasEnCombate.obtenerTamaño(); j++) {
                Tropa tropa = tropasEnCombate.obtener(j);
                if (tropa != null && tropa.estaViva()) {
                    resolverCombateIndividual(tropa, camino);
                }
            }
        }
    }
    
    private ListaEnlazada<Tropa> identificarCombates(Camino camino) {
        ListaEnlazada<Tropa> enCombate = new ListaEnlazada<>();
        ListaEnlazada<Tropa> tropasCamino = camino.getTropas().toLista();
        
        for (int i = 0; i < tropasCamino.obtenerTamaño(); i++) {
            Tropa tropa = tropasCamino.obtener(i);
            if (tropa != null && tropa.estaViva()) {
                for (int j = 0; j < tropasCamino.obtenerTamaño(); j++) {
                    Tropa otraTropa = tropasCamino.obtener(j);
                    if (otraTropa != null && otraTropa.estaViva() && 
                        !tropa.getPropietario().equals(otraTropa.getPropietario()) &&
                        tropa.getPosicion() == otraTropa.getPosicion()) {
                        enCombate.agregar(tropa);
                        break;
                    }
                }
            }
        }
        return enCombate;
    }
    
    private void resolverCombateIndividual(Tropa tropa, Camino camino) {
        Tropa enemigo = encontrarEnemigoCercano(tropa, camino);
        if (enemigo != null && tropa.estaViva() && enemigo.estaViva()) {
            System.out.println("Combate: " + tropa.getTipo() + " vs " + enemigo.getTipo());
            
            if (tropa.esFuerteContra(enemigo)) {
                enemigo.recibirDano(tropa.getDano() * 2);
                System.out.println(tropa.getPropietario() + " gana el combate!");
            } else if (tropa.esDebilContra(enemigo)) {
                tropa.recibirDano(enemigo.getDano() * 2);
                System.out.println(enemigo.getPropietario() + " gana el combate!");
            } else {
                enemigo.recibirDano(tropa.getDano());
                tropa.recibirDano(enemigo.getDano());
                System.out.println("Combate equilibrado");
            }
        }
    }
    
    private Tropa encontrarEnemigoCercano(Tropa tropa, Camino camino) {
        ListaEnlazada<Tropa> tropasCamino = camino.getTropas().toLista();
        Tropa enemigoMasCercano = null;
        int menorDistancia = Integer.MAX_VALUE;
        
        for (int i = 0; i < tropasCamino.obtenerTamaño(); i++) {
            Tropa otraTropa = tropasCamino.obtener(i);
            if (otraTropa != null && otraTropa.estaViva() && 
                !tropa.getPropietario().equals(otraTropa.getPropietario())) {
                int distancia = Math.abs(tropa.getPosicion() - otraTropa.getPosicion());
                if (distancia <= 1 && distancia < menorDistancia) {
                    menorDistancia = distancia;
                    enemigoMasCercano = otraTropa;
                }
            }
        }
        return enemigoMasCercano;
    }
    
    private void limpiarTropasMuertas() {
        for (int i = 0; i < caminos.obtenerTamaño(); i++) {
            Camino camino = caminos.obtener(i);
            if (camino != null) {
                ListaEnlazada<Tropa> tropasVivas = new ListaEnlazada<>();
                ListaEnlazada<Tropa> tropasActuales = camino.getTropas().toLista();
                
                for (int j = 0; j < tropasActuales.obtenerTamaño(); j++) {
                    Tropa tropa = tropasActuales.obtener(j);
                    if (tropa != null && tropa.estaViva()) {
                        tropasVivas.agregar(tropa);
                    }
                }
                
                camino.getTropas().moverElementosRecursivo();
                for (int j = 0; j < tropasVivas.obtenerTamaño(); j++) {
                    camino.getTropas().encolar(tropasVivas.obtener(j));
                }
            }
        }
    }
    
    private void verificarAtaquesCastillos() {
        for (int i = 0; i < caminos.obtenerTamaño(); i++) {
            Camino camino = caminos.obtener(i);
            if (camino.hayTropaAlFinal()) {
                Tropa atacante = camino.obtenerTropaAlFinal();
                if (atacante != null) {
                    if (atacante.getPropietario().equals("Jugador")) {
                        castilloCPU.recibirAtaque(atacante.getDano());
                        System.out.println("Jugador ataca castillo CPU! Dano: " + atacante.getDano());
                    } else {
                        castilloJugador.recibirAtaque(atacante.getDano());
                        System.out.println("CPU ataca castillo Jugador! Dano: " + atacante.getDano());
                    }
                }
            }
        }
    }
    
    private void verificarFinBatalla() {
        if (castilloJugador.estaDestruido() || castilloCPU.estaDestruido()) {
            batallaTerminada = true;
            System.out.println("Batalla " + numeroBatalla + " terminada!");
            System.out.println("Ganador: " + (ganoJugador() ? "Jugador" : "CPU"));
        }
    }
    
    public void siguienteRonda() {
        rondaActual++;
        turnoActual = 0;
        System.out.println("Avanzando a ronda " + rondaActual);
    }
    
    // GETTERS
    public boolean estaTerminada() { return batallaTerminada; }
    public boolean ganoJugador() { 
        return !castilloJugador.estaDestruido() && castilloCPU.estaDestruido(); 
    }
    public Castillo getCastilloJugador() { return castilloJugador; }
    public Castillo getCastilloCPU() { return castilloCPU; }
    public ListaEnlazada<Camino> getCaminos() { return caminos; }
    public ListaEnlazada<Tropa> getTropasJugador() { return tropasJugador; }
    public ListaEnlazada<Tropa> getTropasCPU() { return tropasCPU; }
    public int getRondaActual() { return rondaActual; }
    public CPU getCPU() { return cpu; }
    public int getTurnoActual() { return turnoActual; }
    
    public String obtenerEstadoActual() {
        return "Jugador: " + (int)castilloJugador.getPuntosVida() + " HP | CPU: " + (int)castilloCPU.getPuntosVida() + " HP";
    }
}