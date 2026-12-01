
import java.util.Scanner;

public class DisplaiMacchina {
    public static void main(String[] args) throws Exception {
        Scanner s = new Scanner(System.in);
        Boolean w = true;
        Smartphone m = new Smartphone();
        while (w) { 
            System.out.println("----menu selezione----");
            System.out.println("digitare 1 per inserire una chiamata alla rubrica");
            System.out.println("digitare 2 per rimuovere una chiamata alla rubrica");
            System.out.println("digitare 3 per muoverti in avanti nella rubrica di 1 chiamata ");
            System.out.println("digitare 4 per andare indietro  di una chiamata");
             System.out.println("digitare 5 per inserire una chiamata alla rubrica con nome");
            System.out.println("digitare 6 per uscire");
            int n = s.nextInt();
            switch (n) {
                case 1:
                    System.out.println("ntel");
                    String tel = s.nextLine();
                    tel = s.nextLine();
                    System.out.println("direzione");
                    String dir = s.nextLine();
                    Chiamate c = new Chiamate(tel, dir);
                    m.addNunber(c);
                    break;
                case 2:
                    m.remuveNumber();
                    break;
                case 3:
                    m.consultainfinity();
                    m.setDovemiTrovo(m.getDovemiTrovo()+1);
                    break;
                case 4:
                    m.consultainfinity();
                    m.setDovemiTrovo(m.getDovemiTrovo()-1);
                    break;
                case 5:
                    System.out.println("nome");
                    String nom = s.nextLine();
                    nom = s.nextLine();
                    System.out.println("n tel");
                    String te = s.nextLine();
                    System.out.println("direzione");
                    String di = s.nextLine();
                    Chiamate d = new Chiamate(nom, te, di);
                    m.addNunber(d);
                    break;
                case 6:
                    w = false;
                    break;
            
                default:
                    break;
            }
        }

    }
}
