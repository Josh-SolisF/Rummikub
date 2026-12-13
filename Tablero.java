import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Tablero {
    private List<Ficha> mazo;
    private List<Jugador> jugadores;
    private int jugadoractual;
    private int cant;

    public Tablero(int cantJugadores) {this.cant = cantJugadores;
        List<Jugador> jugadoresU = new ArrayList<>();
        setJugadorActual(0);
        List<Ficha> fichas = new ArrayList<>();
        for (int numero = 1; numero <= 13; numero++) {                //crear todas las fichas
            for (String color : new String[]{"RED", "BLUE", "YELLOW", "BLACK"}) {
                fichas.add(new Ficha(numero, color, false));
                fichas.add(new Ficha(numero, color, false));
            }
        }
        fichas.add(new Ficha(30, "no", true));
        fichas.add(new Ficha(30, "no", true));
        Collections.shuffle(fichas);
        this.mazo = fichas;
        for (int i = 1; i <= cantJugadores; i++) {
            String nombre = (String) JOptionPane.showInputDialog(       ///Ventana para poner el nombre del jugador
                    null,
                    "Introduzca el nombre del jugador " + i + ":",
                    "Nombre del Jugador",
                    JOptionPane.PLAIN_MESSAGE,
                    null, 
                    null,
                    ""
            );

            Jugador Temp = new Jugador(nombre, i);
            Temp.generarMazo(fichas);
            jugadoresU.add(Temp);
        }
        this.jugadores = jugadoresU;
    }
    public int getCant(){
        return cant;
    }
    public List<Ficha> getMazo(){
        return mazo;
    }
    public void setJugadores(List<Jugador> Ordenando){
        this.jugadores = Ordenando;
    }
    public void setMazo(List<Ficha> Actu){
        this.mazo = Actu;
    }
    public List<Jugador> getP(){return jugadores;}

    public void setJugadorActual(int N){
        this.jugadoractual = N%(cant);
    }
    public int actual(){
        return this.jugadoractual;
    }

    public void comer(){                //El jugador come una carta
        int N = jugadoractual;
        Ficha temp = this.mazo.get(0);
        this.mazo.remove(0);
        this.jugadores.get(N).comer(temp);
    }


    public void crear(){                     //Crea las fichas si se reinicia el juego
        List<Ficha> fichas = new ArrayList<>();
        for (int numero = 1; numero <= 13; numero++) {
            for (String color : new String[]{"RED", "BLUE", "YELLOW", "BLACK"}) {
                fichas.add(new Ficha(numero, color, false));
                fichas.add(new Ficha(numero, color, false));
            }
        }
        fichas.add(new Ficha(0, "no", true));
        fichas.add(new Ficha(0, "no", true));
        Collections.shuffle(fichas);
        this.mazo = fichas;
    }
    public void recrear(List<Jugador> Players){      //Restablecer los valores para jugar otra vez
        List<Ficha> Nuevo = new ArrayList<>();
        this.mazo = Nuevo;
        crear();
        List<Ficha> Temp = mazo;
        for(Jugador Player : Players){
            Player.reiniciarMano();
            Temp = Player.generarMazo(Temp);
        }
        this.mazo = Temp;
     }
}
