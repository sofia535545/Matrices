
package matricesdispersas;


public class Nodo {
    //Atributos
   
    private int Dato, f, c;
    private Nodo Liga, Lf, Lc;
    
    //Constructor
    
    public Nodo(int f, int c, int Dato){
        this.Dato = Dato;
        this.f = f;
        this.c = c;
        this.Liga = null;
        this.Lf = this;
        this.Lc = this;
    }
    
    //Get - set

    public int getDato() {
        return Dato;
    }

    public void setDato(int Dato) {
        this.Dato = Dato;
    }

    public int getF() {
        return f;
    }

    public void setF(int f) {
        this.f = f;
    }

    public int getC() {
        return c;
    }

    public void setC(int c) {
        this.c = c;
    }

    public Nodo getLiga() {
        return Liga;
    }

    public void setLiga(Nodo Liga) {
        this.Liga = Liga;
    }

    public Nodo getLf() {
        return Lf;
    }

    public void setLf(Nodo Lf) {
        this.Lf = Lf;
    }

    public Nodo getLc() {
        return Lc;
    }

    public void setLc(Nodo Lc) {
        this.Lc = Lc;
    }
    
}
