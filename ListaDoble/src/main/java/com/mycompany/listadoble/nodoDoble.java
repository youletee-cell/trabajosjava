/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.listadoble;

/**
 *
 * @author Youletee
 */

public class nodoDoble {
    private int dato;
    private nodoDoble anterior;
    private nodoDoble siguiente;

    public nodoDoble(int dato) {
        this.dato = dato;
        this.anterior = null;
        this.siguiente = null;
    }

    public int getDato() { return dato; }
    public void setDato(int dato) { this.dato = dato; }

    public nodoDoble getAnterior() { return anterior; }
    public void setAnterior(nodoDoble anterior) { this.anterior = anterior; }

    public nodoDoble getSiguiente() { return siguiente; }
    public void setSiguiente(nodoDoble siguiente) { this.siguiente = siguiente; }
}