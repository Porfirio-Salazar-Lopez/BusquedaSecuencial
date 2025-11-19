package main;

/**
 *
 * @author porfi
 */

public class BusquedaSecuencial {
    public static int busquedaSecuencial(int[] arreglo, int elemento, boolean mostrarPasos) {
        if (mostrarPasos) {
            System.out.println("\nBuscando el elemento: " + elemento);
            System.out.println("Iniciando búsqueda secuencial...\n");
        }
        
        for (int i = 0; i < arreglo.length; i++) {
            if (mostrarPasos) {
                System.out.println("Paso " + (i + 1) + ":");
                System.out.println("  - Revisando indice [" + i + "]");
                System.out.println("  - Valor en posicion [" + i + "]: " + arreglo[i]);
                System.out.print("  - Comparacion: " + arreglo[i] + " -- " + elemento + "? ");
            }
            
            if (arreglo[i] == elemento) {
                if (mostrarPasos) {
                    System.out.println("Coincidencia encontrada.");
                    System.out.println("Elemento encontrado en el indice: " + i);
                }
                return i; // Elemento encontrado, retorna el índice
            } else {
                if (mostrarPasos) {
                    System.out.println("No. Continuando busqueda...");
                }
            }
        }
        
        if (mostrarPasos) {
            System.out.println("\nElemento no encontrado en el arreglo.");
        }
        return -1; // Elemento no encontrado
    }
    
    // Método sobrecargado sin mostrar pasos (para compatibilidad)
    public static int busquedaSecuencial(int[] arreglo, int elemento) {
        return busquedaSecuencial(arreglo, elemento, false);
    }

    public static void main(String[] args) {
        // Arreglo de ejemplo
        int[] numeros = {5, 12, 8, 23, 45, 7, 19, 3, 31, 15};
        
        System.out.println("--- BUSQUEDA SECUENCIAL - DEMOSTRACION PASO A PASO ---");
        System.out.print("Arreglo: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("[" + i + "]=" + numeros[i] + "  ");
        }
        System.out.println("\n");
        System.out.println("--------------------------------------------------------");
        
        // Caso 1: Buscar un elemento que existe (mostrando pasos)
        int elemento1 = 23;
        System.out.println("\n>>> EJEMPLO 1: Buscando elemento que EXISTE <<<");
        busquedaSecuencial(numeros, elemento1, true);
        System.out.println("\n--------------------------------------------------------");
        
        // Caso 2: Buscar un elemento que no existe (mostrando pasos)
        int elemento2 = 99;
        System.out.println("\n>>> EJEMPLO 2: Buscando elemento que NO EXISTE <<<");
        busquedaSecuencial(numeros, elemento2, true);
        System.out.println("\n--------------------------------------------------------");
        
        // Caso 3: Buscar otro elemento que existe (mostrando pasos)
        int elemento3 = 7;
        System.out.println("\n>>> EJEMPLO 3: Buscando otro elemento que EXISTE <<<");
        busquedaSecuencial(numeros, elemento3, true);
        System.out.println("\n--------------------------------------------------------");
    }
}