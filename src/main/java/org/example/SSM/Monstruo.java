package org.example.SSM;

import javax.swing.*;
import java.awt.*;

public class Monstruo extends Entidad{

    private int premioOro;
    private int premioExp;

    private JLabel etNombre, imagen;

    private static String[] nombresFacil = {"Monstruo-Azul", "Monstruo-Verde", "Monstruo-Gato"};
    private static String[] nombresMedio = {"Monstruo-Azul-2", "Monstruo-Verde-2", "Monstruo-Gato-2"};
    private static String[] nombresDificil = {"Monstruo-Azul-3", "Monstruo-Verde-3", "Monstruo-Gato-3"};



    public Monstruo(String nombre, int ataque, int defensa, double vidaMax, String dificultad) {
        super(nombre, ataque, defensa, vidaMax);

        etNombre = new JLabel(nombre);
        etNombre.setFont(new Font("Roboto", Font.BOLD, 20));
        String rutaAImagen = "src/main/resources/" + nombre + ".png";
        imagen = new JLabel();
        imagen.setIcon(new ImageIcon(rutaAImagen));

        switch(dificultad) {
            case "facil":
                premioExp = (int) (Math.random()*2+1);
                premioOro = (int) (Math.random()*5+1);
                etNombre.setForeground(Color.GREEN);
                break;

            case "medio":
                premioExp = (int) (Math.random()*6+2);
                premioOro = (int) (Math.random()*20+1);
                etNombre.setForeground(Color.ORANGE);
                break;
            case "dificil":
                premioExp = (int) (Math.random()*16+5);
                premioOro = (int) (Math.random()*50+1);
                etNombre.setForeground(Color.RED);
                break;
            default:
                premioExp = 500;
                premioOro = 1000;
                etNombre.setForeground(Color.YELLOW);
                break;

        }




    }

    public static Monstruo generaMonstruo(int i){

        Monstruo m;

        int nMonstruo = (int) (Math.random()*3);
        int nVida = (int) (Math.random()*30);
        int nAtaque = (int) (Math.random()*5);
        int nDefensa = (int) (Math.random()*2);

        if(i<80) {
            m = new Monstruo(nombresFacil[nMonstruo], nAtaque+1, nDefensa, nVida+15, "facil");
        }else if(i<140){
            m = new Monstruo(nombresMedio[nMonstruo], nAtaque+4, nDefensa+2, nVida+30, "medio");
        }else if(i<200){
            m = new Monstruo(nombresDificil[nMonstruo], nAtaque+8, nDefensa+5, nVida+80, "dificil");
        }else {
            m = new Monstruo("Monstruo-Final", nAtaque+15, nDefensa+10, nVida+150, "jefe");
        }
        return m;
    }

    public int getPremioOro() {
        return premioOro;
    }

    public int getPremioExp() {
        return premioExp;
    }

    public JLabel getEtNombre() {
        return etNombre;
    }

    public JLabel getImagen() {
        return imagen;
    }
}
