import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.ArrayList;


public class RummikubGUI extends JFrame {
    private Tablero tablero;
    private AtrilGui atrilGui;
    private JugadasGUI jugadasGui;
    private Jugador jAct;
    private List<Ficha> respaldoAtril;
    private List<Ficha> respaldoMatriz;
    private int turno;
    private List<Jugador> listaJuga;
    private int cant;
    private List<Integer> registroDePuntos;


    public RummikubGUI(Tablero tableroU, List<Ficha> Matriz) {
        listaJuga = tableroU.getP(); // Obtiene la lista de jugadores
        this.cant = listaJuga.size(); // Obtiene la cantidad de jugadores
        registroDePuntos = new ArrayList<>();
    
        for (int i = 0; i < cant; i++) {
            registroDePuntos.add(0);
        }
        this.tablero = tableroU;
    
        new Orden(tableroU); // Elegir el orden segun la ficha que saque el jugador
        Jugador act = tableroU.getP().get(turno);
        this.jAct = act;
        this.listaJuga = tableroU.getP();
        List<Ficha> fichasJugador = act.getMano();
        setTitle("Rummikub");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();                                            // Hace que la ventana se ajuste automáticamente al contenido
        setMinimumSize(new Dimension(800, 600));
        atrilGui = new AtrilGui(fichasJugador);
        if(jAct.check()) atrilGui.convertir(true);     //Pone un booleano a las fichas del atril para ser validar
                                                                                                 //la primer jugada
        this.respaldoMatriz = Matriz;         //respaldos en caso de que la jugada no sea valida
        this.respaldoAtril = act.getMano();
    
        jugadasGui = new JugadasGUI(Matriz);
    
        JPanel cuadro = new JPanel(new BorderLayout());
        
        JButton Comer = new JButton("Comer");          //El jugador come una ficha y cambia turno
        JButton Deshacer = new JButton("Deshacer");    //Regresa las fichas jugadas en esta ronda
        JButton Terminar = new JButton("Listo");       //Valida la jugada, si es correcta sigue turno
                                                                            //si no, se deshace la jugada
        
        Comer.setBackground(Color.green);
        Deshacer.setBackground(Color.green);
        Terminar.setBackground(Color.green);
        
        
        Dimension Tam = new Dimension(200, 40);
        Comer.setPreferredSize(Tam);
        Deshacer.setPreferredSize(Tam);
        Terminar.setPreferredSize(Tam);


        Font fuente = new Font("Arial", Font.PLAIN, 20); 
        Comer.setFont(fuente);
        Deshacer.setFont(fuente);
        Terminar.setFont(fuente);
    
        JTextField etiqueta = new JTextField("");
        etiqueta.setHorizontalAlignment(JTextField.CENTER);
        cuadro.add(etiqueta, BorderLayout.SOUTH);
        etiqueta.setText(jAct.getNombre()); 
        etiqueta.setEditable(false);

    
        etiqueta.setFont(fuente);
        etiqueta.setPreferredSize(new Dimension(50, 50));
    
        
        JPanel Botonoes = new JPanel(new FlowLayout());
        Botonoes.add(Comer, BorderLayout.CENTER);
        Botonoes.add(Deshacer, BorderLayout.CENTER);
        Botonoes.add(Terminar, BorderLayout.CENTER);
        Botonoes.setBackground(Color.BLUE);
        
        
        cuadro.add(Botonoes, BorderLayout.CENTER);
        cuadro.setBackground(Color.BLUE);
        
        setLayout(new BorderLayout());
        add(cuadro, BorderLayout.CENTER);
        add(jugadasGui, BorderLayout.NORTH);
        add(atrilGui,BorderLayout.SOUTH);
        setLocationRelativeTo(null);
    
        Deshacer.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                reiniciar();
            }
        });

        Comer.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int mazoSize = tablero.getMazo().size();
                if (mazoSize == 0) {  //Si ya no quedan fichas, se acaba el juego
                    reiniciar();
                    ganador();
                } else {
                    List<Guificha> temp = jugadasGui.getLista();
                    if (temp.get(0).presionada()) {
                        temp.get(0).apagar();}
                        
                    tablero.setJugadorActual(turno);
                    tablero.comer();
                    reiniciar();
                    siguiente();
                    etiqueta.setText(jAct.getNombre());
                    Comer.setText(String.format("Comer (%d restantes)", mazoSize-1));  //No entendí por que, pero siempre 
                }                                                                      //mostraba una ficha mas
            }                                                     //(Se aseguró que todas las fichas ya hayan sido jugadas)
        });
        
        Terminar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                List<Guificha> temp = jugadasGui.getLista();
                if(temp.get(0).presionada()){ temp.get(0).apagar();}

                List<Ficha> ListaFicha = new ArrayList<>();
                List<List<Ficha> > temp2 = new ArrayList<>();

                for (int z = 0; z < 266; z++) {
                    Guificha GUI = temp.get(z);
                    if (GUI.getFicha().getVacia()) {
                        if(ListaFicha.size() > 0) {temp2.add(ListaFicha); ListaFicha = new ArrayList<>();}
                        List<Ficha> ListaVacia = new ArrayList<>();
                        temp2.add(ListaVacia);
                    } 
                    else {
                        if ((z+1)%19 == 0 || z == 265) {
                            ListaFicha.add(GUI.getFicha());
                            temp2.add(ListaFicha);
                            ListaFicha = new ArrayList<>();
                            
                        }
                        else ListaFicha.add(GUI.getFicha());
                    }
                }

                Reglas Validar = new Reglas(temp2);
                List<Ficha> Manita = atrilGui.getgMano();
                boolean Matriz = Validar.validar();
                boolean ManoValida = true;
                if(Matriz && jAct.check()){
                        if(!atrilGui.es30()){ ManoValida = false;}
                        else {jAct.primera(false);}
                    }
                if (Matriz && !atrilGui.comparar() && ManoValida) {
                    atrilGui.convertir(false);
                    componer(temp2, Manita);
                    if(Manita.size() == 0){
                        ganador();
                    }
                    siguiente();
                    etiqueta.setText(jAct.getNombre());
                } else {
                    reiniciar();
                }
            }
        });
    }

    public void reiniciar() {
        getContentPane().remove(jugadasGui);
        getContentPane().remove(atrilGui);
        jugadasGui = new JugadasGUI(respaldoMatriz);
        atrilGui = new AtrilGui(respaldoAtril);
        getContentPane().add(jugadasGui, BorderLayout.NORTH);
        getContentPane().add(atrilGui, BorderLayout.PAGE_END);
        revalidate();            //Estas dos permiten actualizar los páneles
        repaint();
    }

    

    public void componer(List<List<Ficha> > temp2, List<Ficha> Mano) {
        List<Ficha> NuevasJugadas = new ArrayList<>();
        for (List<Ficha> Lista : temp2) {
            Ficha Vacia = new Ficha(0, "Blanco", false);

            if (Lista.size() == 0) {
                Vacia.setVaciedad(true);
                NuevasJugadas.add(Vacia);
            } else {
                for (Ficha fichitita : Lista) {
                    NuevasJugadas.add(fichitita);
                }
            }
        }
        this.respaldoMatriz = NuevasJugadas;
        getContentPane().remove(atrilGui);
        getContentPane().remove(jugadasGui);
        jugadasGui = new JugadasGUI(NuevasJugadas);
        atrilGui = new AtrilGui(Mano);
        this.respaldoAtril = Mano;
        jAct.setMano(Mano);
        getContentPane().add(jugadasGui, BorderLayout.NORTH);
        getContentPane().add(atrilGui, BorderLayout.PAGE_END);
        revalidate();
        repaint();
    }

    public void prox() {
        this.turno = (turno + 1) % cant;
    }

    public void ganador(){
        Jugador Gana = jAct;
        puntaje(Gana);

    }


    public void puntaje(Jugador Gana) {
        int puntajetotal = 0;

        for (int i = 0; i < listaJuga.size(); i++) {
            int contador = 0;
            List<Ficha> cantidaddepuntos = listaJuga.get(i).getMano();
            for (int j = 0; j < cantidaddepuntos.size(); j++) {
                contador += cantidaddepuntos.get(j).getNumero();
            }
            listaJuga.get(i).setPuntos(contador);
        }
    
        int menorPuntos = listaJuga.get(0).getPuntos();
        int menorIndex = 0;
        
        // Jugador con menos pts
        for (int i = 0; i < listaJuga.size(); i++) {
            int puntos = listaJuga.get(i).getPuntos();
            if (puntos < menorPuntos) {
                menorPuntos = puntos;
                menorIndex = i;
            }
        }
        if(tablero.getMazo().size() == 0){Gana = listaJuga.get(menorIndex);}
    
        // Calculas los pts de los demás jugadores
        int totales = 0;
        for (int i = 0; i < listaJuga.size(); i++) {
            if (i != menorIndex) {
                totales += listaJuga.get(i).getPuntos();
            }
        }
    
        
        listaJuga.get(menorIndex).setPuntos(totales);
        // Poner pts negativos a los demás jugadores
        for (int i = 0; i < listaJuga.size(); i++) {
            if (i != menorIndex) {
                listaJuga.get(i).setPuntos(-listaJuga.get(i).getPuntos());
            }
        }
        for (int i = 0; i < listaJuga.size(); i++) {
            
            puntajetotal += listaJuga.get(i).getPuntos();
            
        }

        for (int i = 0; i < listaJuga.size(); i++) {
            registroDePuntos.set(i, listaJuga.get(i).getPuntos() + registroDePuntos.get(i));
        }
        
        

        dispose(); //Cierra la venta de juego y abre la ventana de puntajes
        VentanaPuntaje ventanaPuntaje = new VentanaPuntaje(listaJuga, registroDePuntos, Gana, tablero);
        ventanaPuntaje.setVisible(true);
        
    }
    


    public void siguiente() {
        prox();
        this.jAct = listaJuga.get(turno);
        List<Ficha> Mano = jAct.getMano();
        getContentPane().remove(atrilGui);
        atrilGui = new AtrilGui(Mano);
        if(jAct.check())atrilGui.convertir(true);
        this.respaldoAtril = Mano;
        getContentPane().add(atrilGui, BorderLayout.PAGE_END);
        revalidate();
        repaint();
    }

    


}
