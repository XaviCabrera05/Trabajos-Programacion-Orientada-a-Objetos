package retrogaming;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        Inventario inventario = new Inventario();
        
        System.out.println("🚀 Bienvenido al Sistema de RetroGaming\n");

        // Cargar datos automáticamente al iniciar (si existen)
        inventario.cargarDatos("inventario.dat");

        boolean salir = false;

        while (!salir) {
            System.out.println("                    MENÚ PRINCIPAL");
            System.out.println("1. Agregar nuevo videojuego");
            System.out.println("2. Listar todo el inventario");
            System.out.println("3. Buscar por plataforma");
            System.out.println("4. Guardar datos manualmente");
            System.out.println("5. Salir del programa");
            System.out.print("Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    agregarVideojuego(scanner, inventario);
                    break;
                    
                case 2:
                    System.out.println("\n📋 INVENTARIO COMPLETO:");
                    inventario.listarInventario();
                    break;
                    
                case 3:
                    System.out.print("\nIngrese la plataforma a buscar: ");
                    String plataforma = scanner.nextLine();
                    inventario.buscarPorPlataforma(plataforma);
                    break;
                    
                case 4:
                    inventario.guardarDatos("inventario.dat");
                    break;
                    
                case 5:
                    // Guardar automáticamente antes de salir
                    inventario.guardarDatos("inventario.dat");
                    System.out.println("\n💾 Datos guardados correctamente.");
                    System.out.println("👋 ¡Gracias por usar RetroGaming! Hasta pronto.");
                    salir = true;
                    break;
                    
                default:
                    System.out.println("❌ Opción inválida. Intente de nuevo.");
            }
        }
        
        scanner.close();
    }

    // Método auxiliar para agregar juegos
    private static void agregarVideojuego(Scanner scanner, Inventario inventario) {
        System.out.println("\n--- Nuevo Videojuego ---");
        
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        
        System.out.print("Plataforma: ");
        String plataforma = scanner.nextLine();
        
        System.out.print("Año de lanzamiento: ");
        int anio = scanner.nextInt();
        
        System.out.print("Precio: $");
        double precio = scanner.nextDouble();
        scanner.nextLine(); // limpiar buffer

        Videojuego juego = new Videojuego(titulo, plataforma, anio, precio);
        inventario.agregarVideojuego(juego);
        
        System.out.println("✅ ¡Videojuego agregado exitosamente!");
    }
}