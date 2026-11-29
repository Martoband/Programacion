import model.Equipo;
import model.Jugador;
import model.Partido;
import util.Posiciones;


import java.util.ArrayList;

public class Main {

    // TODO. Crear la clase Liga y modelarla: attr como los metodos (BORJA)

    //TODO . REALIZAR BUCLE / SWITCH / MENU ITERATIVO PARA EL "JUEGO" CON IMPRESIÓN FINAL DE RESULTADOS

    public static void main(String[] args) {
        final String[] posiciones = new String[]{"POR", "DEF", "MED", "DEL"};
        // Jugador(id, nombre, apellido, calidad, precio, posicion)
        ArrayList<Jugador> plantillaBarcelona = new ArrayList<>();
        plantillaBarcelona.add(new Jugador(1, "Marc", "Soler", 78, 25, Posiciones.POR));
        plantillaBarcelona.add(new Jugador(2, "Pau", "Vidal", 76, 22, Posiciones.DEF));
        plantillaBarcelona.add(new Jugador(3, "Joan", "Ferrer", 80, 28, Posiciones.MED));
        plantillaBarcelona.add(new Jugador(5, "Ferran", "Roca", 82, 30, Posiciones.DEL));

        ArrayList<Jugador> plantillaTorrelodones = new ArrayList<>();
        plantillaTorrelodones.add(new Jugador(6, "Luis", "Herrero", 76, 24, Posiciones.POR));
        plantillaTorrelodones.add(new Jugador(7, "Carlos", "Gil", 78, 25, Posiciones.DEF));
        plantillaTorrelodones.add(new Jugador(8, "Sergio", "Prieto", 77, 24, Posiciones.MED));
        plantillaTorrelodones.add(new Jugador(10, "Raul", "Ortega", 80, 27, Posiciones.DEL));

        Equipo barcelona = new Equipo("Barcelona", 100, plantillaBarcelona);
        Equipo torrelodones = new Equipo("Torrelodones", 100, plantillaTorrelodones);

        // el constructor de Partido juega el partido
        new Partido(barcelona, torrelodones);

        System.out.println();
       // mostrarGoleadores(barcelona);
        //mostrarGoleadores(torrelodones);
    }

   /* private static void mostrarGoleadores(Equipo equipo) {
        System.out.println("Goleadores del " + equipo.getNombre() + ":");
        for (Jugador jugador : equipo.getPlantilla()) {
            if (jugador.getGoles() > 0) {
                System.out.println(jugador.getNombre() + " " + jugador.getApellido() + ": " + jugador.getGoles());
            }
        }

    }*/
}
