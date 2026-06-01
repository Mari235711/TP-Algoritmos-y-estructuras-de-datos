package aed;

public class ListaEnlazada<T>  {
    private Nodo primero; 
    private Nodo ultimo; 

    public class Nodo {
        // Completar
        T valor;
        Nodo atras;
        Nodo sig;
        Nodo(T v) {
            valor= v;
            atras=null;
            sig = null;
        }
    }
    public Nodo devolverUltimo(){
        return ultimo;
    }

    public ListaEnlazada() {
        primero = null;
        ultimo = null;
    }

        public void eliminar(Nodo e) { 
		/* Este "eliminar" siempre elimina el ultimo elemento o el primero
                   que son atributos privados de la clase listaEnlazada, 
		   entonces este eliminar cuesta O(1). Porque son condicionales
     	           con costo constante y en cada bloque de cada condicion se ejecutan 
		   operaciones de coste constante.
     		*/
            if (primero == ultimo && primero == e){
                primero = null;
                ultimo = null;
            }
            else if (e == ultimo){
                ultimo.atras.sig = null;
                ultimo = ultimo.atras;
            }else if (e == primero){
                primero.sig.atras = null;
                primero.sig.atras = null;
                primero = primero.sig;
            }
            else{
                e.atras.sig = e.sig;
                e.sig.atras = e.atras;
            }
        }
    public int longitud() {// O(n) siendo n la longitud de la lista enlazada

        Nodo actual = primero; 
        int res = 0;
        while (actual != null ){
            actual = actual.sig;
            res +=1;
        }
        return res;
    }

    

    public void agregarAtras(T elem) {// O(1) bloques condicionales y asignaciones de costo constante
        Nodo nuevo = new Nodo(elem);
        nuevo.atras = ultimo;
        if (longitud() == 0){
            primero= nuevo;
            ultimo= nuevo;
        }
        else{
            ultimo.sig = nuevo;
        }

        ultimo = nuevo;
        }
    
    @Override
    public String toString() {
        String res = "[";
        Nodo actual = primero;

        while (actual != null){
            if (longitud() == 1){
                res += actual.valor.toString() + "]";
                return res;
            }
            else{
                res += actual.valor + ", ";
                actual = actual.sig;
            }
        } 
        return res;
}
    private class ListaIterador implements Iterador<T> {
        Nodo it;
        ListaIterador(){
            it=null;
        }

        public boolean haySiguiente() {
	        if (it==null){
                return primero!=null;
            }
            else{
                return it.sig!=null;
            }
        }
        
        public boolean hayAnterior() {
	        return it!=null;
        }

        public T siguiente() {
	        if (it==null){
                it=primero;
                return it.valor;
            }
            else{
                it=it.sig;
                return it.valor;
            }
        }
        
        public T anterior() {
            if (it.atras==null){
                it=it.atras;
                return primero.valor;
            }
            else{
                it=it.atras;
                return it.sig.valor;
            }
        }
    }

    public Iterador<T> iterador() {
	    return new ListaIterador();
    }

}
