/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.listadoble;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaDoble lista = new ListaDoble();
        int opcion, pos, dato;

        do {
            System.out.println("\n MENU LISTA DOBLE");
            System.out.println("1. Insertar al inicio");
            System.out.println("2. Insertar al final");
            System.out.println("3. Insertar en posicion");
            System.out.println("4. Insertar ordenado");
            System.out.println("5. Eliminar inicio");
            System.out.println("6. Eliminar ultimo");
            System.out.println("7. Eliminar en posicion");
            System.out.println("8. Eliminar por valor");
            System.out.println("9. Mostrar lista");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            try {
                switch (opcion) {
                    case 1:
                        System.out.print("Dato: ");
                        dato = sc.nextInt();
                        lista.insertarInicio(dato);
                        break;
                    case 2:
                        System.out.print("Dato: ");
                        dato = sc.nextInt();
                        lista.insertarfinal(dato);
                        break;
                    case 3:
                        System.out.print("Posicion: ");
                        pos = sc.nextInt();
                        System.out.print("Dato: ");
                        dato = sc.nextInt();
                        lista.insertarEnPosicion(pos, dato);
                        break;
                    case 4:
                        System.out.print("Dato: ");
                        dato = sc.nextInt();
                        lista.insertarOrdenado(dato);
                        break;
                    case 5:
                        System.out.println("Se elimino: " + lista.eliminarInicio());
                        break;
                    case 6:
                        if (lista.eliminarUltimo()) {
                            System.out.println("Se elimino el ultimo");
                        } else {
                            System.out.println("La lista esta vacia");
                        }
                        break;
                    case 7:
                        System.out.print("Posicion: ");
                        pos = sc.nextInt();
                        System.out.println("Se elimino: " + lista.eliminarEnPosicion(pos));
                        break;
                    case 8:
                        System.out.print("Valor: ");
                        dato = sc.nextInt();
                        if (lista.eliminarPorValor(dato)) {
                            System.out.println("Se elimino el " + dato);
                        } else {
                            System.out.println("No se encontro el " + dato);
                        }
                        break;
                    case 9:
                        break;
                    case 0:
                        System.out.println("Fin del programa");
                        break;
                    default:
                        System.out.println("Opcion no valida");
                }
            } catch (IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }

            if (opcion != 0) {
                System.out.println("Adelante: " + lista.toString());
                System.out.println("Atras:    " + lista.toStringReversa());
            }
        } while (opcion != 0);
    }
}