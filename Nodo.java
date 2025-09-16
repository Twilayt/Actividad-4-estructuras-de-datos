/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ciber
 */


/* -----------------------------------------------------------
 *  NODO DE ÁRBOL BINARIO DE BÚSQUEDA (BST)
 *  - Guarda: id (entero) y nombre (empleado).
 *  - En un arbol binario de busqueda: todo nodo a la izquierda tiene id menor
 *               todo nodo a la derecha tiene id mayor o igual
 * ------------------------------------------------------------- */
public class Nodo {
     int dato;                 // id del empleado
    String nombre;            // nombre del empleado
    Nodo hijoizquierdo;
    Nodo hijoderecho;

    public Nodo(int d, String nom) {
        this.dato = d;
        this.nombre = nom;
    }

    @Override
    public String toString() {
        return "ID=" + dato + ", Nombre=" + nombre;
    }
}

    
