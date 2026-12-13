import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Guificha extends JLabel {
    private JButton botonInvisible;  // Botón invisible para cada ficha
    private Ficha ficha;
    private static Guificha fichaSeleccionada = null; // Almacena la ficha seleccionada
    private boolean enAtril;                          //Booleano para determinar la ubicación ficha
    private boolean enMatriz;

    public Guificha(Ficha ficha,boolean enAtril, boolean enMatriz) {
        this.enAtril = enAtril;
        this.enMatriz = enMatriz;
        this.ficha = ficha;
        if(!ficha.getVacia()){setText("");}

        if(ficha.comodin()){setText("COMODIN");} 

        else{setText(String.valueOf(ficha.getNumero()));}

        Font largeFont = new Font(getFont().getName(), Font.PLAIN, 30);

        setFont(largeFont);

        setPreferredSize(new Dimension(42, 42));

        setHorizontalAlignment(JLabel.CENTER);

        setBackground(getColorgui(ficha.getColor(),ficha.comodin()));   //Fondo de color de la ficha

        setForeground(Color.WHITE);

        setBorder(BorderFactory.createLineBorder(Color.BLACK));   //Borde de color negro

        setOpaque(true);

        botonInvisible = new JButton();
        botonInvisible.setContentAreaFilled(false);  
        botonInvisible.setBorderPainted(false);      

    
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (fichaSeleccionada == null) {
                    // No hay ficha seleccionada, seleccionar esta
                    setBorder(BorderFactory.createLineBorder(Color.WHITE)); //Borde blanco para identificar la 
                    fichaSeleccionada = Guificha.this;                                            //ficha seleccionada
                } else {
                    // Hay una ficha seleccionada previamente, intercambiar valores
                    if(fichaSeleccionada != Guificha.this){
                        if(!(fichaSeleccionada.enMesa() && Guificha.this.enMano())){ //Se asegura que no se meta fichas
                            if(Guificha.this.getFicha().getVacia()){                // de la matriz al atril
                                intercambiarFichas(Guificha.this, fichaSeleccionada);
                            }
                            else{
                            fichaSeleccionada.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                            setBorder(BorderFactory.createLineBorder(Color.BLACK));
                            fichaSeleccionada = null;} //deseleccion de la ficha
                            }
                        else{  //Caso en que se intenta meter fichas de la matriz al atril
                            fichaSeleccionada.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                            setBorder(BorderFactory.createLineBorder(Color.BLACK));
                            fichaSeleccionada = null;
                            }
                        }
                    else{ //Caso en que se seleccione la misma ficha
                        setBorder(BorderFactory.createLineBorder(Color.BLACK));
                        fichaSeleccionada = null;
                    }
                }
            }
        });

    
    }

    public Ficha getFicha() {
        return ficha;
    }
    
    public void apagar(){
        this.fichaSeleccionada = null;   //Quita la ficha de selección(Se usa en otra clase)
    }
    public boolean presionada(){         //booleano para determinar si hay una ficha en selección
        return (fichaSeleccionada != null);
    }
    public boolean enMesa(){
        return enMatriz;
    }

    public boolean enMano(){
        return enAtril;
    }
    public void cambiar(){
        if(enMatriz) {this.enMatriz = false; this.enAtril = true;}
        else {this.enMatriz = true; this.enAtril = false;}
    }


    private Color getColorgui(String color, boolean Comodi) {
        if(Comodi){return Color.GREEN;}

        switch (color) {
            case "RED":
                return new Color(139, 0, 0);
            case "BLUE":
                return new Color(0, 0, 139);
            case "YELLOW":
                return new Color(204, 204, 0);
            case "BLACK":
                return new Color(0, 0, 0);

            default:
                return Color.WHITE;
        }
    }

    private void intercambiarFichas(Guificha ficha1, Guificha ficha2) {
        Ficha tempFicha = ficha1.ficha;
        String tempColor = ficha1.ficha.getColor();
    
        ficha1.ficha = ficha2.ficha;
        ficha1.ficha.setColor(ficha2.ficha.getColor());
    
        ficha2.ficha = tempFicha;
        ficha2.ficha.setColor(tempColor);
    
        // Actualizar el texto y los colores de fondo en las etiquetas
        actualizarGuificha(ficha1);
        actualizarGuificha(ficha2);
    
        // Restaurar bordes y estado de selección
        ficha1.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        ficha2.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        fichaSeleccionada = null;
    }
    
    // Método para actualizar el texto y los colores de fondo de la Guificha
    private void actualizarGuificha(Guificha guificha) {
        guificha.setText(guificha.ficha.comodin() ? "COMODIN" : String.valueOf(guificha.ficha.getNumero()));
        guificha.setBackground(getColorgui(guificha.ficha.getColor(), guificha.ficha.comodin()));
    }
}
