import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class JugadasGUI extends JPanel {
    private JPanel jugadas;
    private List<Ficha> vacias;
    private List<Guificha> gJugadas;

    public JugadasGUI(List<Ficha> fichasVacias) {
        setLayout(new BorderLayout());  //Ajustar la matriz

        jugadas = new JPanel(new GridLayout(14,14,5,5));
        List<Guificha> gVacias = new ArrayList<>();
    
        this.vacias = fichasVacias;
        for (int i = 0; i < 266; i++) {
            JPanel panel = new JPanel();
            panel.setLayout(new BorderLayout());  //Ajusta el panel de la GuiFicha

            Guificha guificha = new Guificha(fichasVacias.get(i), false, true);
            guificha.getFicha().setPrimera(false);
            
            if(fichasVacias.get(i).getVacia()){ guificha.setBackground(Color.WHITE);}  //Si es vacia, se hace blanca para 
            gVacias.add(guificha);                                                  //dejar un espacio para mover fichas
            panel.add(guificha, BorderLayout.CENTER);
            jugadas.add(panel);
        }
        this.gJugadas = gVacias;

        add(jugadas, BorderLayout.CENTER);
    }
    public List<Guificha> getLista(){
        return gJugadas;
    }




}


