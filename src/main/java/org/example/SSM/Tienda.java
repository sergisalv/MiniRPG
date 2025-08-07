package org.example.SSM;

import javax.swing.*;
import java.awt.*;

public class Tienda {

    private JDialog marco;

    private JPanel panelPrincipal, panelSuperior, panelInferior, panelTienda;
    private JPanel panelEspada, panelEscudo, panelPocion, panelMapa;

    private JLabel imagenEspada, imagenEscudo, imagenPocion, imagenMapa;
    private JLabel desEspada, desEscudo, desPocion, desMapa;

    private static JButton botEspada, botEscudo, botPocion, botMapa;
    private static boolean agoEspada = false, agoEscudo = false, agoPocion = false, agoMapa = false;

    private JButton botSalir;

    private VentanaPrincipal vp;
    private Personaje pj;


    public Tienda(VentanaPrincipal vp){

        this.vp = vp;

        pj = vp.getPj();

        marco = new JDialog();

        panelPrincipal = new JPanel(new BorderLayout());
        panelSuperior = vp.getPanelSuperior();
        panelInferior = new JPanel();
        panelTienda = new JPanel(new GridLayout(2,2));

        panelEspada = new JPanel();
        panelEscudo = new JPanel();
        panelPocion = new JPanel();
        panelMapa = new JPanel();

        imagenEspada = new JLabel(new ImageIcon("src/main/resources/espada.png"));
        imagenEscudo = new JLabel(new ImageIcon("src/main/resources/escudo.png"));
        imagenPocion = new JLabel(new ImageIcon("src/main/resources/pocion.png"));
        imagenMapa = new JLabel(new ImageIcon("src/main/resources/mapa.png"));

        desEspada = new JLabel("Espada - 200 oro.");
        desEscudo = new JLabel("Escudo - 200 oro.");
        desPocion = new JLabel("Poción - 100 oro.");
        desMapa = new JLabel("Mapa - 10 oro.");

        botEspada = new JButton("Comprar");
        botEscudo = new JButton("Comprar");
        botPocion = new JButton("Comprar");
        botMapa = new JButton("Comprar");

        botSalir = new JButton("Salir");


    }

    public void abrirTienda(){
        montarInterfaz();
        marco.setVisible(true);

    }

    private void montarInterfaz() {

        //Panel superior listo
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);

        //Preparamos zona central
        addObjeto(panelEspada, imagenEspada, desEspada, botEspada, "espada", agoEspada);
        addObjeto(panelEscudo, imagenEscudo, desEscudo, botEscudo, "escudo", agoEscudo);
        addObjeto(panelPocion, imagenPocion, desPocion, botPocion, "pocion", agoPocion);
        addObjeto(panelMapa, imagenMapa, desMapa, botMapa, "mapa", agoMapa);

        panelPrincipal.add(panelTienda, BorderLayout.CENTER);


        //Preparando panel inferior
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        marco.repaint();
        botSalir.addActionListener(e-> marco.dispose());

        panelInferior.add(botSalir);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);


        marco.setSize(600,500);
        marco.setLocationRelativeTo(null);
        marco.setModal(true);
        marco.add(panelPrincipal);

    }

    private void addObjeto(JPanel panObjeto, JLabel imagen, JLabel des, JButton bot, String nombre, boolean agotado) {

        imagen.setAlignmentX(Component.CENTER_ALIGNMENT);
        des.setAlignmentX(Component.CENTER_ALIGNMENT);
        bot.setAlignmentX(Component.CENTER_ALIGNMENT);

        if(agotado) bot.setEnabled(false);
        bot.addActionListener(e-> comprarObjeto(bot, nombre));

        panObjeto.setLayout(new BoxLayout(panObjeto, BoxLayout.Y_AXIS));
        panObjeto.add(imagen);
        panObjeto.add(des);
        panObjeto.add(bot);

        panelTienda.add(panObjeto);

    }

    private void comprarObjeto(JButton bot, String nombre) {

        switch(nombre){
            case "espada":
                if(pj.getOro()>= 200){
                    pj.setAtaque(pj.getAtaque()+6);
                    vp.getEtAtributos().setText(" Atq: " + pj.getAtaque() + " | Def: " + pj.getDefensa() + "  Vida: ");
                    pj.setOro(pj.getOro()-200);
                    vp.getEtOro().setText(" Oro: " + pj.getOro());
                    bot.setEnabled(false);
                    agoEspada = true;
                }
                break;
            case "escudo":
                if(pj.getOro()>= 200){
                    pj.setDefensa(pj.getDefensa() + 3);
                    vp.getEtAtributos().setText(" Atq: " + pj.getAtaque() + " | Def: " + pj.getDefensa() + "  Vida: ");
                    pj.setOro(pj.getOro()-200);
                    vp.getEtOro().setText(" Oro: " + pj.getOro());
                    bot.setEnabled(false);
                    agoEscudo = true;
                }
                break;
            case "pocion":
                if(pj.getOro()>= 100){
                    pj.setVidaActual((int)pj.getVidaMax());
                    pj.establecerVida(pj.getVidaActual());
                    pj.setOro(pj.getOro()-100);
                    vp.getEtOro().setText(" Oro: " + pj.getOro());

                }
                break;
            case "mapa":
                if(pj.getOro()>= 10){
                    Exploracion.setNumExploracion(250);
                    pj.setOro(pj.getOro()-10);
                    vp.getEtOro().setText(" Oro: " + pj.getOro());
                    bot.setEnabled(false);
                    agoMapa = true;
                }
                break;

        }

    }
}
