import java.util.ArrayList;
import java.util.List;

public class Reglas {
    private List<List<Ficha>> Fichas = new ArrayList<>();
    private List<List<Ficha>> Nueva = new ArrayList<>();

    public Reglas(List<List<Ficha>> jugadas){
        this.Nueva = jugadas;
        }

    public boolean validar() {
        for(List<Ficha> jugadas : Nueva){
            if(jugadas.size()<3 && jugadas.size() > 0) return false;  //Invalida si no son grupos de 3 y si no es vacia
            if(!(serie(jugadas) || grupos(jugadas))) return false ;
        }
        this.Fichas = Nueva;  //Se actualiza si es valida
        return true;
    }
    
    public boolean colores(List<String> colores, String Color){
        for(String color : colores){
            if(Color == color) return true;
        }                                       //Se designa el color del grupo
        return false;
    }

    public boolean grupos(List<Ficha> jugadas){
        if(jugadas.size()==0) return true;   //Si es vacia en solo un espacio para poner fichas
        if(prohibido(jugadas)) return false;
        int Numero = 0;
        List<String> colores = new ArrayList<>();
        
        for(int i =0; i < jugadas.size(); i++){
            Ficha ficha = jugadas.get(i);
            if(!ficha.comodin()) {Numero = ficha.getNumero();}
        }

        for(int o =0; o < jugadas.size(); o++){
            Ficha ficha = jugadas.get(o);
            if(ficha.getNumero() != Numero || colores(colores, ficha.getColor()) ){
                if(!ficha.comodin())return false;
            }
            colores.add(ficha.getColor());
        }
        return true;
    }

    public boolean serie(List<Ficha> jugadas){          //    {*,*,5,6,7}
        if(jugadas.size()==0) return true;   //Si es vacia en solo un espacio para poner fichas
        if(prohibido(jugadas)) return false;
        String Color = "";
        
        int o = 0;
        int serie = 0;
        if(!jugadas.get(0).comodin()){serie = jugadas.get(0).getNumero(); o = 1; Color = jugadas.get(0).getColor();}
        else{
            if(!jugadas.get(1).comodin()){serie = jugadas.get(1).getNumero(); o = 2; Color = jugadas.get(1).getColor();}
            else if(!jugadas.get(2).comodin()){serie = jugadas.get(2).getNumero(); o = 3; Color = jugadas.get(2).getColor();}
                //Asegurase de no poner un comodin antes del 1 o después del 13, ya que esa ficha no exite
        if(jugadas.get(0).comodin() && jugadas.get(1).getNumero() == 1) return false;
        }
        if(serie == 0) return false;  //Caso de poner un comodin antes del 1
        while(o < jugadas.size()){
            if(!jugadas.get(o).comodin()){
                if(jugadas.get(o).getColor() != Color) return false;
                if(jugadas.get(o).getNumero()-1-serie != 0) return false;
                
            }
            if(serie == 13 && jugadas.get(o).comodin()) return false; //Caso de poner un comodin antes del 13
            serie++;
            o++;

        }
        return true;
    }
    public boolean prohibido(List<Ficha> jugadas){    //Caso en donde se usan fichas de otro jugador en la primer jugada
        boolean Ref = jugadas.get(0).getPrimera();;
        for(Ficha ficha : jugadas){
            if(ficha.getPrimera() != Ref) return true;
            
        }
        return false;
    }
}
     /*public static void main(String[] args) {                  //Prueba de las reglas
        // Ejemplo de jugada
        List<List<Ficha>> jugadas = new ArrayList<>();
        List<Ficha> jugada = new ArrayList<>();
        jugada.add(new Ficha(1,"rojo", false));
        jugada.add(new Ficha(0,"", true));
        jugada.add(new Ficha(0, "", true));
        jugada.add(new Ficha(4, "rojo",false));
        jugadas.add(jugada);
        List<Ficha> gru = new ArrayList<>();
        gru.add(new Ficha(4,"rojo", false));
        gru.add(new Ficha(4,"amarillo", false));
        gru.add(new Ficha(4, "azul", false));
        gru.add(new Ficha(4, "negro",false));
        jugadas.add(gru);
        List<Ficha> Vacia = new ArrayList<>();
        jugadas.add(Vacia);
        Reglas reglas = new Reglas(jugadas);
        if (reglas.validar()) {
            System.out.println("La jugada es válida.");
        } else {
            System.out.println("La jugada no es válida.");
        }
        }}*/


