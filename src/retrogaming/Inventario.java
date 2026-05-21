package retrogaming;

import java.io.*;
import java.util.ArrayList;

public class Inventario implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private ArrayList<Videojuego> videojuegos;

    public Inventario() {
        videojuegos = new ArrayList<>();
    }

    public void agregarVideojuego(Videojuego juego) {
        videojuegos.add(juego);
    }

    public void listarInventario() {
        if (videojuegos.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }
        System.out.println("INVENTARIO DE RETROGAMING\n");
        for (Videojuego v : videojuegos) {
            System.out.println("----------------------");
            v.mostrarInformacion();
        }
    }

    public void buscarPorPlataforma(String plataforma) {
        boolean encontrado = false;
        System.out.println("=== Juegos en plataforma: " + plataforma + " ===\n");
        
        for (Videojuego v : videojuegos) {
            if (v.getPlataforma().equalsIgnoreCase(plataforma)) {
                v.mostrarInformacion();
                encontrado = true;
            }
        }
        
        if (!encontrado) {
            System.out.println("No se encontraron juegos para la plataforma: " + plataforma);
        }
    }


    public void guardarDatos(String nombreArchivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nombreArchivo))) {
            oos.writeObject(videojuegos);
            System.out.println(" Datos guardados correctamente en: " + nombreArchivo);
        } catch (IOException e) {
            System.out.println(" Error al guardar datos: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void cargarDatos(String nombreArchivo) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nombreArchivo))) {
            videojuegos = (ArrayList<Videojuego>) ois.readObject();
            System.out.println("Datos cargados correctamente desde: " + nombreArchivo);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar datos: " + e.getMessage());
        }
    }
}