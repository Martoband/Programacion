package model;

import java.util.ArrayList;

public class Ahorcado {
    private ArrayList<String> palabras;
    private String palabraSecreta;
    private ArrayList<Character> palabraPrueba;

    public Ahorcado() {
    }

    public Ahorcado(ArrayList<String> palabras) {
        this.palabras = new ArrayList<>(palabras);
    }

    public void setPalabras(ArrayList<String> palabras) {
        this.palabras = palabras;
    }

    public String escogePalabraSecreta() {
        palabraSecreta = palabras.get((int) (Math.random() * palabras.size()));
        palabraSecreta = palabraSecreta.toUpperCase();

        palabraPrueba=new ArrayList<>();
        for (int i = 0; i < numeroLetras(); i++) {
            palabraPrueba.add('_');
        }

        return palabraSecreta;

    }

    public int numeroLetras() {
        return palabraSecreta.length();
    }

    public boolean estaLetra(char letra) {
        letra = Character.toUpperCase(letra);
        boolean coincide = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                palabraPrueba.set(i, letra);
                coincide = true;
            }
            System.out.print(palabraPrueba.get(i));
        }
        return coincide;
    }



}
