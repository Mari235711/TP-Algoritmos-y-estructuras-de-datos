package aed;

public class Usuarios implements Comparable<Usuarios>{
    private int id;
    private int monto;

    public Usuarios(int id, int monto){
        this.id = id;
        this.monto = monto;
    }
    public int id(){
        return id;
    }
    public int monto(){
        return monto;
    }
    public void cambiarMonto(int x){
        monto += x;
    }
    @Override
    public int compareTo(Usuarios otro){
        if (this.monto < otro.monto){
            return -1;
        }
        if (this.monto > otro.monto){
            return 1;
        }
        else{
            if(this.id < otro.id){
                return 1;
            }
            else{
                return -1;
            }
        }
    }
    public boolean equals(Usuarios otro) {
        return (this.id == otro.id && this.monto == otro.monto);
    }
}
