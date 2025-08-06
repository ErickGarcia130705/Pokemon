import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrenador 1: ");
        String nombre1 = sc.nextLine();
        System.out.print("Entrenador 2: ");
        String nombre2 = sc.nextLine();


        Ataque ataque1 = new Ataque("Golpe duro", "+15 ataque", 30);
        Ataque ataque2 = new Ataque("Escudito", "+20 defensa", 40);


        List<Pokemon> lista1 = new ArrayList<>();
        lista1.add(new Pokemon("Charizard", "Fuego", 50, 30, ataque1));
        lista1.add(new Pokemon("Bulbasaur", "Planta", 45, 35, ataque2));
        lista1.add(new Pokemon("Growlithe", "Fuego", 48, 28, ataque1));
        lista1.add(new Pokemon("Chikorita", "Planta", 42, 32, ataque2));

        List<Pokemon> lista2 = new ArrayList<>();
        lista2.add(new Pokemon("Squirtle", "Agua", 45, 40, ataque2));
        lista2.add(new Pokemon("Pikachu", "Eléctrico", 55, 25, ataque1));
        lista2.add(new Pokemon("Poliwag", "Agua", 46, 34, ataque2));
        lista2.add(new Pokemon("Magnemite", "Eléctrico", 49, 31, ataque1));

        Entrenador e1 = new Entrenador(nombre1, lista1);
        Entrenador e2 = new Entrenador(nombre2, lista2);

        Batalla batalla = new Batalla(e1, e2);

        int opcion;
        do {
            System.out.println("1. Batalla");
            System.out.println("2. Ganador");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1:
                    List<String> resumen = batalla.iniciarBatalla();
                    for (String linea : resumen) {
                        System.out.println(linea);
                    }
                    break;
                case 2:
                    System.out.println(batalla.decirGanador());
                    break;
                case 3:
                    System.out.println("Saliendo");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 3);

        sc.close();
    }
}
