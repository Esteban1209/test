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
public class Cola<T> {
    private Nodo<T> frente;  // Primero en la fila
    private Nodo<T> fin;     // Último en la fila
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
    public Cola() {
        frente = null;
        fin = null;
        tamaño = 0;
    }
    //Llega alguien nuevo al final de la fila
    public void encolar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);
        if (fin == null) {
            // Si la fila está vacía, es both frente y fin
            frente = nuevoNodo;
            fin = nuevoNodo;
        } else {
            // El último apunta al nuevo
            fin.siguiente = nuevoNodo;
            // El nuevo ahora es el último
            fin = nuevoNodo;
        }
        tamaño++;
    }
    /**Atender al primero de la fila*/
    public T desencolar() {
        if (frente == null) return null;
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) {
            fin = null;  // Si no queda nadie
        }
        tamaño--;
        return dato;
    }

    /** Mirar al frente sin atenderlo*/
    public T verFrente() {
        return (frente != null) ? frente.dato : null;
    }

    /**Verificar si la fila está vacía*/
    public boolean estaVacia() {
        return frente == null;
    }

    /** Obtener tamaño de la fila*/
    public int obtenerTamaño() {
        return tamaño;
    }

    /**Mover elementos usando recursividad*/
    public void moverElementosRecursivo() {
        if (estaVacia()) return;
        T elemento = desencolar();
        moverElementosRecursivo();
        encolar(elemento);
    }

    /**
     * NUEVO: devolver una ListaEnlazada<T> con una copia de los elementos
     * sin modificar la cola original (recorrido por punteros).
     */
    public com.mycompany.tower_defense.Data.ListaEnlazada<T> toLista() {
        com.mycompany.tower_defense.Data.ListaEnlazada<T> resultado =
            new com.mycompany.tower_defense.Data.ListaEnlazada<>();
        Nodo<T> actual = frente;
        while (actual != null) {
            resultado.agregar(actual.dato);
            actual = actual.siguiente;
        }
        return resultado;
    }
}