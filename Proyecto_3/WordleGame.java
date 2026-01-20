package com.david.test.Proyecto_3;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

/*
 * Es la clase principal para la union de las funciones en las diferentes clases
 *
 * Esta clase permite jugar al wordle en la terminal.
 *
 * @author David Lopez
 * @version 1.0
 * @since 2024-11-24
 * */

public class WordleGame {


    /**
     * Esta funcion es el main que da vida al juego
     *
     * @param args
     *
     * Y va haciendo que puedas jugar en tiempo real al wordle
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ConsoleUtils.dibujarWordle();

        System.out.print("Que longitud quieres jugar el juego, 5 o 7: ");
        int longPal = sc.nextInt();
        sc.nextLine();

        while (longPal != 5 && longPal != 7) {
            System.out.print("Longitud invalida, la longitud que quieres jugar 5 o 7: ");
            longPal = sc.nextInt();
            sc.nextLine();
        }

        String palaraSecreta = DictionaryUtils.seleccionarPalabraAleatoria(DictionaryUtils.cargarDiccionario(), longPal);
        int intentosMax = 1;
        ArrayList<String> palabras = new ArrayList<>();


        do {

            System.out.print("Da una palabra de " + longPal + " letras: ");
            String palabra = sc.nextLine().trim().toLowerCase();

            ArrayList<String> diccionario = DictionaryUtils.cargarDiccionario();

            while (WordleUtils.validarLongitud(palabra,longPal) || DictionaryUtils.esPalabraValida(palabra,DictionaryUtils.cargarDiccionario()) || WordleUtils.esPalabraRepetida(palabra,palabras)) {
                if (WordleUtils.validarLongitud(palabra,longPal)) {
                    System.out.print("Longitud no válida, prueba otra: ");
                    palabra = sc.nextLine().trim().toLowerCase();
                }

                if (DictionaryUtils.esPalabraValida(palabra,DictionaryUtils.cargarDiccionario())) {
                    System.out.print("Palabra no válida, prueba otra: ");
                    palabra = sc.nextLine().trim().toLowerCase();
                }

                if (WordleUtils.esPalabraRepetida(palabra,palabras)) {
                    System.out.print("Palabra ya puesta, prueba otra: ");
                    palabra = sc.nextLine().trim().toLowerCase();
                }
            }

            palabras.add(palabra);

            System.out.println("Intento " + intentosMax + " de " + 6 + ":");
            ConsoleUtils.dibujarFila(palabra, palaraSecreta);
            ConsoleUtils.dibujarTeclado(palabras,palaraSecreta);

            if (WordleUtils.esGanador(palaraSecreta,palabra)) {
                System.out.println("HAS GANADO!!!");
                ConsoleUtils.dibujarWon();
                break;
            }

            intentosMax++;
        } while (intentosMax <= 6);

        if (intentosMax == 7) {
            System.out.println("Se han acabado tus intentos, HAS PERDIDO");
            System.out.println("La palabra era: " + palaraSecreta);
        }

    }
}
