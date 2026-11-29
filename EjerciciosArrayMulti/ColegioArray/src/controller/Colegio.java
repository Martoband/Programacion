package controller;

import model.Alumno;

public class Colegio {
    private Alumno[] alumnos;
    private String nombre;

    public Alumno[] getAlumnos() {
        return alumnos;
    }


    public Colegio(){}

    public Colegio(String nombre){
        this.nombre=nombre;
        this.alumnos=new Alumno[5];//[null,null,null,null,null]
    }

    public Colegio(String nombre, int plazas){
        this.nombre=nombre;
        this.alumnos=new Alumno[plazas];//[plazas*null], tantos null como int plazas
    }

    //


public boolean inscribirAlumno(Alumno alumno){
    for (int i = 0; i < alumnos.length; i++) {
        if(alumnos[i]==null){
            //validacion, solo si no hay uno con dni identico
           if(buscarAlumno(alumno.getDni()==null)){
            alumnos[i]=alumno;
            return true;
           }
        }

    }
return false;
}
public Alumno buscarAlumno (String dni){
        //recorre y en cada vuelta pregunta al alumno por su dni
        for(Alumno item :alumnos) {//objeto Alumno - item alumno : array alumnos
        if(item != null && item.getDni().equalsIgnoreCase(dni)){
            return item;
        }
        }
return null;
}
    public void mostrarAlumnos(){
        for (Alumno item : alumnos){
            //verificar para null
            if(item!=null) {
                item.mostrarDatos();//metodo de la clase alumno
            }
        }
    }

    public void setAlumnos(Alumno[] alumnos) {
        this.alumnos = alumnos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
