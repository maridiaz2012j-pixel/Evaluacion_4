package servicios;

import modelos.Nodo;
import modelos.NotaMusical;

public class Melodia {

    private Nodo cabeza;
    private Nodo seleccionado;

    public void agregar(NotaMusical nota) {
        Nodo nuevo = new Nodo(nota);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo aux = cabeza;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
    }

    public boolean seleccionar(int index) {
        Nodo aux = cabeza;
        int i = 0;
        while (aux != null) {
            if (i == index) {
                seleccionado = aux;
                return true;
            }
            aux = aux.siguiente;
            i++;
        }
        return false;
    }

    public void eliminar() {
        if (cabeza == null || seleccionado == null) return;

        if (cabeza == seleccionado) {
            cabeza = cabeza.siguiente;
            seleccionado = null;
            return;
        }

        Nodo aux = cabeza;
        while (aux.siguiente != seleccionado) {
            aux = aux.siguiente;
        }

        aux.siguiente = seleccionado.siguiente;
        seleccionado = null;
    }

    public Nodo getCabeza() {
        return cabeza;
    }
}