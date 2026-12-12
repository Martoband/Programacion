package model;

import util.Posiciones;


import static util.Posiciones.*;


public class Partido {

    private String nombre;
    private String resultado;
    private int golesEquipoLocal;
    private int golesEquipoVisitante;
    private int posesionesPartido = 5; // TODO -> PODRIA SER FINAL, O INCLUSO UN RANDOM ENTRE 3 Y 10 (por ejemplo)
    private static final int SUERTE =40;
    private Equipo local;
    private Equipo visitante;
    Equipo atacante;
    Equipo defensor;
    Equipo auxiliar;

    public void reiniciarEstadisticas(Equipo equipo){
        equipo.setGolesPartido();
        equipo.setParadasPartido();
        equipo.setPerdidasPartido();
        equipo.setRobosPartido();
    }
//TODO LOS PRINTS DE ESTE MÉTODO HABRÍA QUE PASARLOS POR VIEW
public void jugarPartido(){
    reiniciarEstadisticas(local);
    reiniciarEstadisticas(visitante);
    if (Math.random() > 0.50) {
        atacante = local;
        defensor = visitante;
    } else {
        atacante = visitante;
        defensor = local;
    }
    reiniciarEstadisticas(local);
    reiniciarEstadisticas(visitante);

    defensor.setGolesPartido();
    for (int i = 0; i < posesionesPartido; i++) {

        if (conSuerte(atacante.calidadPosicion(MED)) >= conSuerte(defensor.calidadPosicion(MED))) {
            //pasa del medio campo
            //System.out.printf("%s ha pasado del medio campo.%n", atacante.nombrePosicion(MED));
            atacante.jugadorPosicion(MED).setPasesCompletados(1);
            atacante.jugadorPosicion(MED).setPasesRealizados(1);
            if (conSuerte(atacante.calidadPosicion(Posiciones.DEL)) >= conSuerte(defensor.calidadPosicion(Posiciones.DEF))) {
                //System.out.printf("%s ha superado a la defensa. Oportunidad de GOL. %n", atacante.nombrePosicion(Posiciones.DEL));
                atacante.jugadorPosicion(DEL).setRegates(1,1);

                if (conSuerte(atacante.calidadPosicion(Posiciones.DEL)) > conSuerte(defensor.calidadPosicion(Posiciones.POR))) {
                    atacante.modificarGolesPartido(1);//Estadistica equipo
                    atacante.jugadorPosicion(Posiciones.DEL).setGoles(1);//Estadistica Jugador
                   // System.out.printf("GOOOOOOOOOOOOL!!! HA MARCADO %s !!!!!! ", atacante.nombrePosicion(Posiciones.DEL));
                 //   System.out.printf("Resultado %s - %s %n", local.getGolesPartido(), visitante.getGolesPartido());
                } else {
               //     System.out.printf("%s no ha podido marcar, tremendo paradón de %s. Posesión para %s", atacante.nombrePosicion(Posiciones.DEL), defensor.nombrePosicion(Posiciones.POR), defensor.getNombre());
                defensor.jugadorPosicion(POR).setParadas(1);

                }
            } else {
             //   System.out.printf("%s ha perdido la pelota, la ha recuperado %s .Balón para %s .%n", atacante.nombrePosicion(Posiciones.DEL), defensor.nombrePosicion(Posiciones.DEF), defensor.getNombre());
                atacante.jugadorPosicion(DEL).setRegates(1,0);
                defensor.jugadorPosicion(DEF).setRobos(1);


            }
        } else {
           // System.out.printf("%s ha perdido la pelota, la ha recuperado %s .Balón para %s .%n", atacante.nombrePosicion(MED), defensor.nombrePosicion(MED), defensor.getNombre());
            defensor.jugadorPosicion(MED).setRobos(1);
            auxiliar = atacante;//CAMBIO DE POSESIÓN
            atacante = defensor;
            defensor = auxiliar;
        }

    }
    if(golesEquipoLocal>golesEquipoVisitante){
        local.setPuntos(3);
    }else if(golesEquipoLocal<golesEquipoVisitante){
        visitante.setPuntos(3);
    }else{
        local.setPuntos(1);
        visitante.setPuntos(1);
    }
    golesEquipoLocal = local.getGolesPartido();
    golesEquipoVisitante = visitante.getGolesPartido();
    local.setGolesLiga(golesEquipoLocal);
    visitante.setGolesLiga(golesEquipoVisitante);
    resultado = golesEquipoLocal+ " - "+golesEquipoVisitante;
    System.out.printf("Fin del partido. Resultado %s ",resultado);

}

    public Partido(Equipo local, Equipo visitante) {
        this.nombre = "Partido de liga " + local.getNombre() + "-" + visitante.getNombre();
this.local=local;
this.visitante=visitante;

    }
    private int conSuerte(int calidad) {
        return calidad + (int) (Math.random() * (SUERTE + 1));
    }

    public String resultadoPartido() {

        return resultado;
    }
    public Equipo getLocal(){
        return local;
    }
    public Equipo getVisitante(){
        return visitante;
    }
    }
