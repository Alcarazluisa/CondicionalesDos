package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner leerTeclado=new Scanner(System.in);
        Integer opcionJugador;
        String nombreJugador;
        String ciudad;
        Integer edad;
        String purpura="\u001B[35m";

        System.out.println(purpura+"***Bienvenidos al juego de la piedra***");
        System.out.println("Cual es tu nombre: ");
        nombreJugador=leerTeclado.nextLine();

        System.out.println("Donde vive: ");
        ciudad=leerTeclado.nextLine();

        System.out.println("Cual es la edad: ");
        edad=leerTeclado.nextInt();

        //RUTINA PARA VALIDAR SI EL JUGADOR ES MAYOR DE 15 AÑOS
        //SI ES MENOR NO PUEDE JUGAR

        if (edad>= 15){
            System.out.println("Bienvenido vamos a jugar");
            System.out.println("Preparate:");
            System.out.println("Digita tu opcion de juego");
            opcionJugador=leerTeclado.nextInt();
            System.out.println("Elegiste: "+opcionJugador);
            if(opcionJugador==1){
                System.out.println("Piedra🥌");
            }
            else if(opcionJugador==2){
                System.out.println("Papel📑");
            }
            else if(opcionJugador==3){
                System.out.println("Tijera✂");
            }
            else{
                System.out.println("Eleccion INVALIDA ❌");
            }
        }else {
            System.out.println("Lo siento no puedes jugar");
        }

    }
}