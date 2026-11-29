/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.filaproyecto;

/**
 *
 * @author Youletee
 */
public class Main {
    public static void main(String[] args) {
        pila p = new pila();

        p.push(10);
        p.push(20);
        p.push(30);
        System.out.println(p);                       // tope->[30]->[20]->[10]->null
        System.out.println("Tamaño: " + p.size());  // 3
        System.out.println("Peek: " + p.peek());    // 30

        System.out.println("Pop: " + p.pop());      // 30
        System.out.println(p);                       // tope->[20]->[10]->null

        System.out.println("¿Está el 10? " + p.buscar(10)); // true
        System.out.println("¿Está vacía? " + p.estaVacia()); // false
    }
}
