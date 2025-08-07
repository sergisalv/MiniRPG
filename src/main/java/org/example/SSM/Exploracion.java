package org.example.SSM;

import javax.swing.*;
import java.awt.*;

public class Exploracion {

    private JDialog marco;

    private JPanel panelPrincipal, panelSuperior, panelInferior, panelMonstruo, panelMonstruoSec;

    private JButton botAtacar, botHuir;

    private JTextArea infoExploracion;
    private JScrollPane barraDes;

    private Personaje pj;
    private Monstruo enemigo;

    private static int numExploracion = 0;

    private VentanaPrincipal vp;

    private boolean esJefe = false;

    public Exploracion(VentanaPrincipal vp){

        this.vp = vp;

        pj = vp.getPj();

        marco = new JDialog();

        panelPrincipal = new JPanel(new BorderLayout());
        panelSuperior = vp.getPanelSuperior();
        panelInferior = new JPanel();
        panelMonstruo = new JPanel();
        panelMonstruoSec = new JPanel();

        infoExploracion = new JTextArea();
        infoExploracion.setEditable(false);
        barraDes = new JScrollPane(infoExploracion);
        barraDes.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        botAtacar = new JButton("Atacar");
        botHuir = new JButton("Huir");


    }

    public void comenzarExploracion(){

        decidirDificultad();
        montarInterfaz();
    }

    private void decidirDificultad() {

        int numAlea = (int) (Math.random()*100)+numExploracion;

        numExploracion++;

        enemigo = Monstruo.generaMonstruo(numAlea);

        if(enemigo.getNombre().equals("Monstruo-Final")) esJefe=true;


    }


    private void montarInterfaz() {

        //Panel Superior listo

        //Añadimos el area de texto al panel Principal
        panelPrincipal.add(barraDes, BorderLayout.CENTER);

        //Tenemos que añadir todo lo del monstruo
        panelMonstruoSec.add(enemigo.getEtNombre());
        panelMonstruoSec.add(enemigo.getBarraVida());

        panelMonstruo.setLayout(new BoxLayout(panelMonstruo, BoxLayout.Y_AXIS));
        panelMonstruo.add(enemigo.getImagen());
        panelMonstruo.add(panelMonstruoSec);

        //Elaboramos panel inferior
        botAtacar.addActionListener(e->atacar());
        botHuir.addActionListener(e->marco.dispose());

        panelInferior.add(botAtacar);
        panelInferior.add(new JLabel("             "));
        if(esJefe) botHuir.setEnabled(false);
        panelInferior.add(botHuir);

        //Añadimos los paneles secundarios al principal
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);
        panelPrincipal.add(panelMonstruo, BorderLayout.EAST);
        //Nos queda añadir el panel Monstruo

        marco.add(panelPrincipal);
        marco.setSize(750,500);
        marco.setLocationRelativeTo(null);
        marco.setModal(true);
        marco.setVisible(true);



    }

    private void atacar() {

        int damage;

        pj.atacar(enemigo);
        infoExploracion.setText(infoExploracion.getText() + pj.getNombre()
                                + " ataca con una fuerza de " + pj.getAtaque() + ".\n");

        damage = pj.getAtaque() - enemigo.getDefensa();
        if (damage <= 0) damage = 1;

        infoExploracion.setText(infoExploracion.getText() + enemigo.getNombre()
                + " ha recibido " + damage + " de daño gracias a su defensa.\n\n");

        enemigo.establecerVida(enemigo.getVidaActual());

        if(!enemigo.isEstaVivo()) {
            enemigoDerrotado();
        }else {
            enemigo.atacar(pj);

            infoExploracion.setText(infoExploracion.getText() + enemigo.getNombre()
                    + " ataca con una fuerza de " + enemigo.getAtaque() + ".\n");

            damage = enemigo.getAtaque() - pj.getDefensa();
            if (damage <= 0) damage = 1;

            infoExploracion.setText(infoExploracion.getText() + pj.getNombre()
                    + " ha recibido " + damage + " de daño gracias a su defensa.\n\n");

            pj.establecerVida(pj.getVidaActual());
            
            if(!pj.isEstaVivo()) derrota();

        }



    }

    private void derrota() {

        VentanaFinal vf = new VentanaFinal(VentanaFinal.DERROTA, pj);
        vf.abrir();

    }

    private void enemigoDerrotado() {

        botAtacar.setEnabled(false);
        botHuir.setText("Salir");

        infoExploracion.setText(infoExploracion.getText() + enemigo.getNombre() + "Ha sido derrotado. \n"
                                + "Has obtenido " + enemigo.getPremioOro() + " de oro. \n "
                                + "Ganas " + enemigo.getPremioExp() + " puntos de experiencia.");

        pj.subirExp(enemigo.getPremioExp());
        vp.getEtExp().setText(" Exp: " + pj.getExp() + "/" + pj.getExpNecesaria());
        vp.getEtNivel().setText(" Lvl: " + pj.getNivel());
        vp.getEtAtributos().setText(" Atq: " + pj.getAtaque() + " | Def: " + pj.getDefensa() + "  Vida: ");

        pj.setOro(pj.getOro() + enemigo.getPremioOro());
        vp.getEtOro().setText(" Oro: " + pj.getOro());

        if(esJefe) {
            VentanaFinal v = new VentanaFinal(VentanaFinal.VICTORIA, pj);
            v.abrir();
        }





    }

    public static void setNumExploracion(int numExploracion) {
        Exploracion.numExploracion = numExploracion;
    }
}
