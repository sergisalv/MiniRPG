package org.example.SSM;

import marcoPanelPersonalizado.FramePer;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal {

    private FramePer marco;
    private JPanel panelPrincipal, panelSuperior, panelInferior;

    private JLabel etNombre, etNivel, etExp, etOro, etAtributos;
    private JLabel etImagen;

    private JButton botExplorar, botTienda;

    private Personaje pj;

    public VentanaPrincipal(Personaje pj){

        this.pj= pj;

        marco = new FramePer(725, 500, "Mini RPG", true);

        panelPrincipal = new JPanel(new BorderLayout());
        panelSuperior = new JPanel();
        panelInferior = new JPanel();

        etNombre = new JLabel(pj.getNombre() + "    ");
        etNivel = new JLabel(" Lvl: " + pj.getNivel());
        etExp = new JLabel(" Exp: " + pj.getExp() + "/" + pj.getExpNecesaria());
        etOro = new JLabel((" Oro: " + pj.getOro()));
        etAtributos = new JLabel(" Atq: " + pj.getAtaque() + " | Def: " + pj.getDefensa() + "  Vida: ");

        etImagen = new JLabel();

        botExplorar = new JButton("Explorar");
        botTienda = new JButton("Tienda");


    }

    public void ComenzarJuego(){

        montarEscena();
        marco.setVisible(true);

    }

    private void montarEscena() {

        //Elaboramos panel superior con datos del personaje
        modificarFuentes();
        panelSuperior.add(etNombre);
        panelSuperior.add(etNivel);
        panelSuperior.add(etExp);
        panelSuperior.add(etOro);
        panelSuperior.add(etAtributos);
        panelSuperior.add(pj.getBarraVida());

        //Preparamos la imagen central de la pantalla.
        etImagen.setIcon(new ImageIcon("src/main/resources/fondoRPG.jpg"));
        panelPrincipal.add(etImagen, BorderLayout.CENTER);

        //Añadimos nuestros botones al panel inferior
        botExplorar.addActionListener(e->nuevaExploracion());
        botTienda.addActionListener(e-> abrirTienda());
        panelInferior.add(botExplorar);
        panelInferior.add(botTienda);

        //Añadimos paneles secundarios al panel principal
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        //añadimos panel principal al marco
        marco.add(panelPrincipal);






    }

    private void abrirTienda() {

    Tienda t = new Tienda(this);
    t.abrirTienda();
    panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
    marco.repaint();

    }

    private void modificarFuentes() {

        Font miFuente= new Font("Roboto", Font.BOLD, 20);
        etNombre.setFont(miFuente);



    }

    private void nuevaExploracion() {

        Exploracion exploracion = new Exploracion(this);
        exploracion.comenzarExploracion();
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        marco.repaint();

    }

    public Personaje getPj() {
        return pj;
    }

    public JPanel getPanelSuperior(){
        return panelSuperior;
    }

    public JLabel getEtNivel() {
        return etNivel;
    }

    public JLabel getEtExp() {
        return etExp;
    }

    public JLabel getEtOro() {
        return etOro;
    }

    public JLabel getEtAtributos() {
        return etAtributos;
    }
}
