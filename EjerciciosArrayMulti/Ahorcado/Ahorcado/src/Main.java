import model.Ahorcado;

import java.util.ArrayList;

// TODO realiza un programa que permita la funcionalidad del ahorcado
// de inicio hay un array de 10 elementos con palabras [a,s,d,f,g,h,j,k,l,ñ,z,x]
// el sistema seleccionara aleatoriamente una palabra -> hola
// la palabra a adivinar tiene 4 letras
// indica la primera letra: a ---a
// indica la primera letra: z ---a has perdido una vida
// indica la primera letra: h h--a
// continuar hasta que me quede sin vidas o adivine la palabra
// UTILIZAR POO//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<String> palabras = new ArrayList<>();
        palabras.add("peluche");
        palabras.add("coche");
        palabras.add("Moto");
        palabras.add("Arroz");
        palabras.add("Casa");
        palabras.add("Telefono");
        palabras.add("Libro");
        Ahorcado ahorcado = new Ahorcado(palabras);


        System.out.println(ahorcado.escogePalabraSecreta());
        System.out.println(ahorcado.estaLetra('a'));

    }
}