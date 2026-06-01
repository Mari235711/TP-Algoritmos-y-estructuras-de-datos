package aed;

import java.util.ArrayList;

public class Heap <T extends Comparable <T>>{
    private ArrayList<objetoParaHeap<T>> colaPrioridad;

    public Heap(ArrayList<objetoParaHeap<T>> array){
        this.colaPrioridad = array;
        Floyd(); //deberia ser algo asi, qeu no este en beeretacoin sino cuando se inicia el heap. // complejidad O(nb)
    }
    public ArrayList<objetoParaHeap<T>> listaHeap(){
        return colaPrioridad;
    }
    public objetoParaHeap<T> obtenerMaximo(){
        if(colaPrioridad.isEmpty())
	    return null;
        return colaPrioridad.get(0);
    }
    public int size(){
        return colaPrioridad.size();
    }
    public objetoParaHeap<T> extraerMaximo(){
        if(colaPrioridad.isEmpty())
	    return null;
        objetoParaHeap<T> res = obtenerMaximo();
        colaPrioridad.set(0,colaPrioridad.get(colaPrioridad.size()-1));
        colaPrioridad.remove(colaPrioridad.size()-1);
        SiftDown(0);
        return res;
    }
    public void swap(int a, int b){ // Complejidad constante
        objetoParaHeap<T> aux =  colaPrioridad.get(a);
        objetoParaHeap<T> aux2 =  colaPrioridad.get(b);
        aux.pos().cambiarPosicion(b) ;
        aux2.pos().cambiarPosicion(a) ;
        colaPrioridad.set(a, aux2);
        colaPrioridad.set(b, aux);
    }

    public boolean tienePadre(int pos){
        return pos>= 1;
    }

    public void SiftUp(int pos){
	    /* El peor caso de sift up de cualquier heap, 
               seria tener que recorrer la altura del arbol completa, asi que
	       costo : O(nlog(n))
            */
        while(tienePadre(pos)){
            int padre = (pos - 1) / 2;
            if(colaPrioridad.get(pos).objeto().compareTo(colaPrioridad.get(padre).objeto()) > 0){
                swap(pos, padre);
                pos = padre;
            }
            else{
                break;
            }
        }
    }

public int cantHijos(int a){// Funcion matematica con variables pasadas por parametro ==> costo : O(1)
    if (colaPrioridad.size()> (a * 2 + 2)){
        return 2;
    }
    else if(colaPrioridad.size()-1== (a * 2 + 1)){
        return 1;
    }
    else{
        return 0;
    }
}
 
    public void SiftDown (int pos){//analogo a siftUp
        while(cantHijos(pos) > 0){ // si tiene al menos un hijo
            int izquierdo = pos * 2 + 1;//hijo izq
            if (cantHijos(pos) == 2) {// si tiene dos hijos
                int derecho = pos *2 +2;// hijo der
                if (colaPrioridad.get(izquierdo).objeto().compareTo(colaPrioridad.get(derecho).objeto())== -1) {
                    //si el derecho es el mas grande entre los hijos
                    if (colaPrioridad.get(pos).objeto().compareTo(colaPrioridad.get(derecho).objeto()) == -1){//si el padre es menor al hijo derecho
                        swap(pos, derecho);
                        pos = derecho;
                    }
                    else{
                        break;
                    }
                }else if (colaPrioridad.get(izquierdo).objeto().compareTo(colaPrioridad.get(derecho).objeto())== 1){//si el hijo de la izquierda es el más grande entre los hijos
                    if (colaPrioridad.get(pos).objeto().compareTo(colaPrioridad.get(izquierdo).objeto()) == -1){//si el padre es menor al hijo izquierdo
                        swap(izquierdo, pos);
                        pos = izquierdo;
                    } 
                    else{
                        break;
                    }
                }
            } 
            else{ //tiene un solo hijo(va a la izquierda) 
                if (colaPrioridad.get(pos).objeto().compareTo(colaPrioridad.get(izquierdo).objeto()) == -1){//si el padre es menor al hijo izquierdo
                    swap(izquierdo, pos);
                    pos = izquierdo;
                }
                 else{
                        break;
                    }
            }
        }
    }


    public int padre (int posicion){// Funcion matematica con variables pasadas por parametro ==> costo : O(1)
        if (posicion % 2 == 0) //hijo derecho
            posicion -=2;
        else {// hijoizquierdo
            posicion -= 1;}
        if (posicion >=0)
            return posicion/ 2;
        else 
            return -1;}
    
    public void Floyd(){// cantidad maxima de swaps n ==> O(n)
        int tam = colaPrioridad.size();
        int x =0; 
        if (tam != 1){
            if (tam % 2 == 0){// caso hijo izquierdo, unico
                if (colaPrioridad.get((tam-2)/2).objeto().compareTo(colaPrioridad.get(tam - 1).objeto()) == -1)
                    swap((tam-2)/2,tam-1);
                x = tam - 2;
            }else{ // caso hijo derecho, 2 hijos
                if (colaPrioridad.get((tam-2)/2).objeto().compareTo(colaPrioridad.get(tam-1).objeto())== -1 || colaPrioridad.get((tam-2)/2).objeto().compareTo(colaPrioridad.get(tam-2).objeto()) == -1)
                    SiftDown(padre(tam-2));
                x = tam - 3;
                }}
        for (int i = x; i >0; i = i-2) {
            if(colaPrioridad.get(padre(i)).objeto().compareTo(colaPrioridad.get(i).objeto()) == -1 || colaPrioridad.get(padre(i)).objeto().compareTo((colaPrioridad.get(i-1)).objeto()) == -1){
                SiftDown(padre(i));
        }
    }
}
}
