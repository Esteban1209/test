/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tower_defense.Data;

/**
 *
 * @author hp
 * @param <T>
 */
public class Pila<T> {
    private Nodo<T> cima;  // Plato de arriba de todo
    private int tamaño;
    
    // Clase nodo interna
    private class Nodo<T> {
        T dato;
        Nodo<T> siguiente;
        
        Nodo(T dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }
    
    public Pila() {
        cima = null;
        tamaño = 0;
    }
    
    /**
     * Agregar un plato arriba de todo
     */
    public void apilar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);
        nuevoNodo.siguiente = cima;  // El nuevo apunta al que era la cima
        cima = nuevoNodo;           // Ahora el nuevo es la cima
        tamaño++;
    }
    
    /**
     * Sacar el plato de arriba
     */
    public T desapilar() {
        if (cima == null) return null;
        
        T dato = cima.dato;
        cima = cima.siguiente;
        tamaño--;
        return dato;
    }
    
    /**
     * Mirar el plato de arriba sin sacarlo
     */
    public T verCima() {
        return (cima != null) ? cima.dato : null;
    }
    
    /**
     * Verificar si la pila está vacía
     */
    public boolean estaVacia() {
        return cima == null;
    }
    
    /**
     * Obtener tamaño de la pila
     */
    public int obtenerTamaño() {
        return tamaño;
    }
    
    /**
     * Buscar si un dato está en la pila (recursivo)
     */
    public boolean contieneRecursivo(T dato) {
        return contieneRecursivo(cima, dato);
    }
    
    private boolean contieneRecursivo(Nodo<T> actual, T dato) {
        if (actual == null) return false;
        if (actual.dato.equals(dato)) return true;
        return contieneRecursivo(actual.siguiente, dato);
    }
}