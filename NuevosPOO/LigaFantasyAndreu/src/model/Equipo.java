package model;

import util.Posiciones;

import java.util.ArrayList;



public class Equipo {
    private String codigo;
    private String nombre;
    private int puntos;
    private int presupuesto;
    private ArrayList<Jugador> plantilla;
    private static int contador;
    private int golesPartido;
    private int golesLiga;
    private int robosPartido;
    private int robosLiga;
    private int perdidasPartido;
    private int perdidasLiga;
    private int paradasPartido;
    private int paradasLiga;



    public Equipo() {
    }



    public Equipo(String nombre, int presupuesto) {
        this.nombre = nombre;
        // this.puntos = 0;
        this.presupuesto = presupuesto;
        this.plantilla = new ArrayList<>();
        // this.plantilla = plantilla;
        codigo = "" + nombre.charAt(0) + nombre.charAt(1) + nombre.charAt(2);
        codigo = codigo.toUpperCase() + String.format("%03d", contador);
        contador++;

    }

    public Equipo(String nombre, int presupuesto, ArrayList<Jugador> plantilla) {
        this.nombre = nombre;
        // this.puntos = 0;
        this.presupuesto = presupuesto;
        this.plantilla = plantilla;
        codigo = "" + nombre.charAt(0) + nombre.charAt(1) + nombre.charAt(2);
        codigo = codigo.toUpperCase() + String.format("%03d", contador);
        contador++;
    }

    //buscar por POSICION este metodo sirve para el desarrollo del partido
    public int calidadPosicion(Posiciones posicion) {
        for (Jugador item : plantilla) {
            if (item.getPosicion() == posicion) {
                return item.getCalidad();
            }
        }
        return 0;
    }

    public Jugador jugadorPosicion(Posiciones posicion) {
        for (Jugador item : plantilla) {
            if (item.getPosicion() == posicion) {
                return item;
            }
        }
        return null;

    }

    //buscar por POSICION este metodo sirve para el desarrollo del partido
    public String nombrePosicion(Posiciones posicion) {
        for (Jugador item : plantilla) {
            if (item.getPosicion() == posicion) {
                return item.getNombre();
            }
        }
        return null;
    }

    // fichar jugadores
    public void ficharJugador(Jugador jugador) {
        // no mas de 3 jugadores por plantilla
        // presupuesto suficiente
        if (plantilla.size() < 4 && presupuesto >= jugador.getPrecio()) {
            this.plantilla.add(jugador);
            presupuesto -= jugador.getPrecio();
            System.out.println("Jugador fichado!!!");
        } else {
            System.out.println("No se puede dar el fichaje");
        }
    }

    public void venderJugador(int id) {
        // buscar!
        Jugador jugador = buscarJugador(id);
        if (jugador != null) {
            presupuesto += jugador.getPrecio();
            plantilla.remove(jugador);
            System.out.printf("%s vendido correctamente", jugador.getNombre());
        } else {
            System.out.println("No se puede vender, no esta en plantilla");
        }
    }

    public void mostrarDatos() {
        System.out.println("nombre = " + nombre);
        System.out.println("presupuesto = " + presupuesto);
    }

    public void mostrarPlantilla() {
        System.out.println("Mostrando la plantilla del " + nombre);
        for (Jugador item : plantilla) {
            item.mostrarDatos();
        }
    }

    private Jugador buscarJugador(int id) {
        for (Jugador item : plantilla) {
            if (item.getId() == id)
                return item;
        }
        return null;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public int getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(int presupuesto) {
        this.presupuesto = presupuesto;
    }

    public ArrayList<Jugador> getPlantilla() {
        return plantilla;
    }

    public void setPlantilla(ArrayList<Jugador> plantilla) {
        this.plantilla = plantilla;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setGolesPartido() {
        this.golesPartido = 0;
    }

    public void modificarGolesPartido(int numero) {
        this.golesPartido += numero;

    }

    public int getGolesPartido() {
        return golesPartido;
    }

    public void setGolesLiga(int goles) {
        this.golesLiga += goles;
    }

    public int getGolesLiga() {
        return golesLiga;
    }


    public int getRobosPartido() {
        return robosPartido;
    }

    public void setRobosPartido() {
        this.robosPartido = 0;
    }

    public int getRobosLiga() {
        return robosLiga;
    }

    public void setRobosLiga(int robosLiga) {
        this.robosLiga = robosLiga;
    }

    public int getPerdidasPartido() {
        return perdidasPartido;
    }

    public void setPerdidasPartido() {
        this.perdidasPartido = 0;
    }

    public int getPerdidasLiga() {
        return perdidasLiga;
    }

    public void setPerdidasLiga(int perdidasLiga) {
        this.perdidasLiga = perdidasLiga;
    }

    public int getParadasPartido() {
        return paradasPartido;
    }

    public void setParadasPartido() {
        this.paradasPartido = 0;
    }

    public int getParadasLiga() {
        return paradasLiga;
    }

    public void setParadasLiga(int paradasLiga) {
        this.paradasLiga = paradasLiga;
    }
}
