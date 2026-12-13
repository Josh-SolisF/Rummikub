import java.util.ArrayList;
import java.util.List;

public class Jugador{                                   //Se crea el jugador
    private String nombre;
    private int numero;        //Posicion de jugadores
    private List<Ficha> mano;  //Fichas actuales del jugador
    private boolean primera;   //Se establece si es la primera vez que juega
    private Integer puntuacion;
    private List<Integer> registroPuntos;
    private boolean vacio;

    public Jugador(String nombreU, int numeroU){
        List<Integer> registro = new ArrayList<>();
        this.registroPuntos = registro;
        List<Ficha> fichas = new ArrayList<>();
        this.mano = fichas;
        this.nombre = nombreU;
        this.numero = numeroU;
        this.primera = true;
    }
    public List<Ficha> generarMazo(List<Ficha> temp){
        for(int i = 0; i<=13; i++){
            Ficha ficha = temp.get(0);
            mano.add(ficha);
            temp.remove(0);
        }
        return temp;
    }
    public void primera(boolean U){this.primera = U;}  ///"El jugador ya hizo su primer jugada"
    public boolean check(){return primera;}    
    public void setVacia(boolean bol){this.vacio = bol;} 
    public boolean vaciedad(){return vacio;} 
    public void reiniciarMano(){
        List<Ficha> Nueva = new ArrayList<>();
        this.mano = Nueva;
    }
    public List<Ficha> getMano(){return mano;} //Obtiene la mano actual del jugador
    public int getNum(){return numero;}        //Se obtiene que numero de jugador es 
    public String getNombre(){return nombre;}  //Se obtiene el nombre
    public void setNombre(String nombreset){this.nombre = nombreset;}

    public void comer(Ficha temp){             //Se utiliza desde tablero despues de presionar el botón "comer"
        this.mano.add(temp);
    }

    public void setMano(List<Ficha> Manu){
        this.mano = Manu;
    }

    public int getPuntos(){return this.puntuacion;}
    public void setPuntos(int puntuacionset){this.puntuacion = puntuacionset;}
    public void setRe(Integer Puntos){
        this.registroPuntos.add(Puntos);
    }
    public List<Integer> getRe(){
        return registroPuntos;
    }


}
