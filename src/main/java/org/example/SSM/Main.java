package org.example.SSM;

public class Main {

    public static void main(String[] args) {

        Personaje heroe = new Personaje("Sergio", 6, 2, 80);

        VentanaPrincipal juego = new VentanaPrincipal(heroe);

        juego.ComenzarJuego();
    }
}
