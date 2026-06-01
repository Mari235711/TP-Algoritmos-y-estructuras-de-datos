package aed;

public class Handle<T> {
    private int posicion;
    private ListaEnlazada<T>.Nodo nodo;
    
    public int posicion(){
        return posicion;
    }
    public Handle(ListaEnlazada<T>.Nodo n, int pos){
        this.nodo = n;
        this.posicion = pos;
    }
    public ListaEnlazada<T>.Nodo nodo(){
        return nodo;
    }

    public void cambiarPosicion(int x){
        posicion = x;
    }
    public void cambiarNodo(ListaEnlazada<T>.Nodo n){
        nodo = n;
    }
}
