/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.listadoble;

/**
 *
 * @author Youletee
 */
public class ListaDoble {
    private int tamanio;
    private nodoDoble cabeza;
    private nodoDoble cola;
    
    public ListaDoble(){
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
    
    // Imprime la lista de la cola a la cabeza (usando anterior)
    public String toStringReversa(){
        String res="null";
        nodoDoble aux=cola;
        while(aux!=null){
            res += "["+aux.getDato()+"]->";
            aux=aux.getAnterior();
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
        if(cabeza==cola){
            // solo hay un elemento
            cabeza=null;
            cola=null;
        }else{
            cabeza=cabeza.getSiguiente();
            cabeza.getAnterior().setSiguiente(null);
            cabeza.setAnterior(null);
        }
        tamanio--;
        return dato; 
    }
    
    // Inserta un dato en la posicion indicada (de 1 a tamanio+1)
    public void insertarEnPosicion(int pos, int dato){
        if(pos<=0 || pos>tamanio+1){
            throw new IllegalStateException("Valor fuera de rango");
        }
        if(pos==1){
            insertarInicio(dato);
        }else if(pos==tamanio+1){
            insertarfinal(dato);
        }else{
            nodoDoble nuevo = new nodoDoble(dato);
            nodoDoble aux=obtenerNodo(pos);        // nodo que queda despues del nuevo
            nodoDoble ant=aux.getAnterior();       // nodo que queda antes del nuevo
            
            nuevo.setSiguiente(aux);
            nuevo.setAnterior(ant);
            ant.setSiguiente(nuevo);
            aux.setAnterior(nuevo);
            tamanio++;
        }
    }
    
    // Elimina el ultimo nodo, regresa false si la lista esta vacia
    public boolean eliminarUltimo(){
        if(estaVacia()){
            return false;
        }
        if(cabeza==cola){
            // solo hay un elemento
            cabeza=null;
            cola=null;
        }else{
            cola=cola.getAnterior();
            cola.getSiguiente().setAnterior(null);
            cola.setSiguiente(null);
        }
        tamanio--;
        return true;
    }
    
    // Elimina el nodo de la posicion indicada y regresa su dato
    public int eliminarEnPosicion(int pos){
        if(pos<=0 || pos>tamanio){
            throw new IllegalStateException("Valor fuera de rango");
        }
        int dato;
        if(pos==1){
            dato=eliminarInicio();
        }else if(pos==tamanio){
            dato=cola.getDato();
            eliminarUltimo();
        }else{
            nodoDoble aux=obtenerNodo(pos);
            dato=aux.getDato();
            aux.getAnterior().setSiguiente(aux.getSiguiente());
            aux.getSiguiente().setAnterior(aux.getAnterior());
            aux.setSiguiente(null);
            aux.setAnterior(null);
            tamanio--;
        }
        return dato;
    }
    
    // Elimina el primer nodo que tenga el valor x
    public boolean eliminarPorValor(int x){
        nodoDoble aux=cabeza;
        int pos=1;
        while(aux!=null){
            if(aux.getDato()==x){
                eliminarEnPosicion(pos);
                return true;
            }
            aux=aux.getSiguiente();
            pos++;
        }
        return false;
    }
    
    // Inserta el dato manteniendo la lista ordenada de menor a mayor
    public void insertarOrdenado(int dato){
        if(estaVacia() || dato<=cabeza.getDato()){
            insertarInicio(dato);
        }else if(dato>=cola.getDato()){
            insertarfinal(dato);
        }else{
            nodoDoble aux=cabeza;
            while(aux.getDato()<dato){
                aux=aux.getSiguiente();
            }
            nodoDoble ant=aux.getAnterior();
            nodoDoble nuevo=new nodoDoble(dato);
            
            nuevo.setSiguiente(aux);
            nuevo.setAnterior(ant);
            ant.setSiguiente(nuevo);
            aux.setAnterior(nuevo);
            tamanio++;
        }
    }
}
