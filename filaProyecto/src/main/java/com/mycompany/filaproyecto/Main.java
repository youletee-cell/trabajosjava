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

        System.out.println("----- PILA -----");
        pila p = new pila();
        p.push(10);
        p.push(20);
        p.push(30);
        System.out.println(p);
        System.out.println("Tamaño: " + p.size());
        System.out.println("Peek: " + p.peek());
        System.out.println("Pop: " + p.pop());
        System.out.println(p);
        System.out.println("¿Está el 10? " + p.buscar(10));
        System.out.println("¿Está vacía? " + p.estaVacia());

        System.out.println();
        System.out.println("----- COLA -----");
        cola c = new cola();
        c.enqueue(10);
        c.enqueue(20);
        c.enqueue(30);
        System.out.println(c);
        System.out.println("Tamaño: " + c.size());
        System.out.println("Peek: " + c.peek());
        System.out.println("Dequeue: " + c.dequeue());
        System.out.println(c);
        System.out.println("¿Está el 30? " + c.buscar(30));
        System.out.println("¿Está vacía? " + c.estaVacia());
    }
}
