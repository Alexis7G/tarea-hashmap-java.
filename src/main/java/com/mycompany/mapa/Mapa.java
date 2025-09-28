/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mapa;
import java.util.HashMap;

/**
 *
 * @author Usuario
 */
public class Mapa {

public static void main(String[] args) {
        HashMap<String, Object> informacionPersonal = new HashMap<>();
          informacionPersonal.put("nombre", "Alexis Gualan");
            informacionPersonal.put("edad", 25);
              informacionPersonal.put("ciudad", "Quito");

        informacionPersonal.put("ciudad", "Guayaquil");
         informacionPersonal.put("profesion", "Estudiante");

        if (!informacionPersonal.containsKey("telefono")) {
               informacionPersonal.putIfAbsent("telefono", "0959962077");
        }

        informacionPersonal.remove("edad");

        System.out.println("Contenido final del HashMap:");
        System.out.println(informacionPersonal);
    }
} 
