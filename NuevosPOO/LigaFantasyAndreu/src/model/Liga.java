package model;

import java.util.ArrayList;
/*TODO->métodos-> Añadir equipos a la liga DONE
Mostrar equipos DONE
Crear Array de jugadores disponibles. Eliminarlos del Array de agentes libres si se han fichado.

* 
*/
public class Liga {
    private ArrayList<Equipo> liga;
    private String nombre;
    private int nEquipos;
    private ArrayList<Equipo> agenteLibre;

    
    
    public Liga (){}
    
    public Liga (String nombre,int nEquipos){
        this.nombre=nombre;
        this.nEquipos=nEquipos;
    }
    
    public void anyadirEquipo(Equipo equipo){
        if( liga.size()<nEquipos && !estaEquipo(equipo)){
          liga.add(equipo);
        }
    }

    public void mostrarEquipos(){
        for (Equipo item : liga){
            System.out.println(item.getNombre());
        }
    }

public boolean estaEquipo(Equipo equipo){
        for (Equipo item : liga){
            if (item.getCodigo().equals(equipo.getCodigo())){
                return true;
            }
        }return false;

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
        return nEquipos;
    }

    public void setnEquipos(int nEquipos) {
        this.nEquipos = nEquipos;
    }

    public ArrayList<Equipo> getAgenteLibre() {
        return agenteLibre;
    }

    public void setAgenteLibre(ArrayList<Equipo> agenteLibre) {
        this.agenteLibre = agenteLibre;
    }
}
