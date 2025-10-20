import java.util.*;
import javax.swing.*;

public class ColaRobot {
    private Queue<Robot> cola;

    public ColaRobot(){
        cola= new LinkedList<>();
    }

    public void encolarRobot(){
        cola.clear();
        cola.offer(new Robot());
        cola.offer(new Robot(101,"Optimus Prime", "Autobot", 100, "Liderazgo"));
        cola.offer(new Robot(102,"Bumblebee", "Autobot", 180, "Velocidad"));
        cola.offer(new Robot(101,"Megatron", "Decepticon", 100, "Ataque"));
        cola.offer(new Robot(202,"Starscream", "Decepticon", 300, "Volar"));
    }

    public String mostrarCola(){
        if(cola.isEmpty()){
            return "No hay robots en la cola";
        }

        StringBuilder sb= new StringBuilder();
            for(Robot r: cola){
                sb.append(r.toString()).append("\n");
            }
            return sb.toString();
    }

    public double calcularAtaque(Robot r){
        double ataque = r.getPoder();
        if(r.getFaccion().equalsIgnoreCase("Autbots")){
            ataque += ataque * 0.25;
        } else if(r.getFaccion().equalsIgnoreCase("Decepticons")){
            ataque += ataque*0.10;
        } return ataque;
    }

    public void copiarPorFuncion(String funcion, JTextArea txtOriginal, JTextArea txtCopia){
        if(cola.isEmpty()){
            txtOriginal.setText("No hay elementos en la cola. \n");

            txtCopia.setText("");

            return;
        }
        Queue<Robot> copia = new LinkedList<>();
        StringBuilder sbCopia = new StringBuilder();
        for(Robot r: cola){
            if(r.getFuncion().equalsIgnoreCase("Funcion")){
                copia.offer(r);
                sbCopia.append(r.toString()).append("\n");
            }
        }

        txtOriginal.setText(mostrarCola());
        if(copia.isEmpty()){
            txtCopia.setText("No se encontraron trasnformers con funcion");
        }else{
            txtCopia.setText(sbCopia.toString());
        }
    }
}
