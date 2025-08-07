package org.example.SSM;

import javax.swing.*;
import java.awt.*;

public class VentanaFinal {

    private JTextArea areaTexto;
    private JLabel imagen;
    private JButton botSalir;
    private ImageIcon rutaImagen;


    private JDialog marco;
    private JPanel panelPrincipal;

    private int condicion;
    private Personaje pj;

    public static final int VICTORIA = 0;
    public static final int DERROTA = 1;

    public VentanaFinal(int condicion, Personaje pj){

        marco = new JDialog();
        panelPrincipal = new JPanel(new BorderLayout());

        areaTexto = new JTextArea();
        botSalir = new JButton("Finalizar");

        this.condicion = condicion;
        this.pj=pj;

        if(condicion == VICTORIA) rutaImagen = new ImageIcon("src/main/resources/victoria.jpeg");
        else rutaImagen = new ImageIcon("src/main/resources/derrota.jpeg");

        imagen = new JLabel(rutaImagen);
    }

    public void abrir() {

        prepararMensaje();
        montarEscena();
        marco.setVisible(true);
    }

    private void prepararMensaje() {

        String mensajeFinal;

        if(condicion==VICTORIA){
            mensajeFinal = "Has conseguido derrotar al Monstruo jefe. Vuelves a tu hogar. \n"
                            + "Tienes heridas que nunca podrás borrar. Has vencido, pero a que precio. \n"
                        + "Nivel: " + pj.getNivel() + " Has logrado traer contigo " + pj.getOro() + " modenas de oro.";
        }else{
            mensajeFinal = "Fuiste aniquilado por los monstruos. \n"
                            + "Vuelve a intentarlo si te atreves.";

        }

        areaTexto.setText(mensajeFinal);
    }

    private void montarEscena() {

        //Añadimos imagen a la parte norte
        panelPrincipal.add(imagen, BorderLayout.NORTH);

        //Añadimos area texto al centro de la pantalla
        areaTexto.setEditable(false);
        panelPrincipal.add(areaTexto, BorderLayout.CENTER);

        //Añadimos botón a la parte sur
        botSalir.addActionListener(e-> System.exit(0));
        panelPrincipal.add(botSalir, BorderLayout.SOUTH);

        marco.add(panelPrincipal);
        marco.setSize(600,500);
        marco.setLocationRelativeTo(null);
        marco.setModal(true);




    }


}
