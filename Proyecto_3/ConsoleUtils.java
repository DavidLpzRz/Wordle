package com.david.test.Proyecto_3;

import com.sun.source.tree.UsesTree;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ConsoleUtils {

    /**
     * Esta funcion dibuja la caja donde esta la palabra que has probado con las letras de amarillo si estan
     * en la palabra y de verde si estan en la posicion correcta.
     *
     * y devulve esa palabra pintada en la terminal
     *
     * @param intento
     * @param palabraSecreta
     */

    public static void dibujarFila(String intento, String palabraSecreta) {
        final String verde = "\033[42m";
        final String amarillo = "\033[43m";
        final String rest = " \033[0m";

        //Arriba
        System.out.print("╔");
        for (int i = 0; i < intento.length()-1; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("═");
            }
            System.out.print("╦");
        }
        System.out.print("════");
        System.out.println("╗");


        ArrayList<ArrayList<String>> palabraNew = new ArrayList<>();
        for (int i = 0; i < intento.length(); i++) {
            palabraNew.add(new ArrayList<>());
            Collections.addAll(palabraNew.get(i), rest, String.valueOf(intento.charAt(i)), rest);
        }

        ArrayList<String> palabraSep = new ArrayList<>();
        for (int i = 0; i < palabraSecreta.length(); i++) {
            palabraSep.add(String.valueOf(palabraSecreta.charAt(i)));
        }

        //convert amarillo
        ArrayList<Character> letrasRep = new ArrayList<>();
        for (int i = 0; i < intento.length(); i++) {
            char letra = intento.charAt(i);

            if (palabraSecreta.contains(String.valueOf(letra))) {  //&& letra != palabraSecreta.charAt(i)
                if (!letrasRep.contains(letra)) {
                    palabraNew.get(i).set(0, amarillo);
                } else {
                    for (int j = 0; j < palabraNew.size(); j++) {
                        for (int k = 2; k < palabraSecreta.length(); k++) {
                            if (Collections.frequency(palabraSep, String.valueOf(letra)) == k) {
                                palabraNew.get(i).set(0, amarillo);
                            }
                        }
                    }
                }
            }

            letrasRep.add(letra);
        }

        //convert verde
        for (int i = 0; i < intento.length(); i++) {
            if (intento.charAt(i) == palabraSecreta.charAt(i)) {
                palabraNew.get(i).set(0, verde);
            }
        }

        //Medio
        System.out.print("║");
        for (int i = 0; i < palabraNew.size(); i++) {
            if (palabraNew.get(i).get(0).equals(verde) || palabraNew.get(i).get(0).equals(amarillo)) {
                System.out.print(" ");
                String let = String.join("", palabraNew.get(i));
                System.out.print(let);
                System.out.print(" ║");
            } else {
                String let = String.join("", palabraNew.get(i));
                System.out.print(let);
                System.out.print(" ║");
            }
        }


        //Abajodu
        System.out.println();
        System.out.print("╚");
        for (int i = 0; i < intento.length()-1; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("═");
            }
            System.out.print("╩");
        }
        System.out.print("════");
        System.out.println("╝ ");
    }

    /**
     * Esta funcion dibuja el teclado apareciendo todas las letras del teclado en gris si se a utilizado pero no esta en la palabra,
     * en amarillo si se a puesto y esta en la palabra pero no en la posicion y en verde si esta en la posicion correcta.
     *
     * devuelve el teclado pintado en la terminal
     *
     * @param intentos
     * @param palabraSecreta
     */

    public static void dibujarTeclado(ArrayList<String> intentos, String palabraSecreta) {
        final String verde = "\033[42m";
        final String gris = "\033[47m";
        final String amarillo = "\033[43m";
        final String rest = " \033[0m";

        ArrayList<ArrayList<String>> letras = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList("","q", rest)),
                new ArrayList<>(Arrays.asList("","w", rest)),
                new ArrayList<>(Arrays.asList("","e", rest)),
                new ArrayList<>(Arrays.asList("","r", rest)),
                new ArrayList<>(Arrays.asList("","t", rest)),
                new ArrayList<>(Arrays.asList("","y", rest)),
                new ArrayList<>(Arrays.asList("","u", rest)),
                new ArrayList<>(Arrays.asList("","i", rest)),
                new ArrayList<>(Arrays.asList("","o", rest)),
                new ArrayList<>(Arrays.asList("","p", rest)),
                new ArrayList<>(Arrays.asList("","a", rest)),
                new ArrayList<>(Arrays.asList("","s", rest)),
                new ArrayList<>(Arrays.asList("","d", rest)),
                new ArrayList<>(Arrays.asList("","f", rest)),
                new ArrayList<>(Arrays.asList("","g", rest)),
                new ArrayList<>(Arrays.asList("","h", rest)),
                new ArrayList<>(Arrays.asList("","j", rest)),
                new ArrayList<>(Arrays.asList("","k", rest)),
                new ArrayList<>(Arrays.asList("","l", rest)),
                new ArrayList<>(Arrays.asList("","ñ", rest)),
                new ArrayList<>(Arrays.asList("","z", rest)),
                new ArrayList<>(Arrays.asList("","x", rest)),
                new ArrayList<>(Arrays.asList("","c", rest)),
                new ArrayList<>(Arrays.asList("","v", rest)),
                new ArrayList<>(Arrays.asList("","b", rest)),
                new ArrayList<>(Arrays.asList("","n", rest)),
                new ArrayList<>(Arrays.asList("","m", rest))
        ));

        //convert gris
        for (int i = 0; i < intentos.size(); i++) {
            for (int j = 0; j < intentos.get(i).length(); j++) {
                char letra = intentos.get(i).charAt(j);

                for (int k = 0; k < letras.size(); k++) {
                    if (letras.get(k).get(1).equals(String.valueOf(letra))) {
                        letras.get(k).set(0, gris);
                    }
                }
            }
        }

        //convert amarillo
        for (int i = 0; i < intentos.size(); i++) {
            for (int j = 0; j < intentos.get(i).length(); j++) {
                char letra = intentos.get(i).charAt(j);

                for (int k = 0; k < letras.size(); k++) {
                    if (letras.get(k).get(1).equals(String.valueOf(letra))) {
                        if (palabraSecreta.contains(String.valueOf(letra))) {
                            letras.get(k).set(0, amarillo);
                        }
                    }
                }
            }
        }

        //convert verde
        for (int i = 0; i < intentos.size(); i++) {
            for (int j = 0; j < intentos.get(i).length(); j++) {
                char letra = intentos.get(i).charAt(j);

                for (int k = 0; k < letras.size(); k++) {
                    if (letras.get(k).get(1).equals(String.valueOf(letra))) {

                        if (palabraSecreta.charAt(j) == letra) {
                            letras.get(k).set(0, verde);
                        }
                    }
                }
            }
        }

        System.out.println("*".repeat(51));
        System.out.print("* ");
        for (int i = 0; i < 10; i++) {
            String let = String.join("", letras.get(i));
            System.out.print(let);
            System.out.print(" * ");
        }
        System.out.println();
        System.out.print("* ");
        for (int i = 10; i < 20; i++) {
            String let = String.join("", letras.get(i));
            System.out.print(let);
            System.out.print(" * ");
        }
        System.out.println();
        System.out.print("* ");
        for (int i = 20; i < 27; i++) {
            String let = String.join("", letras.get(i));
            System.out.print(let);
            System.out.print(" * ");
        }
        System.out.println("             *");
        System.out.println("*".repeat(51));

    }

    /**
     * Esta funcion dibuja un ASCCI en la trerminal al iniciar el juego
     */

    public static void dibujarWordle() {
        File file = new File("C:\\Users\\david\\IdeaProjects\\Proyect_0.1\\src\\com\\david\\test\\Proyecto_3\\wordle3.txt");

        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        }  catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Dibuja un ASCCI si gana el juego
     */

    public static void dibujarWon() {
        File file = new File("C:\\Users\\david\\IdeaProjects\\Proyect_0.1\\src\\com\\david\\test\\Proyecto_3\\ganado.txt");

        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        }  catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
