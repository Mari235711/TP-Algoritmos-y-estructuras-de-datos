package aed;

import java.util.ArrayList;

public class Berretacoin {
    private ListaEnlazada<Transaccion> ultimoBloqueParaListaEnlazada;
    private Heap<Transaccion> heapTransacciones;
    private ArrayList<Handle<Usuarios>> listaUsuarios;
    private Heap<Usuarios> heapUsuarios;
    private int montoTotal;
    private int cantBloques;
    private ArrayList<ListaEnlazada.Nodo> listaHandlesT;
//nb cantidad de transacciones, P usuarios
    public Berretacoin(int n_usuarios){ 
        /* Inicializa el heap de usuarios ordenado por montos*/
        listaUsuarios = new ArrayList<Handle<Usuarios>>(n_usuarios); //IMP Como lo inicializamos con tamaño n_usuario cuesta O(n_usuarios)
        ArrayList<objetoParaHeap<Usuarios>> listaParaHeap = new ArrayList<>(n_usuarios); //IMP Como lo inicializamos con tamaño n_usuario cuesta O(n_usuarios)
        for (int i = 0; i < n_usuarios; i++) {// este for se ejecuta P veces (dentro todo es constante)
            Usuarios nuevoUsuario = new Usuarios( i+1 , 0);
            Handle<Usuarios> handle = new Handle<Usuarios>(null, i); 
            listaUsuarios.add(handle);
            objetoParaHeap<Usuarios> objetoConHandle = new objetoParaHeap<Usuarios>(nuevoUsuario, handle);
            listaParaHeap.add(objetoConHandle);
        }
        heapUsuarios = new Heap<Usuarios>(listaParaHeap); 
        montoTotal = 0;
        cantBloques = 0;
    }//            Final = O(P)  

    public void agregarBloque(Transaccion[] transacciones){ 
        ArrayList<objetoParaHeap<Transaccion>> ultimoBloqueParaHeap = new ArrayList<objetoParaHeap<Transaccion>> (transacciones.length);// complejidad O(nb)
        ultimoBloqueParaListaEnlazada = new ListaEnlazada<Transaccion>();
        listaHandlesT = new ArrayList<ListaEnlazada.Nodo>(transacciones.length);
        montoTotal = 0;
        int i = 0;
        int idC, idV, monto;
        for (Transaccion transaccion : transacciones) {// El for se va a ejecutar nb veces, la cantidad de transacciones. Todas las lineas tienen complejidad constante menos las especificadas
            idC = transaccion.id_comprador();
            idV = transaccion.id_vendedor();
            monto = transaccion.monto();ultimoBloqueParaListaEnlazada.agregarAtras(transaccion);
            listaHandlesT.add(ultimoBloqueParaListaEnlazada.devolverUltimo());
            Handle<Transaccion> handle = new Handle<Transaccion>(ultimoBloqueParaListaEnlazada.devolverUltimo(), i);  
            objetoParaHeap<Transaccion> objetito = new objetoParaHeap<Transaccion>(transaccion, handle);
            ultimoBloqueParaHeap.add(objetito);
            //comprador
            if (idC != 0){
                Usuarios usuarioAux = heapUsuarios.listaHeap().get(listaUsuarios.get(idC-1).posicion()).objeto();
                usuarioAux.cambiarMonto(- monto);
                heapUsuarios.SiftDown(listaUsuarios.get(idC-1).posicion());} // log(P).
            //vendedor
            Usuarios usuarioAux2 = heapUsuarios.listaHeap().get(listaUsuarios.get(idV-1).posicion()).objeto();
            usuarioAux2.cambiarMonto(monto);
            heapUsuarios.SiftUp(listaUsuarios.get(idV-1).posicion());// log(P).
            //sumar monto()
            if(idC != 0)
                montoTotal += monto;
            i++;
        }
        heapTransacciones = new Heap<Transaccion>(ultimoBloqueParaHeap); 
        cantBloques ++; // 
    }// La complejidad total queda:    O(nb) + O(nb(log(P))) + O(nb) = O(nb * (1 +  log(P) + 1)) = O(nb * log(P))


    public Transaccion txMayorValorUltimoBloque(){ 
        //Devuelve el primer elemento del max-heap de transacciones
        if (heapTransacciones.size() == 0)
            return null;
        Transaccion res = heapTransacciones.obtenerMaximo().objeto();
        return res;
    }//Final = O(1).


    public Transaccion[] txUltimoBloque(){
        // Copia cada transacción en res
        int tam = heapTransacciones.size();
        Transaccion[] res = new Transaccion[tam];
        if (heapTransacciones.size() > 0){
            Iterador<Transaccion> it = ultimoBloqueParaListaEnlazada.iterador();
            int i = 0;
            while (it.haySiguiente()){ // Este while se va a ejecutar nb veces y lo que hay adentro tiene complejidad constante
                res [i] = it.siguiente();
                i++;
        }}
        return res;
    }//Final = O(nb).

    public int maximoTenedor(){ 
        /* Devuelve el id del primer elemento del max-heap de usuarios ordenado por montos:
           Final = O(1).
        */
        Usuarios res = heapUsuarios.obtenerMaximo().objeto();
        return res.id();
    }

    public int montoMedioUltimoBloque(){
        /* Todas las lineas tienen complejidad constante y no hay ciclos, solo condicionales. Es casi una formula
	   Final = O(1).
        */
    if(cantBloques < 3000){
        if (heapTransacciones.size() == 1){
            return 0;
        }
        return montoTotal / (heapTransacciones.size() -1);
    }else if (heapTransacciones.size() == 0)
        return 0;
    else{
        return montoTotal / heapTransacciones.size();
    }
    }

    public void hackearTx(){
        objetoParaHeap<Transaccion> trans = heapTransacciones.extraerMaximo(); // complejidad log(nb)
        if(trans.objeto().id_comprador() != 0){
            heapUsuarios.listaHeap().get(listaUsuarios.get(trans.objeto().id_comprador() - 1).posicion()).objeto().cambiarMonto(trans.objeto().monto());
            heapUsuarios.SiftUp(listaUsuarios.get(trans.objeto().id_comprador() - 1).posicion()); // complejidad log(P)
        }
        heapUsuarios.listaHeap().get(listaUsuarios.get(trans.objeto().id_vendedor() - 1).posicion()).objeto().cambiarMonto(- trans.objeto().monto());
        heapUsuarios.SiftDown(listaUsuarios.get(trans.objeto().id_vendedor() - 1).posicion());// complejidad log(P)
        ListaEnlazada.Nodo e = listaHandlesT.get(trans.objeto().id());
        ultimoBloqueParaListaEnlazada.eliminar(e); //constante porque no tenés que recorrer todos los nodos.
        listaHandlesT.set(trans.objeto().id(), null);
        if(trans.objeto().id_comprador() != 0)
            montoTotal -= trans.objeto().monto();
        }// O(log(nb)) + O(log(P))+ O(log(P)) = O (log(nb)) + O(2 * log(P)) = log(nb) + log(P)

}
/*objetoParaHeap<Transaccion> res = heapTransacciones.listaHeap().get(0);
        heapTransacciones.listaHeap().set(0, heapTransacciones.listaHeap().get(heapTransacciones.size() - 1));
        heapTransacciones.listaHeap().remove(heapTransacciones.size() - 1);
        heapTransacciones.SiftDown(0);*/