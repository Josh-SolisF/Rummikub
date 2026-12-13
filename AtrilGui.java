import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AtrilGui extends JPanel {
    private JPanel panelTablero;
    private List<Ficha> fichasJugador;
    private List<Guificha> gMano;
    private List<Ficha> copia;

    public AtrilGui(List<Ficha> fichasJugador) {
        this.fichasJugador = fichasJugador;
        this.copia = fichasJugador;                         //Se guarda la lista en caso de que la jugada sea inválida

        JPanel atrilBackground = new JPanel();
        atrilBackground.setBackground(new Color(128, 0, 128)); 

        setLayout(new BorderLayout());

        panelTablero = new JPanel();
        panelTablero.setLayout(new GridLayout(2, 30, 5, 10)); 

        List<Guificha> gMano = new ArrayList<>();  //Se crean las Guifichas que se verán en el atril
        for (Ficha ficha : fichasJugador) {
            Guificha guificha = new Guificha(ficha, true, false);
            guificha.setPreferredSize(new Dimension(50, 80)); 
            panelTablero.add(guificha);
            gMano.add(guificha);
        }
        this.gMano = gMano;

        JScrollPane scrollPane = new JScrollPane(panelTablero); //Se planeaba hacer un scroll para facilitar la vista
        atrilBackground.add(scrollPane);                           //pero se descartó y ahora se ve como una matriz
        add(atrilBackground, BorderLayout.CENTER);                   //pero se sigue viendo en un JScroll
        
    }

    public List<Ficha> getgMano() {                                             
        List<Ficha> ManoJugador = new ArrayList<>();
        for (Guificha GFicha : gMano) {
            if (!GFicha.getFicha().getVacia()) {
                ManoJugador.add(GFicha.getFicha());
            }
        }
        return ManoJugador;
    }

    public List<Ficha> repaldo() {                      //Se recupera la lista
        return copia;
    }

    public boolean comparar(){                            //Se asegura de que el jugador haya hecho una jugada
        List<Ficha> Final = getgMano();
        List<Ficha> Inicial = repaldo();
        if(Final.size() != Inicial.size()) return false;
        
        for(Ficha Fichas : Inicial){
            if(!Final.contains(Fichas)) return false;
        }

        for(Ficha fichas : Final){
            if(!Inicial.contains(fichas)) return false;
        }

        return true;

    }

    public boolean es30(){                      //Se asegura que la primer jugada del jugador sea 30 o más
        List<Ficha> ManoFinal = getgMano();
        List<Ficha> ManoInicial = repaldo();
        List<Ficha> Usadas = new ArrayList<>();

        for(Ficha Fichas : ManoInicial){
            if(!ManoFinal.contains(Fichas)) Usadas.add(Fichas);
        }

        int Contador = 0;
        for(Ficha elemento : Usadas){
            if(!elemento.getVacia() && !elemento.comodin()){
                Contador += elemento.getNumero();
            }
        }
        return (Contador >= 30);

    }

    public void convertir(boolean exp){      //Pone un booleano cuando el jugador no ha hecho su primer jugada
        for(Guificha Gif : this.gMano){      // de esa manera se asegura que no use fichas de otro jugador
            Gif.getFicha().setPrimera(exp);
        }
    }
}
