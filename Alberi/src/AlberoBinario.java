
import java.util.function.Consumer;

public class AlberoBinario<T>{

    private NodoAlbero radice;

    private class NodoAlbero{
        private T dato;
        private NodoAlbero sx;
        private NodoAlbero dx;

        public NodoAlbero(T dato, AlberoBinario.NodoAlbero sx, AlberoBinario.NodoAlbero dx) {
            this.dato = dato;
            this.sx = sx;
            this.dx = dx;
        }

        public NodoAlbero getDx() {
            return dx;
        }

        public void setDx(NodoAlbero dx) {
            this.dx = dx;
        }

        public NodoAlbero getSx() {
            return sx;
        }

        public void setSx(NodoAlbero sx) {
            this.sx = sx;
        }

        public T getDato() {
            return dato;
        }

        public void setDato(T dato) {
            this.dato = dato;
        }
    }
    public void preordine(Consumer<T> c){ // radice sx dx 
        this.preordineAux(c,this.radice);
    } 
    private void preordineAux(Consumer<T> c , NodoAlbero n){
        if (n == null) return;
        c.accept(n.getDato());
        preordineAux(c, n.getSx());
        preordineAux(c, n.getDx());
    }
    public void ordine(Consumer<T> c){ // sx radice dx
        this.ordineAux(c,this.radice);
    }
    private void ordineAux(Consumer c , NodoAlbero n){
        if (n == null) return;
        preordineAux(c, n.getSx());
        c.accept(n.getDato());
        preordineAux(c, n.getDx());
    }
    public void postordine(Consumer<T> c){ // sx radice dx
        this.ordineAux(c,this.radice);
    }
    private void postordineAux(Consumer c , NodoAlbero n){ // sx dx radice
        if (n == null) return;
        preordineAux(c, n.getSx());
        preordineAux(c, n.getDx());
        c.accept(n.getDato());
        
    }
}