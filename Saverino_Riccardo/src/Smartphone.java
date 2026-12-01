public class Smartphone {

    private int dovemiTrovo = 0;
    public int getDovemiTrovo() {
        return dovemiTrovo;
    }

    public void setDovemiTrovo(int dovemiTrovo) {
        this.dovemiTrovo = dovemiTrovo;
    }

    private Pila<Chiamate> chiamate = new Pila<>();

    public void addNunber(Chiamate c){
        chiamate.push(c);
    }

    public void remuveNumber(){
        chiamate.pop();
    }
    // metodo per consultare un elemento della lista
    public void consulta(){
        chiamate.consulta(dovemiTrovo);
    }
    
    // metodo per poter scorrere la rubrica all infinito
    public void consultainfinity(){
        chiamate.consultainfinity(dovemiTrovo);
    }

    

}
