/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva3_2_metados;

/**
 *
 * @author osman
 */
public class EVA3_2_METADOS {

    public static void main(String[] args) {
        repetirMensaje("hola", 5);
    }

    public static void repetirMensaje(String mensaje, int repeticion) {
        for (int i = 1; i <= repeticion; i++) {
            System.out.println(mensaje);
        }
    }
}
