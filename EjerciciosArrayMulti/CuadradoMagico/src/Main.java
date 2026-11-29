import utils.DiferenteExteption;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
CuadradoMagico c1= new CuadradoMagico();
Scanner sc =new Scanner(System.in);

int opcion;
do{
    System.out.println("--MENU--");
    System.out.println("1.-Set Cuadrado");
    System.out.println("2.-Comprobar si es magico");
    System.out.println("3.-Mostrar Cuadrado");
    System.out.println("4.-Rellenar Cuadrado hasta que sea mágico");
    System.out.println("0.- SALIR");


    opcion = sc.nextInt();
    switch(opcion){
        case 1->{
            System.out.println("Dime las filas");
            int row = sc.nextInt();
            System.out.println("Dime las columnas");
            int col = sc.nextInt();
            try{
                c1.setCuadrado(row,col);
            }catch(DiferenteExteption e){
                System.out.println(e.getMessage());
            }


            break;
        }
        case 2 ->{
if(c1 !=null && c1.esMagico()){
    System.out.println("Enhorabuena! Es mágico");
            }else if (c1 != null){
    System.out.println("Lo siento, no es mágico...");
}else{

    System.out.println("Aun no se ha creado ningun cuadrado");
}
            break;
        }
        case 3 ->{
if(c1!=null){c1.mostrarCuadrado();
}else{
    System.out.println("Aun no se ha creado ningun cuadrado");
}
            break;
        }
        case 4->{
            int contador=0;
            do{
                c1.rellenarCuadrado();
                contador++;
            }while(!c1.esMagico());
            System.out.printf("Enhorabuena, has conseguido un cuadrado mágico en %d intentos %n",contador);
            c1.mostrarCuadrado();



        }



        case 0 ->{
            System.out.println("Has elegido 'Salir'");
            break;
        }
    }

}while(opcion!=0);

    }
}