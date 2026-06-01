package aed;

public class objetoParaHeap <T extends Comparable<T>> {
    private T objeto;
    private Handle<T> pos;

    public objetoParaHeap(T obj, Handle<T> pos){
        this.objeto = obj;
        this.pos = pos;
    }
    public T objeto(){
        return objeto;
    }
    public Handle<T> pos(){
        return pos;
    }
    
}
