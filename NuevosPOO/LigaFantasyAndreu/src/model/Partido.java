package model;

import util.Posiciones;

import java.sql.SQLOutput;


public class Partido {

    private String nombre;
    private String resultado;
    private int golesEquipoLocal;
    private int golesEquipoVisitante;
    private int posesionesPartido = 5;
    private static final int SUERTE =40;


    public Partido(Equipo local, Equipo visitante) {
        Equipo atacante;
        Equipo defensor;
        Equipo auxiliar;

        this.nombre = "Partido de liga " + local.getNombre() + "-" + visitante.getNombre();

        if (Math.random() > 0.50) {
            atacante = local;
            defensor = visitante;
        } else {
            atacante = visitante;
            defensor = local;
        }
        atacante.setGolesPartido();
        defensor.setGolesPartido();
        for (int i = 0; i < posesionesPartido; i++) {

            if (conSuerte(atacante.calidadPosicion(Posiciones.MED)) >= conSuerte(defensor.calidadPosicion(Posiciones.MED))) {
                //pasa del medio campo
                System.out.printf("%s ha pasado del medio campo.%n", atacante.nombrePosicion(Posiciones.MED));
                if (conSuerte(atacante.calidadPosicion(Posiciones.DEL)) >= conSuerte(defensor.calidadPosicion(Posiciones.DEF))) {
                    System.out.printf("%s ha superado a la defensa. Oportunidad de GOL. %n", atacante.nombrePosicion(Posiciones.DEL));
                    if (conSuerte(atacante.calidadPosicion(Posiciones.DEL)) > conSuerte(defensor.calidadPosicion(Posiciones.POR))) {
                        atacante.modificarGolesPartido(1);//Estadistica equipo
                        atacante.jugadorPosicion(Posiciones.DEL).setGoles(1);//Estadistica Jugador
                        System.out.printf("GOOOOOOOOOOOOL!!! HA MARCADO %s !!!!!! ", atacante.nombrePosicion(Posiciones.DEL));
                        System.out.printf("Resultado %s - %s %n", local.getGolesPartido(), visitante.getGolesPartido());



                    } else {
                        System.out.printf("%s no ha podido marcar, tremendo paradón de %s. Posesión para %s", atacante.nombrePosicion(Posiciones.DEL), defensor.nombrePosicion(Posiciones.POR), defensor.getNombre());

                    }
                } else {
                    System.out.printf("%s ha perdido la pelota, la ha recuperado %s .Balón para %s .%n", atacante.nombrePosicion(Posiciones.DEL), defensor.nombrePosicion(Posiciones.DEF), defensor.getNombre());

                }
            } else {
                System.out.printf("%s ha perdido la pelota, la ha recuperado %s .Balón para %s .%n", atacante.nombrePosicion(Posiciones.MED), defensor.nombrePosicion(Posiciones.MED), defensor.getNombre());
                auxiliar = atacante;
                atacante = defensor;
                defensor = auxiliar;
            }

        }
        golesEquipoLocal = local.getGolesPartido();
        golesEquipoVisitante = visitante.getGolesPartido();
        local.setGolesLiga(golesEquipoLocal);
        visitante.setGolesLiga(golesEquipoVisitante);
        resultado = golesEquipoLocal+ " - "+golesEquipoVisitante;
        System.out.printf("Fin del partido. Resultado %s ",resultado);


    }

    private int conSuerte(int calidad) {
        return calidad + (int) (Math.random() * (SUERTE + 1));
    }

    public String resultadoPartido() {

        return resultado;
    }
}
