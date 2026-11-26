/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.listadoble;

public class listaDoble {
    private int tamanio;
    private nodoDoble cabeza;
    private nodoDoble cola;
    
    public listaDoble(){
        tamanio=0;
        cabeza=null;
        cola=null;
    }
        
    public boolean estaVacia(){
        if(cabeza==null && cola==null){
            return true;
        }else{
            return false;
        }
    }
        
    public boolean buscar(int dato) {
        nodoDoble aux = cabeza;
        while (aux != null) {
            if(aux.getDato()==dato) {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }
        
    @Override
    public String toString(){
        String res="null";
        nodoDoble aux=cabeza;
        while(aux!=null){
            res += "["+aux.getDato()+"]->";
            aux=aux.getSiguiente();
        }
        res+="null";
        return res;
    }
    
    public nodoDoble obtenerNodo(int pos){
        if(pos<=0 ||pos>tamanio){
            throw new IllegalStateException("Valor fuera de rango");
        }
        nodoDoble aux=cabeza;
        for(int i=1;i<pos;i++){
            aux=aux.getSiguiente();
        }
        return aux;
    }
        
    public void actualizar(int pos, int valor){
        nodoDoble val=obtenerNodo(pos);
        val.setDato(valor);
    }
    
    public void insertarInicio(int valor){
        nodoDoble nuevo = new nodoDoble(valor);
        
        if(estaVacia()){
            cola=nuevo;
            tamanio++;
        }else{
            cabeza.setAnterior(nuevo);
            nuevo.setSiguiente(cabeza);
        }
        tamanio++;
        cabeza=nuevo;
    }
    
    public void insertarfinal(int valor){
        nodoDoble nuevo = new nodoDoble(valor);
        
        if(estaVacia()){
            cabeza=nuevo;
        }else{
            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
        }
        tamanio++;
        cola=nuevo;   
    }
    
    public int eliminarInicio() {
        if (estaVacia()) {
            throw new IllegalStateException("No se puede eliminar con la lista vacia");
        }

        int dato = cabeza.getDato();
        cabeza=cabeza.getSiguiente();
        cabeza.getAnterior().setSiguiente(null);
        cabeza.setAnterior(null);
        tamanio--;
        return dato; 
    }
}