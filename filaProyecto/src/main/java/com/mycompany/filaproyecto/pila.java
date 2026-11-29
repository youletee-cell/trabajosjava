/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.filaproyecto;

/**
 *
 * @author Youletee
 */
public class pila {
    private int tamanio;
    private nodo tope;

    public pila() {
        tamanio = 0;
        tope = null;
    }

    public boolean estaVacia() {
        if (tope == null) {
            return true;
        } else {
            return false;
        }
    }

    public int size() {
        return tamanio;
    }

    // Apilar: el nuevo nodo apunta al tope actual y se convierte en el nuevo tope
    public void push(int valor) {
        nodo nuevo = new nodo(valor);

        if (!estaVacia()) {
            nuevo.setSiguiente(tope);
        }
        tope = nuevo;
        tamanio++;
    }

    // Desapilar: saca el tope y el segundo elemento pasa a ser el nuevo tope
    public int pop() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía");
        }

        int dato = tope.getDato();
        nodo aux = tope;
        tope = tope.getSiguiente();
        aux.setSiguiente(null);   // desconectamos el nodo eliminado
        tamanio--;
        return dato;
    }

    // Ver el tope sin sacarlo
    public int peek() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return tope.getDato();
    }

    public boolean buscar(int dato) {
        nodo aux = tope;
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
        String res = "tope->";
        nodo aux = tope;
        while (aux != null) {
            res += "[" + aux.getDato() + "]->";
            aux = aux.getSiguiente();
        }
        res += "null";
        return res;
    }
}
