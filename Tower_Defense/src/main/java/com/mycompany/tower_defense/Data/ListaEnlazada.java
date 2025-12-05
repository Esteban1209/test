/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tower_defense.Data;

/**
 *
 * @author hp
 */

public class ListaEnlazada<T> {
    private Nodo cabeza;    // Primer objeto de la lista
    private Nodo cola;      // Último objeto de la lista
    private int tamaño;     // Cuántos objetos tiene 

    /**
     * Clase interna que representa un nodo
     */
    public class Nodo { 
        public T dato;           // Lo que guarda el objeto
        public Nodo siguiente;  // Enlace al siguiente objeto

        public Nodo(T dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    // Constructor: tren vacío
    public ListaEnlazada() {
        cabeza = null;
        cola = null;
        tamaño = 0;
    }

    /**
     * Agregar un nuevo objeto al final de la via
     */
    public void agregar(T dato) {
        Nodo nuevoNodo = new Nodo(dato); // **Ajuste: No se usa Nodo<T>**

        if (cabeza == null) {
            cabeza = nuevoNodo;
            cola = nuevoNodo;
        } else {
            cola.siguiente = nuevoNodo;
            cola = nuevoNodo;
        }
        tamaño++; 
    }

    /**
     * Ver qué hay en un carril específico
     */
    public T obtener(int indice) {
        if (indice < 0 || indice >= tamaño) return null;

        Nodo actual = cabeza;

        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }

        return actual.dato;
    }

    /**
     * Eliminar y obtener el primer carril
     */
    public T eliminarPrimero() {
        if (cabeza == null) return null;

        T dato = cabeza.dato;
        cabeza = cabeza.siguiente;

        if (cabeza == null) {
            cola = null; 
        }

        tamaño--;
        return dato;
    }

    /**
     * Ver el primer objeto sin eliminarlo
     */
    public T verPrimero() {
        return (cabeza != null) ? cabeza.dato : null;
    }

    /**
     * Verificar si el carril está vacío
     */
    public boolean estaVacia() {
        return cabeza == null;
    }

    /**
     * Obtener cantidad de objetos
     */
    public int obtenerTamaño() {
        return tamaño;
    }
    }
