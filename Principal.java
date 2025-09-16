/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author ciber
 */

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.Random;
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ArbolBinario arbol = new ArbolBinario();
        ArrayList<Nodo> listaSecuencial = new ArrayList<>(); // misma info que el árbol

        int opcion;
        do {
            String menu = """
                    GESTIÓN DE EMPLEADOS (Árbol Binario de Búsqueda)

                    1) Insertar empleado (ID, Nombre)
                    2) Eliminar empleado por ID
                    3) Buscar empleado por ID
                    4) Recorridos (preorden / inorden / postorden)
                    5) Demostración: Secuencial vs Árbol (comparaciones)
                    6) Salir

                    Elige una opción:
                    """;
            String in = JOptionPane.showInputDialog(null, menu, "Árboles Binarios", JOptionPane.QUESTION_MESSAGE);
            if (in == null) break;

            try { opcion = Integer.parseInt(in); }
            catch (NumberFormatException e) { mostrar("Opción inválida."); continue; }

            switch (opcion) {
                case 1 -> { // INSERTAR
                    Integer id = pedirEntero("ID del empleado:");
                    if (id == null) break;
                    String nombre = JOptionPane.showInputDialog(null, "Nombre del empleado:", "Insertar", JOptionPane.QUESTION_MESSAGE);
                    if (nombre == null) nombre = "(sin nombre)";

                    // Insertar en el árbol
                    arbol.insertar(id, nombre);

                    // Mantener lista secuencial: si existe, actualiza; si no, agrega
                    boolean actualizado = false;
                    for (Nodo n : listaSecuencial) {
                        if (n.dato == id) { n.nombre = nombre; actualizado = true; break; }
                    }
                    if (!actualizado) listaSecuencial.add(new Nodo(id, nombre));

                    mostrar("Empleado insertado/actualizado.\n\nÁrbol (inorden):\n" + arbol.inorden());
                }
                case 2 -> { // ELIMINAR
                    Integer id = pedirEntero("ID a eliminar:");
                    if (id == null) break;
                    boolean ok = arbol.eliminar(id);
                    if (ok) {
                        // quitar de la lista secuencial
                        listaSecuencial.removeIf(n -> n.dato == id);
                        mostrar("Eliminado correctamente.\n\nÁrbol (inorden):\n" + arbol.inorden());
                    } else {
                        mostrar("No existe un empleado con ese ID.");
                    }
                }
                case 3 -> { // BUSCAR
                    Integer id = pedirEntero("ID a buscar:");
                    if (id == null) break;

                    // Búsqueda en árbol con comparaciones
                    int[] res = arbol.buscarConContador(id);
                    Nodo encontrado = arbol.buscar(id);
                    String msgArbol = (res[0] == 1)
                            ? "Árbol: encontrado (" + encontrado + ") con " + res[1] + " comparaciones."
                            : "Árbol: NO encontrado, comparaciones realizadas: " + res[1];

                    // Búsqueda secuencial con comparaciones
                    int comps = 0;
                    Nodo encSec = null;
                    for (Nodo n : listaSecuencial) {
                        comps++;
                        if (n.dato == id) { encSec = n; break; }
                    }
                    String msgSeq = (encSec != null)
                            ? "Secuencial: encontrado (" + encSec + ") con " + comps + " comparaciones."
                            : "Secuencial: NO encontrado, comparaciones realizadas: " + comps;

                    mostrar(msgArbol + "\n" + msgSeq);
                }
                case 4 -> { // RECORRIDOS
                    if (arbol.estaVacio()) { mostrar("El árbol está vacío."); break; }
                    String cual = """
                            ¿Qué recorrido deseas ver?
                            1) Preorden
                            2) Inorden
                            3) Postorden
                            """;
                    String r = JOptionPane.showInputDialog(null, cual, "Recorridos", JOptionPane.QUESTION_MESSAGE);
                    if (r == null) break;
                    switch (r.trim()) {
                        case "1" -> mostrar("PREORDEN:\n" + arbol.preorden());
                        case "2" -> mostrar("INORDEN:\n" + arbol.inorden());
                        case "3" -> mostrar("POSTORDEN:\n" + arbol.postorden());
                        default -> mostrar("Opción de recorrido inválida.");
                    }
                }
                case 5 -> { // DEMOSTRACIÓN EFICIENCIA
                    demoEficiencia(arbol, listaSecuencial);
                }
                case 6 -> { /* salir */ }
                default -> mostrar("Opción inválida.");
            }
        } while (true);

        mostrar("Aplicación finalizada.");
    }

    /* ---------------- Utils de interfaz ---------------- */
    private static Integer pedirEntero(String msg) {
        String s = JOptionPane.showInputDialog(null, msg, "Entrada", JOptionPane.QUESTION_MESSAGE);
        if (s == null) return null;
        try { return Integer.parseInt(s.trim()); }
        catch (NumberFormatException e) { mostrar("Valor inválido."); return null; }
    }

    private static void mostrar(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    /* ----------------------------------------------------
     * DEMOSTRACIÓN DE EFICIENCIA
     *  - Llena con N empleados aleatorios (IDs) si el árbol está vacío.
     *  - Elige un ID al azar y compara comparaciones de:
     *      • Búsqueda secuencial en ArrayList
     *      • Búsqueda en BST
     * ---------------------------------------------------- */
    private static void demoEficiencia(ArbolBinario arbol, ArrayList<Nodo> lista) {
        final int N = 20; // tamaño pequeño para observar comparaciones
        Random rnd = new Random();

        if (arbol.estaVacio()) {
            for (int i = 0; i < N; i++) {
                int id = rnd.nextInt(500) + 1; // 1..500
                String nombre = "Empleado_" + id;
                arbol.insertar(id, nombre);
                lista.add(new Nodo(id, nombre));
            }
        }

        // Elegimos un id que exista (del medio de la lista) para observar diferencias
        int idObjetivo = lista.get(lista.size() / 2).dato;

        // Secuencial
        int compsSeq = 0;
        for (Nodo n : lista) {
            compsSeq++;
            if (n.dato == idObjetivo) break;
        }

        // Árbol
        int[] res = arbol.buscarConContador(idObjetivo);

        mostrar("Demostración con " + lista.size() + " empleados.\n"
              + "Buscando ID=" + idObjetivo + "\n\n"
              + "Secuencial → comparaciones: " + compsSeq + "\n"
              + "Árbol (BST) → comparaciones: " + res[1] + "\n\n"
              + "Observa que el BST suele requerir menos comparaciones,\n"
              + "especialmente cuando crece el número de elementos.");
    }
}
 