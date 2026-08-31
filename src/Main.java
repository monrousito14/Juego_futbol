import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        mostrarMenu();

    }
        static void mostrarMenu(){
        Scanner scanner = new Scanner(System.in);
        boolean iniciar_menu = true;


        System.out.println("BIENVENIDO AL JUEGO DE FUTBOL MÁS BACAN");

        System.out.println("A continuación deberás de ingresar los datos de usuario");
        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine();
        System.out.println("Entonces tu nombre es: " + nombre);
        System.out.print("Ingresa tu apellido: ");
        String apellido =  scanner.nextLine();
        System.out.println("tu apellido es"+ apellido);
        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt();
        System.out.println("tu edad es "+edad);


        while (iniciar_menu){
        System.out.println("=== SELECCIÓN DE ESTILO ===");
        System.out.println("1. DC (Delantero centro)");
        System.out.println("2. MC (Mediocampista)");
        System.out.println("3. DFC (Defensor central)");
        System.out.println("4. POR (Portero)");
        System.out.print("Ingresa tu elección: ");
        int opcion_elegida = scanner.nextInt();
        

        switch (opcion_elegida){
            case 1:
                System.out.println("El usuario ha escogido ser delantero centro");
                iniciar_menu = false;
                break;
            case 2:
                System.out.println("El usuario ha escogido ser mediocampista");
                iniciar_menu = false;
                break;
            case 3:
                System.out.println("El usuario ha escogido ser defensor");
                iniciar_menu = false;
                break;
            case 4:
                System.out.println("El usuario ha escogido ser portero");
                iniciar_menu = false;
                break;
            default:
                System.out.println("Ingresa una de las 4 opciones disponibles.");
                break;
        }
        }
        
    }

    
}
