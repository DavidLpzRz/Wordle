package com.david.test.Proyecto_3;

import java.util.ArrayList;

public class WordleUtils {

    /**
     * Esta funcion combrueba si la palabra que da el usuario tiene la misma longitud que la palabra que tiene que adivinar
     *
     * si es diferente devuelve true
     *
     * @param palabra
     * @param longitudEsperada
     * @return
     */
    public static boolean validarLongitud(String palabra, int longitudEsperada) {
        boolean longi = true;

        if (palabra.length() == longitudEsperada) {
            longi = false;
        }

        return longi;
    }

    /**
     * Esta funcion comprueba si la palabra que se ha puesto ya se habia puesto antes en el juego
     *
     * Devuleve false si no se a usado ya
     *
     * @param palabra
     * @param intentos
     * @return
     */

    public static boolean esPalabraRepetida(String palabra, ArrayList<String> intentos) {
        boolean rep = false;

        if (intentos.contains(palabra)) {
            rep = true;
        }

        return rep;
    }

    /**
     * Esta funcion detecta si la palabra probada es la misma que la palabra secreta
     *
     * devuelve true si la palabra es la misma
     *
     * @param palabraSecreta
     * @param intento
     * @return
     */
    public static boolean esGanador(String palabraSecreta, String intento) {
        boolean gana = false;
        if (palabraSecreta.equals(intento)) {
            gana = true;
        }

        return gana;
    }


}
