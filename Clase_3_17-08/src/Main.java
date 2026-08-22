import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        mostrarMenu();
    }

    static void mostrarMenu() {
        String opcionUsuario;
        Scanner sc = new Scanner(System.in);
        Personaje personaje_1 = new Personaje();
        System.out.println("|| Bienvenidos a Nueva Eridu ||");

        boolean actividadDeMenu = true;
        while (actividadDeMenu) {
            
        System.out.println("1.- Crear personaje");
        System.out.println("2.- Ver Personaje");
        System.out.println("3.- Salir");

        System.out.print("Ingrese su seleccion []: ");
        opcionUsuario = sc.nextLine();

        System.out.println("La opcion escojida es: " + opcionUsuario);

        switch (opcionUsuario) {
            case "1":
                System.out.println("Creaccion de personaje");

                System.out.print("\n Como llamaras a tu Agente? []: ");
                personaje_1.chequearNombre(sc.nextLine());
                System.out.print("\n Cual es la faccion de tu Agente? []: ");
                personaje_1.faccion = sc.nextLine();
                System.out.print("\n Indique la HP de tu Agente []: ");
                // Ya no lo haremos asi
                // personaje_1.vida = Integer.parseInt(sc.nextLine());

                personaje_1.setearVida(Integer.parseInt(sc.nextLine()));
                

                break;
            case "2":
                System.out.println("Ver personajes");
                System.out.println("\n El Agente " + personaje_1.nombre + ", es de la faccion " + personaje_1.faccion + " y tiene " + personaje_1.verVida() + " puntos de hp \n");

                break;
            case "3":
                System.out.println("Gracias por jugar!");
                actividadDeMenu = false;
                sc.close();
                break;
        
            default:
                System.out.println("Porfavor ingrese una de las opcciones disponibles!");
                break;
        }
        }
    }

}
