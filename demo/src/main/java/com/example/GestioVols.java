package com.example;

import java.util.ArrayList;

public class GestioVols implements IGestioPassatgers {

    private ArrayList<String> llistaPassagers; // declaramos el arraylist

    public GestioVols() {
        llistaPassagers = new ArrayList<>(); // Inicializamos el array list
    }

    public void registrarPassatger(String string) {
        llistaPassagers.add(string); // añadimos al array list el string que pasemos desde el main
    }

    public void cancelarReserva(String string) {
        llistaPassagers.remove(string); // eliminamos el que pasemos
    }

    public void modificarReserva(int i, String string) {
        llistaPassagers.set(i, string); // modificamos la reserva del pasajero
    }

    public void llistarPassatgers() { // recorremos nuestro array list 
        for (String string : llistaPassagers) {
            System.out.println(llistaPassagers);
        }
    }

    public String obtenirPassatger(int i) { // obtenemos el pasajero que este en el indice que pongamos del arraylist
        return llistaPassagers.get(i);
    }
    
}
