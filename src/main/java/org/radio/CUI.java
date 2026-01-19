package org.radio;

import java.util.Scanner;
import java.util.logging.Logger;

public class CUI {
    private static final Logger logger = Logger.getLogger(CUI.class.getName());
    
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            // FOR TESTING PURPOSES, YOU CAN SWITCH BETWEEN IMPLEMENTATIONS HERE
            IRadio radio = new CarRadioA();
            // IRadio radio = new CarRadioB(); // THIS LINE CAN BE UNCOMMENTED WHEN CarRadioB IS IMPLEMENTED
            
            boolean exit = false;
            
            while (!exit) {
            logger.info("\n---- RADIO MENU ----");
            logger.info("1. Prender el radio");
            logger.info("2. Cambiar de AM a FM");
            logger.info("3. Avanzar en el dial");
            logger.info("4. Retroceder en el dial");
            logger.info("5. Guardar emisora");
            logger.info("6. Seleccionar emisora guardada");
            logger.info("7. Apagar el radio");
            logger.info("8. Ver emisora actual");
            logger.info("9. Salir");
            logger.info("Seleccione una opción:  ");
            
            int option = teclado.nextInt();
            
            switch (option) {
                case 1:
                    radio.turnOn();
                    logger.info("\nRadio encendido");
                    break;
                case 2:
                    radio.toggleStationType();
                    logger.info("\nTipo de estación cambiado");
                    break;
                case 3:
                    radio.goForward();
                    logger.info("\nAvanzando en el dial");
                    break;
                case 4:
                    radio.goBackwards();
                    logger.info("\nRetrocediendo en el dial");
                    break;
                case 5:
                    logger.info("\nIngrese posición (1-12): ");
                    int savePos = teclado.nextInt();
                    radio.saveStation(radio.getCurrentStation(), savePos);
                    logger.info("Emisora guardada en posición {0}");
                    break;
                case 6:
                    logger.info("\nIngrese posición (1-12): ");
                    int selectPos = teclado.nextInt();
                    radio.selectStation(selectPos);
                    logger.info("Emisora seleccionada");
                    break;
                case 7:
                    radio.turnOff();
                    logger.info("\nRadio apagado");
                    break;
                case 8:
                    StationValue current = radio.getCurrentStation();
                    if (current != null) {
                        logger.info("\nEstación actual: {0}");
                        if (logger.isLoggable(java.util.logging.Level.INFO)) {
                            logger.info(String.valueOf(current));
                        }
                    } else {
                        logger.info("\nRadio apagado");
                    }
                    break;
                case 9:
                    exit = true;
                    logger.info("\nHas salido del sistema");
                    break;
                default:
                    logger.info("\nOpción inválida");
            }
        }
        }
    }
}