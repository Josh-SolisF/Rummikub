import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.Font;


public class VentanaGanador extends JPanel {
    public VentanaGanador(Jugador ganador, Tablero TableroU, VentanaPuntaje Principal) {
        String mensajeGanador = "El jugador " + ganador.getNombre() + " ha ganado";
        Font fuente = new Font("Arial", Font.PLAIN, 20);
        JLabel Ganador = new JLabel(mensajeGanador);
        Ganador.setFont(fuente);
        JButton Reiniciar = new JButton("Seguir");
        Reiniciar.setFont(fuente);
        JButton Terminar = new JButton("Terminar");
        Terminar.setFont(fuente);
        Reiniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Principal.dispose();
                TableroU.recrear(TableroU.getP());

                List<Ficha> fichasVacias = new ArrayList<>();
                for (int i = 0; i < 266; i++) {
                    Ficha fichaparameter = new Ficha(0, "Blanca", false);
                    fichaparameter.setVaciedad(true);
                    fichasVacias.add(fichaparameter);
                }
                SwingUtilities.invokeLater(() -> {
                    new RummikubGUI(TableroU,fichasVacias).setVisible(true);
            });



            }
        });

        Terminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0); // Cerrar todo
            }
        });

        this.add(Ganador);
        this.add(Reiniciar);
        this.add(Terminar);
    }
}
