/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.filaproyecto;
/**
 *
 * @author Youletee
 */
public class cola {
    private int tamanio;
    private nodo frente;
    private nodo fin;

    public cola() {
        tamanio = 0;
        frente = null;
        fin = null;
    }

    public boolean estaVacia() {
        if(frente == null && fin == null) {
            return true;
        } else {
            return false;
        }
    }

    public int size() {
        return tamanio;
    }

    
    public void enqueue(int valor) {
        nodo nuevo = new nodo(valor);

        if (estaVacia()) {
            frente = nuevo;           
        } else {
            fin.setSiguiente(nuevo);  
        }
        fin = nuevo;
        tamanio++;
    }

    
    public int dequeue() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }

        int dato = frente.getDato();
        nodo aux = frente;
        frente = frente.getSiguiente();
        aux.setSiguiente(null);       

        if (frente == null) {         
            fin = null;
        }
        tamanio--;
        return dato;
    }
// Ver el frente sin sacarlo
    public int peek() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }
        return frente.getDato();
    }

    public boolean buscar(int dato) {
        nodo aux = frente;
        while (aux != null) {
            if (aux.getDato() == dato) {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    @Override
    public String toString() {
        String res = "frente->";
        nodo aux = frente;
        while (aux != null) {
            res += "[" + aux.getDato() + "]->";
            aux = aux.getSiguiente();
        }
        res += "null";
        return res;
    }
}
