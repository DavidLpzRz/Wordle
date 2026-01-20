package com.david.test.Proyecto_3;


import java.io.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Random;

public class DictionaryUtils {

    /**
     * Esta funcion carga todas las palabras que existen en el diccionario
     *
     * y devuelve un array con todas las palabras
     *
     * @return
     */
    public static ArrayList<String> cargarDiccionario() {
        File file = new File("C:\\Users\\david\\IdeaProjects\\Proyect_0.1\\src\\com\\david\\test\\Proyecto_3\\0_palabras_todas_no_conjugaciones.txt");
        ArrayList<String> diccionario = new ArrayList<>();

        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.toLowerCase().trim();
                diccionario.add(linea);
            }
        }  catch (IOException e) {
            throw new RuntimeException(e);
        }

        return diccionario;
    }

    /**
     * Esta funcion selecciona una palabra aleatoria de todo el diccionario que se a cargado anterior mente
     *
     * y devuelve la palabra seleccionada
     *
     * @param diccionario
     * @param longPal
     * @return
     */
    public static String seleccionarPalabraAleatoria(ArrayList<String> diccionario, int longPal) {
        Random rm = new Random();
        String palabraSecreta = "";

        while (palabraSecreta.length() != longPal) {
            int palabraRan = rm.nextInt(1,diccionario.size());

            palabraSecreta = diccionario.get(palabraRan);
        }

        return palabraSecreta;
    }

    /**
     * Esta funcion detecta si la palabra que a puesto el usuario esta dentro de todas las palabras del diccionario
     *
     * y devuelve la false si la palabra esta dentro
     *
     * @param palabra
     * @param diccionario
     * @return
     */
    public static boolean esPalabraValida(String palabra, ArrayList<String> diccionario) {
        boolean exist = true;
        if (diccionario.contains(palabra)) {
            exist = false;
        }

        return exist;
    }

}
