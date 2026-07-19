import java.util.Scanner;

public class Artistas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String [] artistas = {"Shakira", "Will Smith", "Justin Biever", "Cold Play", "Red Hot Chilly Papers"};
        Boolean continuar = true;
        while(continuar) {
            System.out.println("\n--- MENÚ ARTISTAS DE CINE ---");
            System.out.println("""
                    1- Mostrar todos los actores / actrices
                    2- Modificar un actor / actriz por su índice
                    3- Encontrar un actor / actriz
                    4- Salir
                    Elige una opción:\s""");
            String opcion = sc.nextLine();

            switch (opcion) {
                case "1" -> {
                    System.out.println("\n--- Lista de Actores / Actrices ---");
                    for (int i = 0; i < artistas.length; i++) {
                        System.out.println(i + ": " + artistas[i]);
                    }
                }
                case "2" -> {
                    System.out.print("Introduce el número de índice que deseas modificar: ");
                    int indice = Integer.parseInt(sc.nextLine());
                    if (indice >= 0 && indice < artistas.length) {
                        System.out.print("Introduce el nuevo nombre para [" + artistas[indice] + "]: ");
                        String nuevoNombre = sc.nextLine();
                        artistas[indice] = nuevoNombre;
                        System.out.println("✅ Modificado correctamente.");
                    } else {
                        System.out.println("❌ Índice no válido.");
                    }
                }
                case "3" -> {
                    System.out.print("Escribe el nombre del artista que quieres buscar: ");
                    String artistaBuscar = sc.nextLine();
                    boolean encontrado = false;
                    for (String artista : artistas) {
                        if (artista.equalsIgnoreCase(artistaBuscar)) {
                            encontrado = true;
                            break;
                        }
                    }

                    if (encontrado) {
                        System.out.println("🔍 Sí, está en la lista.");
                    } else {
                        System.out.println("🔍 No, no está en la lista.");
                    }

                }
                case "4" -> {
                    System.out.println("Saliendo del programa...");
                    continuar = false;
                }
            }
        }
    }
}
