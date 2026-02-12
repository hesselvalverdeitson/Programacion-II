/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package mx.edu.itson.PracticaPOOpiedrapapeltijera;

/**
 *
 * @author hesse
 */
public enum Opcion {
    
    PIEDRA,
    PAPEL,
    TIJERA;
    
    // Evaluar la opcion actual vs otra y determinar si gana 
    public boolean ganaA(Opcion otra) {
        return true;
    }
    
}
