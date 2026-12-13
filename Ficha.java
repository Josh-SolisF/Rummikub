public class Ficha{
    private int valor;             //numero de la ficha
    private String color;          // Color de la ficha
    private boolean comodin;       //true si es comodin
    private boolean vacia;         //Sirve para establecer los espacios vacios de la matriz
    private boolean primeras;      //Sirve para no hacer grupos o escaleras con fichas ya usadas en la primer jugada
    

    public Ficha(int valorU, String colorU, boolean comodinU){       //Crea la ficha
        this.valor = valorU;
        this.color = colorU;
        this.comodin = comodinU;
    }
    public int getNumero(){
        return valor;
    }
    public String getColor(){
        return color;
    }
    public void setColor(String colorU){
        this.color = colorU;
    }
    public boolean comodin(){                                            // Se comprueba si es comodin
        return comodin;
    }

    public void setVaciedad(boolean vacio){this.vacia = vacio;}
    public boolean getVacia(){return this.vacia;}

    public void setPrimera(boolean prim){this.primeras = prim;}
    public boolean getPrimera(){return this.primeras;}
}
