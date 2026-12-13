import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Orden extends JFrame {

    private List<String> nombres = new ArrayList<>();
    private List<Integer> numeros = new ArrayList<>();
    private List<Jugador> posiciones = new ArrayList<>();
    private int cant;

    public Orden(Tablero Tabla) {
        this.cant = Tabla.getCant();         //Metodo poco eficiente, se utiliza para ordenar los nombre segun el numero
        for(int e = 0; e < 35; e++){
            Jugador bot = new Jugador("",0);
            bot.setVacia(true);
            posiciones.add(bot);
        }
        for(int t = 0; t < cant; t++){
            nombres.add("                         " + Tabla.getP().get(t).getNombre());
            numeros.add(Tabla.getMazo().get(t).getNumero());
            posiciones.add(Tabla.getMazo().get(t).getNumero(),Tabla.getP().get(t));
        }

        setTitle("Elegir las Posiciones");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLayout(new GridLayout(4, 1)); // 4 filas, 1 columna
        Font fuente = new Font("Arial", Font.PLAIN, 20); 
        // Agrega etiquetas con nombres y botones con números
        for (int i = 0; i < nombres.size(); i++) {
            JLabel label = new JLabel(nombres.get(i));
            label.setFont(fuente);
            add(label);
            JButton Mostrar = new JButton("Mostrar Número");
            int index = i;
            Mostrar.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Mostrar.setText(Integer.toString(numeros.get(index)));
                }
            });
            add(Mostrar);
        }
        
        setVisible(true);

        List<Jugador> Final = new ArrayList<>();
        for(Jugador Player : posiciones){
            if(!Player.vaciedad()) Final.add(Player);
        }
        
        List<Jugador> YaFinal = new ArrayList<>();
        for(int k = 0; k<Final.size(); k++){
            YaFinal.add(0,Final.get(k));
        }
        Tabla.setJugadores(YaFinal);
        

    }

    
}

