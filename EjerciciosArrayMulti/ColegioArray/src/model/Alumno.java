package model;

import utils.NotaException;

public class Alumno {
    private String nombre, dni;
    private double nota;
public Alumno(String nombre, String dni){
    this.nombre=nombre;
    this.dni=dni;
    nota=-1;//iniciamos en -1 para saber que el alumno ha sido creado
}
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        //validaciones
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
       //validaciones
        this.dni = dni;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) throws NotaException{
       //validaciones
        if(nota<0){
            throw new NotaException("Nota invalida");
        }
        this.nota = nota;
    }
    public void mostrarDatos(){//con SOUTV te da directamente la siguiente linea con opcion de qué valor quieres imprimir
        System.out.println("nombre = " + nombre);
        System.out.println("dni = " + dni);
        System.out.println("nota = " + nota);

    }
}
