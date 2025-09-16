/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ciber
 */

/* ---------------------------------------------------------------
 *  ÁRBOL BINARIO DE BÚSQUEDA (BST)
 *  - Métodos clave: insertar, buscar, eliminar.
 *  - Recorridos: preorden, inorden, postorden.
 *  Nota: este arbol binario de busqueda NO permite ids duplicados por simplicidad;
 *        si llega un id repetido, se actualiza el nombre.
 * --------------------------------------------------------------- */
public class ArbolBinario {
    Nodo raiz;

    public ArbolBinario() {
        raiz = null;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    /* -----------------------------------------------
     * INSERTAR (iterativo)
     *  Si el id ya existe, solo actualizamos el nombre.
     * ----------------------------------------------- */
    public void insertar(int id, String nombre) {
        Nodo nuevo = new Nodo(id, nombre);
        if (raiz == null) { raiz = nuevo; return; }

        Nodo actual = raiz;
        Nodo padre  = null;

        while (actual != null) {
            padre = actual;
            if (id == actual.dato) {        // id duplicado → actualiza nombre
                actual.nombre = nombre;
                return;
            } else if (id < actual.dato) {
                actual = actual.hijoizquierdo;
            } else {
                actual = actual.hijoderecho;
            }
        }
        if (id < padre.dato) padre.hijoizquierdo = nuevo;
        else                  padre.hijoderecho   = nuevo;
    }

    /* -----------------------------------------------
     * BUSCAR
     *  Devuelve el nodo si lo encuentra; si no, null.
     * ----------------------------------------------- */
    public Nodo buscar(int id) {
        Nodo actual = raiz;
        while (actual != null) {
            if (id == actual.dato) return actual;
            actual = (id < actual.dato) ? actual.hijoizquierdo : actual.hijoderecho;
        }
        return null;
    }

    /* -----------------------------------------------
     * BUSCAR con contador de comparaciones (didáctico)
     *  Devuelve arreglo [encontrado(1/0), comparaciones]
     * ----------------------------------------------- */
    public int[] buscarConContador(int id) {
        int comps = 0;
        Nodo actual = raiz;
        while (actual != null) {
            comps++;
            if (id == actual.dato) return new int[]{1, comps};
            actual = (id < actual.dato) ? actual.hijoizquierdo : actual.hijoderecho;
        }
        return new int[]{0, comps};
    }

    /* -----------------------------------------------
     * ELIMINAR
     *  Casos:
     *   1) Nodo hoja → se elimina directo.
     *   2) Un hijo  → se “salta” el nodo.
     *   3) Dos hijos → se reemplaza por su sucesor inorden.
     * ----------------------------------------------- */
    public boolean eliminar(int id) {
        Nodo actual = raiz;
        Nodo padre  = null;
        boolean esHijoIzq = false;

        // buscar el nodo a eliminar
        while (actual != null && actual.dato != id) {
            padre = actual;
            if (id < actual.dato) { esHijoIzq = true; actual = actual.hijoizquierdo; }
            else                   { esHijoIzq = false; actual = actual.hijoderecho; }
        }
        if (actual == null) return false; // no existe

        // Caso 1: sin hijos (hoja)
        if (actual.hijoizquierdo == null && actual.hijoderecho == null) {
            if (actual == raiz) raiz = null;
            else if (esHijoIzq) padre.hijoizquierdo = null;
            else                padre.hijoderecho   = null;
        }
        // Caso 2: un solo hijo (derecho)
        else if (actual.hijoizquierdo == null) {
            if (actual == raiz) raiz = actual.hijoderecho;
            else if (esHijoIzq) padre.hijoizquierdo = actual.hijoderecho;
            else                padre.hijoderecho   = actual.hijoderecho;
        }
        // Caso 2: un solo hijo (izquierdo)
        else if (actual.hijoderecho == null) {
            if (actual == raiz) raiz = actual.hijoizquierdo;
            else if (esHijoIzq) padre.hijoizquierdo = actual.hijoizquierdo;
            else                padre.hijoderecho   = actual.hijoizquierdo;
        }
        // Caso 3: dos hijos → usar sucesor inorden
        else {
            Nodo sucesor = obtenerSucesor(actual);
            if (actual == raiz) raiz = sucesor;
            else if (esHijoIzq) padre.hijoizquierdo = sucesor;
            else                padre.hijoderecho   = sucesor;
            // conectar lado izquierdo del “actual” al sucesor
            sucesor.hijoizquierdo = actual.hijoizquierdo;
        }
        return true;
    }

    // sucesor inorden = mínimo del subárbol derecho
    private Nodo obtenerSucesor(Nodo nodo) {
        Nodo padreSucesor = nodo;
        Nodo sucesor      = nodo;
        Nodo actual       = nodo.hijoderecho;

        while (actual != null) {
            padreSucesor = sucesor;
            sucesor = actual;
            actual = actual.hijoizquierdo;
        }
        // si el sucesor no es el hijo derecho directo,
        // “re-enlazamos” el mínimo (sucesor) con el subárbol derecho
        if (sucesor != nodo.hijoderecho) {
            padreSucesor.hijoizquierdo = sucesor.hijoderecho;
            sucesor.hijoderecho = nodo.hijoderecho;
        }
        return sucesor;
    }

    /* ---------------- RECORRIDOS ------------------- */
    public String preorden()  { StringBuilder sb = new StringBuilder(); preorden(raiz, sb);  return sb.toString(); }
    public String inorden()   { StringBuilder sb = new StringBuilder(); inorden(raiz, sb);   return sb.toString(); }
    public String postorden() { StringBuilder sb = new StringBuilder(); postorden(raiz, sb); return sb.toString(); }

    private void preorden(Nodo r, StringBuilder sb) {
        if (r != null) {
            sb.append(r).append("\n");
            preorden(r.hijoizquierdo, sb);
            preorden(r.hijoderecho, sb);
        }
    }
    private void inorden(Nodo r, StringBuilder sb) {
        if (r != null) {
            inorden(r.hijoizquierdo, sb);
            sb.append(r).append("\n");
            inorden(r.hijoderecho, sb);
        }
    }
    private void postorden(Nodo r, StringBuilder sb) {
        if (r != null) {
            postorden(r.hijoizquierdo, sb);
            postorden(r.hijoderecho, sb);
            sb.append(r).append("\n");
        }
    }
}
    
