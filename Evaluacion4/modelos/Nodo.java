package modelos;

public class Nodo {
    private NotaMusical nota;
    public Nodo siguiente;

    public Nodo(NotaMusical nota) {
        this.nota = nota;
    }

    public NotaMusical getNota() {
        return nota;
    }

    public void setNota(NotaMusical nota) {
        this.nota = nota;
    }
}