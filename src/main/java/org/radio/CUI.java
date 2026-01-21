// Universidad del Valle de Guatemala
// Algoritmos y Estructuras de Datos
// Jimena Vásquez y Alejandro Sagastume

package org.radio;

import java.util.Scanner;

public class CUI {
    
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System. in)) {
            IRadio radio = new CarRadioA();
            // IRadio radio = new CarRadioB(); COMPATIBLE
            // IRadio radio = new CarRadioC(); NO COMPATIBLE
            boolean running = true;
            
            while (running) {
                mostrarMenu();
                int opcion = scanner.nextInt();
                
                switch (opcion) {
                    case 1:
                        radio.turnOn();
                        System.out.println("Radio encendido"); // Con CarRadioA inicia en AM 530
                        mostrarEstado(radio);
                        break;
                        
                    case 2:
                        radio.toggleStationType();
                        System.out. println("Banda cambiada");
                        mostrarEstado(radio);
                        break;
                        
                    case 3:
                        radio.goForward();
                        mostrarEstado(radio);
                        break;
                        
                    case 4:
                        radio.goBackwards();
                        mostrarEstado(radio);
                        break;
                        
                    case 5:
                        System.out.print("Numero de boton (1-12): ");
                        int boton = scanner.nextInt();
                        radio.saveStation(radio.getCurrentStation(), boton);
                        System.out.println("Estacion guardada");
                        break;
                        
                    case 6:
                        System. out.println("Numero de boton (1-12): ");
                        // Se despliega la lista de estaciones guardadas
                        for (int i = 1; i <= 12; i++) {
                            StationValue itemSV = radio.getSavedStations().get(i);
                            if (itemSV != null) {
                                System.out.println(i + ": " + itemSV);      
                            } else {
                                System.out.println(i + ": Vacío");
                            }
                        }
                        int seleccion = scanner.nextInt();
                        radio.selectStation(seleccion);
                        mostrarEstado(radio);
                        break;
                        
                    case 7:
                        radio.turnOff();
                        System.out.println("Radio apagado");
                        running = false;
                        break;
                        
                    default: 
                        System.out.println("Opcion invalida");
                }
                
                System. out.println();
            }
        }
    }
    
    private static void mostrarMenu() {
        System.out.println("--- RADIO ---");
        System.out.println("1. Prender");
        System.out.println("2. Cambiar AM/FM");
        System.out.println("3. Avanzar");
        System.out.println("4. Retroceder");
        System.out.println("5. Guardar estacion");
        System.out.println("6. Seleccionar estacion");
        System.out.println("7. Apagar");
        System.out. print("Opcion: ");
    }
    
    private static void mostrarEstado(IRadio radio) {
        StationValue estacion = radio.getCurrentStation();
        if (estacion != null) {
            System.out.println(estacion.getStationType() + " " + estacion.getFrequency());
        }
    }
}