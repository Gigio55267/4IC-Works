public class Pila<T> {

    private class Nodo<T> {

        private T dato;
        private Nodo successivo;

        public Nodo getSuccessivo() {
            return successivo;
        }

        public void setSuccessivo(Nodo successivo) {
            this.successivo = successivo;
        }

        public T getDato() {
            return dato;
        }

        public void setDato(T dato) {
            this.dato = dato;
        }

        public Nodo(T dato){
            
            this.dato = dato;
        }

        public Nodo(T dato , Nodo next){

            this.dato = dato;
            this.successivo = next;
        }
    }

    private Nodo testa;

    public void push(T dato){
        if (testa == null){
            testa = new Nodo<T>(dato);
        }
        else{
            Nodo n = new Nodo<T>(dato, testa);
            testa = n;
        }

    }

    public T pop(){
        if (testa== null ) return null;
        else {
            T scan = (T) testa.getDato();
            testa = testa.getSuccessivo();
            return scan;
        }
    }

    public T peek(){
        return (this.testa == null) ? null : (T) testa.getDato();
    }

    public void consulta(int index){
        
        Nodo scan = testa;
        for (int i = 0; i < index - 1; i++) {
            if (scan.getSuccessivo() == null || index < 0) throw new IndexOutOfBoundsException("valore non presente");
            scan = scan.getSuccessivo();
        }
        System.out.println(scan.getDato());
    }
// metodo per poter scorrere la rubrica all infinito
    public void consultainfinity(int index){
        Nodo scan = testa;
        int conter = 1;
        //cerca l'ultimo elemento della lista cosi da inpostagli testa come sucessivo e cosi rendere circolare la lista
        while (conter>0) {
            if (scan.getSuccessivo()==null) {
                scan.setSuccessivo(testa);
                conter = -1;
            }
            scan = scan.getSuccessivo();
        }
        scan=testa;
        for (int i = 0; i < index - 1; i++) {
            if (scan.getSuccessivo() == null || index < 0) throw new IndexOutOfBoundsException("valore non presente");
            scan = scan.getSuccessivo();
        }
        System.out.println(scan.getDato());
    }
}