// la classe salva il numero di telefono il nome e se e lui a chiamre o riceve la chiamata
public class Chiamate {
    private String nome;
    private final String nTelefono;
    private String direzione;

    public Chiamate(String nOME, String nTelefono, String direzione) {
        nome = nOME;
        this.nTelefono = nTelefono;
        this.direzione = direzione;
    }
    
    public Chiamate(String nTelefono,String direzione){
        this.nome = "sconosciuto";
        this.nTelefono = nTelefono;
        this.direzione = direzione;
    }

    @Override
    public String toString() {
        return "Chiamate [nome=" + nome + ", nTelefono=" + nTelefono + ", direzione=" + direzione + "]";
    } 
}
