package org.radio;

import java.util.Scanner;

public class CUI {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        // FOR TESTING PURPOSES, YOU CAN SWITCH BETWEEN IMPLEMENTATIONS HERE
        IRadio radio = new CarRadioA();
        // IRadio radio = new CarRadioB(); // THIS LINE CAN BE UNCOMMENTED WHEN CarRadioB IS IMPLEMENTED
        
        boolean exit = false;
        
        while (!exit) {
            System.out.println("\n---- RADIO MENU ----");
            System.out.println("1. Prender el radio");
            System.out. println("2. Cambiar de AM a FM");
            System. out.println("3. Avanzar en el dial");
            System.out.println("4. Retroceder en el dial");
            System.out.println("5. Guardar emisora");
            System.out.println("6. Seleccionar emisora guardada");
            System.out.println("7. Apagar el radio");
            System.out.println("8. Ver emisora actual");
            System.out. println("9. Salir");
            System.out.print("Seleccione una opción:  ");
            
            int option = teclado.nextInt();
            
            switch (option) {
                case 1:
                    radio.turnOn();
                    System.out.println("\nRadio encendido");
                    break;
                case 2:
                    radio.toggleStationType();
                    System.out.println("\nTipo de estación cambiado");
                    break;
                case 3:
                    radio.goForward();
                    System.out.println("\nAvanzando en el dial");
                    break;
                case 4:
                    radio.goBackwards();
                    System.out.println("\nRetrocediendo en el dial");
                    break;
                case 5:
                    System.out.print("\nIngrese posición (1-12): ");
                    int savePos = teclado.nextInt();
                    radio.saveStation(radio.getCurrentStation(), savePos);
                    // Validar posicion
                    if (savePos > 12 || savePos < 1) {
                        System.out.println("Inválido. Solo se permiten números entre 1 y 12.");
                        break;
                    } 
                    System.out. println("Emisora guardada en posición " + savePos);
                    break;
                case 6:
                    if (radio.getSavedStations().isEmpty()) {
                        System.out.println("\nNo hay emisoras guardadas");
                        break;
                    }
                    System.out.println("\nIngrese posición (1-12): ");
                    for (int i = 1; i <= 12; i++) {
                        StationValue itemSV = radio.getSavedStations().get(i);
                        if (itemSV != null) {
                            System.out.println(i + ": " + itemSV);
                        }
                    }
                    int selectPos = teclado.nextInt();
                    radio.selectStation(selectPos);
                    System.out.println("Emisora seleccionada");
                    break;
                case 7:
                    radio.turnOff();
                    System.out.println("\nRadio apagado");
                    break;
                case 8:
                    StationValue current = radio.getCurrentStation();
                    if (current != null) {
                        System.out.println("\nEstación actual: " + current);
                    } else {
                        System.out.println("\nRadio apagado");
                    }
                    break;
                case 9:
                    exit = true;
                    System.out.println("\nHas salido del sistema");
                    break;
                default:
                    System.out.println("\nOpción inválida");
            }
        }
    }
}