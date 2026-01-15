import java.util. Scanner;

// Espacio para importar JUnit

public class CUI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System. in);
        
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
            
            int option = scanner.nextInt();
            
            switch (option) {
                case 1:
                    radio.turnOn();
                    System.out.println("Radio encendido");
                    break;
                case 2:
                    radio.toggleStationType();
                    System.out.println("Tipo de estación cambiado");
                    break;
                case 3:
                    radio. goForward();
                    System.out.println("Avanzando en el dial");
                    break;
                case 4:
                    radio.goBackwards();
                    System.out. println("Retrocediendo en el dial");
                    break;
                case 5:
                    System.out.print("Ingrese posición (1-12): ");
                    int savePos = scanner.nextInt();
                    radio.saveStation(radio.getCurrentStation(), savePos);
                    System.out. println("Emisora guardada en posición " + savePos);
                    break;
                case 6:
                    System.out.print("Ingrese posición (1-12): ");
                    int selectPos = scanner.nextInt();
                    radio.selectStation(selectPos);
                    System.out.println("Emisora seleccionada");
                    break;
                case 7:
                    radio.turnOff();
                    System.out.println("Radio apagado");
                    break;
                case 8:
                    StationValue current = radio.getCurrentStation();
                    if (current != null) {
                        System.out.println("Estación actual: " + current);
                    } else {
                        System.out. println("Radio apagado");
                    }
                    break;
                case 9:
                    exit = true;
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
        
        scanner. close();
    }
}