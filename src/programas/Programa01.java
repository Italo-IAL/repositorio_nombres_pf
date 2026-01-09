package programas;

import java.util.Scanner;
public class Programa01 {
       //Metodo principal
    public static void main(String args[]){
        //Deckaracion de variables
        String empleado;
        double a,b,c,tc,pc;
        //creando el objeto lectura
        Scanner lectura=new Scanner(System.in);
        //Entrada de datos
        System.out.print("Nombre empleado: ");
        empleado=lectura.next();
        System.out.print("Primera compra: ");
        a=lectura.nextDouble();
        System.out.print("Segunda compra: ");
        b=lectura.nextDouble();
        System.out.print("Tercera compra: ");
        c=lectura.nextDouble();
        //Proceso de datos
        tc=(a+b+c);
        pc=tc/3;
        //Salida de datos
        System.out.println("Total compras: "+tc);
        System.out.println("Promedio compras : "+pc);
        System.out.println("COMENTARIO FINAL AGREGADO ITALO ALVAREZ ");
    }//Fin del método
}//Fin del programa