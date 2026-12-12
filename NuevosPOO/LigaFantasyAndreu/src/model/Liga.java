package model;

import util.Posiciones;

import java.util.ArrayList;

/*TODO->métodos-> Añadir equipos a la liga DONE
Mostrar equipos DONE
Crear Array de jugadores disponibles. Eliminarlos del Array de agentes libres si se han fichado.
*/
public class Liga {
    private ArrayList<Equipo> liga;
    private String nombre;
    private int numeroEquipos;
    private ArrayList<Jugador> agenteLibre = new ArrayList<>();

    private ArrayList<Partido> competicion;


    public Liga() {
    }

    public Liga(String nombre, int numeroEquipos) {
        this.nombre = nombre;
        this.numeroEquipos = numeroEquipos;
    }

    public ArrayList<Partido> getCompeticion() {
        return competicion;
    }

    public void crearJugadorCalidad(int id, String nombre, String apellido, int calidad, int precio, Posiciones posicion){
    Jugador jugador = new Jugador(id, nombre,apellido,calidad,precio,posicion);
    agenteLibre.add(jugador);
        if (calidad > 90) {
            jugador.setEstrella(true);
        }
        jugador.setDisponible(true);

    }
    public void crearJugador(int id, String nombre, String apellido, int precio, Posiciones posicion){
        Jugador jugador = new Jugador(id, nombre,apellido,precio,posicion);
        agenteLibre.add(jugador);
        jugador.setCalidad((int) (Math.random() * 21) + 60);// 60-80
        if (jugador.getCalidad() > 90) {
            jugador.setEstrella(true);
        }
        jugador.setDisponible(true);

    }

    public Jugador buscarJugadorNombre(String nombreJugador){ //FILTRA POR NOMBRE
        for(Jugador item:agenteLibre){
            if(nombreJugador.equalsIgnoreCase(item.getNombre())){
                return item;
            }
        } return null;
    }
    public Jugador buscarJugadorApellido(String apellidoJugador){
        for(Jugador item:agenteLibre){
            if(apellidoJugador.equalsIgnoreCase(item.getApellido())){
                return item;
            }
        }return null;
    }
public void setCompeticion() {
    this.competicion = new ArrayList<>();
    //Inicializa y rellena el arrayList competicion con la ida y la vuelta de todos los equipos en Local y Visitante
    for (int i = 0; i < liga.size(); i++) {
        for (int j = 0; j < liga.size(); j++) {
            if (i != j) {
                competicion.add(new Partido(liga.get(i), liga.get(j)));
            }
        }

    }
}
public void jugarCompeticion(ArrayList<Partido> competicion){
        for (Partido item: competicion){
            item.jugarPartido();
        }
}


    public void anyadirEquipo(Equipo equipo) {
        if (liga.size() < numeroEquipos && !estaEquipo(equipo)) {
            liga.add(equipo);
        }
    }

    public void mostrarEquipos() {
        for (Equipo item : liga) {
            System.out.println(item.getNombre());
        }
    }

    public boolean estaEquipo(Equipo equipo) {
        for (Equipo item : liga) {
            if (item.getCodigo().equals(equipo.getCodigo())) {
                return true;
            }
        }
        return false;

    }

    public ArrayList<Equipo> getLiga() {
        return liga;
    }

    public void setLiga(ArrayList<Equipo> liga) {
        this.liga = liga;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getnEquipos() {
        return numeroEquipos;
    }

    public void setnEquipos(int nEquipos) {
        this.numeroEquipos = nEquipos;
    }

    public ArrayList<Jugador> getAgenteLibre() {
        return agenteLibre;
    }

    public void setAgenteLibre(ArrayList<Jugador> agenteLibre) {
        this.agenteLibre = agenteLibre;
    }
}
