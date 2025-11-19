# Búsqueda Secuencial en Java - Documentación Completa

## Índice
1. [Descripción General](#descripción-general)
2. [Estructura del Proyecto](#estructura-del-proyecto)
3. [Explicación Línea por Línea](#explicación-línea-por-línea)
4. [Ejemplo de Salida](#ejemplo-de-salida)

---

## Descripción General

Este programa implementa el algoritmo de **búsqueda secuencial** (también conocido como búsqueda lineal) en Java. La búsqueda secuencial es un algoritmo simple que recorre un arreglo elemento por elemento desde el inicio hasta encontrar el elemento buscado o llegar al final del arreglo.

**Características:**
- Muestra cada paso del proceso de búsqueda
- Busca elementos en un arreglo de enteros
- Retorna el índice del elemento si se encuentra, o -1 si no existe
- Incluye ejemplos prácticos con diferentes casos

**Complejidad:**
- **Tiempo:** O(n) - En el peor caso, debe revisar todos los elementos
- **Espacio:** O(1) - No requiere espacio adicional

---

## Estructura del Proyecto

```
BusquedaSecuencial/
├── src/
│   └── main/
│       └── java/
│           └── main/
│               └── BusquedaSecuencial.java
├── target/
│   └── classes/
│       └── main/
│           └── BusquedaSecuencial.class
├── pom.xml
└── README.md
```

---

## Explicación Línea por Línea

### **Línea 1: Declaración del Paquete**
```java
package main;
```
**¿Qué hace?** Declara que esta clase pertenece al paquete `main`. Los paquetes en Java organizan las clases en grupos lógicos y ayudan a evitar conflictos de nombres.

---

### **Líneas 3-6: Comentario de Documentación**
```java
/**
 *
 * @author porfi
 */
```
**¿Qué hace?** Es un comentario de documentación JavaDoc. Aunque está vacío, normalmente se usa para describir la clase. El `@author` indica el autor del código.

---

### **Línea 8: Declaración de la Clase**
```java
public class BusquedaSecuencial {
```
**¿Qué hace?** 
- `public`: La clase es accesible desde cualquier otro paquete
- `class`: Define una clase en Java
- `BusquedaSecuencial`: Nombre de la clase (debe coincidir con el nombre del archivo)

---

### **Línea 9: Método Principal de Búsqueda**
```java
public static int busquedaSecuencial(int[] arreglo, int elemento, boolean mostrarPasos) {
```
**¿Qué hace?** Declara el método principal de búsqueda secuencial.

**Parámetros:**
- `int[] arreglo`: El arreglo donde se buscará el elemento
- `int elemento`: El valor que se desea encontrar
- `boolean mostrarPasos`: Si es `true`, muestra cada paso del proceso; si es `false`, solo retorna el resultado

**Retorno:**
- `int`: El índice del elemento si se encuentra, o `-1` si no existe

**Modificadores:**
- `public`: El método puede ser llamado desde cualquier clase
- `static`: El método pertenece a la clase, no a una instancia (se llama sin crear un objeto)

---

### **Líneas 10-13: Mensaje Inicial (si mostrarPasos es true)**
```java
if (mostrarPasos) {
    System.out.println("\nBuscando el elemento: " + elemento);
    System.out.println("Iniciando búsqueda secuencial...\n");
}
```
**¿Qué hace?** 
- **Línea 10:** Verifica si se deben mostrar los pasos del proceso
- **Línea 11:** Imprime un salto de línea (`\n`) y el elemento que se está buscando
- **Línea 12:** Imprime un mensaje indicando que inicia la búsqueda, seguido de dos saltos de línea (`\n\n`)

**Ejemplo de salida:**
```
Buscando el elemento: 23
Iniciando búsqueda secuencial...
```

---

### **Línea 15: Ciclo For Principal**
```java
for (int i = 0; i < arreglo.length; i++) {
```
**¿Qué hace?** Inicia un ciclo que recorre todo el arreglo desde el índice 0 hasta el último elemento.

**Desglose:**
- `int i = 0`: Inicializa la variable contador `i` en 0 (primer índice del arreglo)
- `i < arreglo.length`: Condición que se evalúa antes de cada iteración. `arreglo.length` es el tamaño del arreglo
- `i++`: Incrementa `i` en 1 después de cada iteración

**Ejemplo:** Si el arreglo tiene 10 elementos (índices 0-9), el ciclo se ejecutará 10 veces.

---

### **Líneas 16-21: Mostrar Información del Paso Actual**
```java
if (mostrarPasos) {
    System.out.println("Paso " + (i + 1) + ":");
    System.out.println("  - Revisando indice [" + i + "]");
    System.out.println("  - Valor en posicion [" + i + "]: " + arreglo[i]);
    System.out.print("  - Comparacion: " + arreglo[i] + " -- " + elemento + "? ");
}
```
**¿Qué hace?** Si `mostrarPasos` es `true`, imprime información detallada sobre el paso actual.

**Línea por línea:**
- **Línea 17:** Muestra el número del paso (i+1 porque los índices empiezan en 0, pero los pasos se cuentan desde 1)
- **Línea 18:** Indica qué índice del arreglo se está revisando
- **Línea 19:** Muestra el valor almacenado en esa posición del arreglo (`arreglo[i]`)
- **Línea 20:** Muestra la comparación que se va a realizar. Usa `print` en lugar de `println` para que el resultado aparezca en la misma línea

**Ejemplo de salida:**
```
Paso 1:
  - Revisando indice [0]
  - Valor en posicion [0]: 5
  - Comparacion: 5 -- 23? 
```

---

### **Líneas 23-28: Comparación y Elemento Encontrado**
```java
if (arreglo[i] == elemento) {
    if (mostrarPasos) {
        System.out.println("Coincidencia encontrada.");
        System.out.println("Elemento encontrado en el indice: " + i);
    }
    return i; // Elemento encontrado, retorna el índice
}
```
**¿Qué hace?** Compara el elemento actual del arreglo con el elemento buscado.

**Línea por línea:**
- **Línea 23:** `arreglo[i] == elemento` compara si el valor en la posición `i` es igual al elemento buscado
- **Línea 24-26:** Si `mostrarPasos` es `true`, imprime mensajes indicando que se encontró el elemento
- **Línea 28:** `return i` termina la función inmediatamente y retorna el índice donde se encontró el elemento

**Importante:** El `return` hace que el método termine aquí, no continúa buscando en el resto del arreglo.

---

### **Líneas 29-33: Elemento No Coincide**
```java
} else {
    if (mostrarPasos) {
        System.out.println("No. Continuando busqueda...");
    }
}
```
**¿Qué hace?** Si el elemento actual no coincide con el buscado, continúa con el siguiente elemento.

**Línea por línea:**
- **Línea 29:** `else` se ejecuta cuando la condición del `if` (línea 23) es falsa
- **Línea 30-32:** Si `mostrarPasos` es `true`, imprime un mensaje indicando que no hay coincidencia y que continúa la búsqueda

**Ejemplo de salida:**
```
No. Continuando busqueda...
```

---

### **Líneas 36-39: Elemento No Encontrado**
```java
if (mostrarPasos) {
    System.out.println("\nElemento no encontrado en el arreglo.");
}
return -1; // Elemento no encontrado
```
**¿Qué hace?** Se ejecuta solo si el ciclo `for` terminó sin encontrar el elemento (es decir, se revisaron todos los elementos).

**Línea por línea:**
- **Línea 36-38:** Si `mostrarPasos` es `true`, imprime un mensaje indicando que el elemento no se encontró
- **Línea 39:** Retorna `-1`, que es una convención en programación para indicar "no encontrado" o "error"

**¿Por qué -1?** Porque los índices válidos de un arreglo son 0, 1, 2, 3... (números positivos). El -1 nunca puede ser un índice válido, por lo que es perfecto para indicar "no encontrado".

---

### **Líneas 42-45: Método Sobrecargado**
```java
// Método sobrecargado sin mostrar pasos (para compatibilidad)
public static int busquedaSecuencial(int[] arreglo, int elemento) {
    return busquedaSecuencial(arreglo, elemento, false);
}
```
**¿Qué hace?** Es una versión simplificada del método que no requiere el parámetro `mostrarPasos`.

**Conceptos:**
- **Sobrecarga de métodos:** En Java puedes tener múltiples métodos con el mismo nombre pero diferentes parámetros
- **Línea 44:** Llama al método completo pasando `false` como tercer parámetro, lo que significa que no mostrará los pasos

**Ventaja:** Permite usar el método de forma simple: `busquedaSecuencial(arreglo, 5)` sin tener que especificar `false` cada vez.

---

### **Línea 47: Método Main**
```java
public static void main(String[] args) {
```
**¿Qué hace?** Es el punto de entrada del programa. Java siempre busca este método para comenzar la ejecución.

**Parámetros:**
- `String[] args`: Argumentos que se pueden pasar al programa desde la línea de comandos (no se usan en este ejemplo)

**Modificadores:**
- `public`: Debe ser accesible desde fuera
- `static`: Pertenece a la clase, no requiere crear un objeto
- `void`: No retorna ningún valor

---

### **Líneas 48-49: Declaración del Arreglo de Ejemplo**
```java
// Arreglo de ejemplo
int[] numeros = {5, 12, 8, 23, 45, 7, 19, 3, 31, 15};
```
**¿Qué hace?** Crea e inicializa un arreglo de enteros con 10 valores.

**Desglose:**
- `int[]`: Declara un arreglo de enteros
- `numeros`: Nombre de la variable
- `{5, 12, 8, ...}`: Inicializa el arreglo con estos valores en orden

**Estructura del arreglo:**
```
Índice:  0   1   2   3   4   5   6   7   8   9
Valor:   5  12   8  23  45   7  19   3  31  15
```

---

### **Líneas 51-57: Mostrar el Arreglo**
```java
System.out.println("--- BUSQUEDA SECUENCIAL - DEMOSTRACION PASO A PASO ---");
System.out.print("Arreglo: ");
for (int i = 0; i < numeros.length; i++) {
    System.out.print("[" + i + "]=" + numeros[i] + "  ");
}
System.out.println("\n");
System.out.println("--------------------------------------------------------");
```
**¿Qué hace?** Muestra el título y el arreglo completo con sus índices.

**Línea por línea:**
- **Línea 51:** Imprime el título del programa
- **Línea 52:** Imprime "Arreglo: " sin salto de línea (`print` en lugar de `println`)
- **Líneas 53-55:** Ciclo que recorre el arreglo e imprime cada elemento con su índice
  - `[0]=5  [1]=12  [2]=8  ...`
- **Línea 56:** Imprime dos saltos de línea para separar visualmente
- **Línea 57:** Imprime una línea separadora

**Ejemplo de salida:**
```
--- BUSQUEDA SECUENCIAL - DEMOSTRACION PASO A PASO ---
Arreglo: [0]=5  [1]=12  [2]=8  [3]=23  [4]=45  [5]=7  [6]=19  [7]=3  [8]=31  [9]=15  

--------------------------------------------------------
```

---

### **Líneas 59-63: Ejemplo 1 - Buscar Elemento que Existe**
```java
// Caso 1: Buscar un elemento que existe (mostrando pasos)
int elemento1 = 23;
System.out.println("\n>>> EJEMPLO 1: Buscando elemento que EXISTE <<<");
busquedaSecuencial(numeros, elemento1, true);
System.out.println("\n--------------------------------------------------------");
```
**¿Qué hace?** Ejecuta la primera búsqueda de demostración.

**Línea por línea:**
- **Línea 60:** Declara una variable `elemento1` con el valor 23 (que existe en el arreglo en el índice 3)
- **Línea 61:** Imprime un encabezado para el ejemplo 1
- **Línea 62:** Llama al método de búsqueda pasando:
  - `numeros`: El arreglo donde buscar
  - `elemento1`: El valor 23 a buscar
  - `true`: Mostrar todos los pasos del proceso
- **Línea 63:** Imprime una línea separadora

**Resultado esperado:** Encontrará el 23 en el índice 3 después de 4 pasos (revisando índices 0, 1, 2, 3).

---

### **Líneas 65-69: Ejemplo 2 - Buscar Elemento que NO Existe**
```java
// Caso 2: Buscar un elemento que no existe (mostrando pasos)
int elemento2 = 99;
System.out.println("\n>>> EJEMPLO 2: Buscando elemento que NO EXISTE <<<");
busquedaSecuencial(numeros, elemento2, true);
System.out.println("\n--------------------------------------------------------");
```
**¿Qué hace?** Ejecuta la segunda búsqueda de demostración con un elemento que no está en el arreglo.

**Línea por línea:**
- **Línea 66:** Declara `elemento2` con el valor 99 (que NO existe en el arreglo)
- **Línea 67:** Imprime el encabezado para el ejemplo 2
- **Línea 68:** Llama al método de búsqueda con `true` para mostrar pasos
- **Línea 69:** Imprime separador

**Resultado esperado:** Revisará todos los 10 elementos del arreglo y retornará -1 (no encontrado).

---

### **Líneas 71-75: Ejemplo 3 - Buscar Otro Elemento que Existe**
```java
// Caso 3: Buscar otro elemento que existe (mostrando pasos)
int elemento3 = 7;
System.out.println("\n>>> EJEMPLO 3: Buscando otro elemento que EXISTE <<<");
busquedaSecuencial(numeros, elemento3, true);
System.out.println("\n--------------------------------------------------------");
```
**¿Qué hace?** Ejecuta la tercera búsqueda de demostración.

**Línea por línea:**
- **Línea 72:** Declara `elemento3` con el valor 7 (que existe en el índice 5)
- **Línea 73:** Imprime el encabezado para el ejemplo 3
- **Línea 74:** Llama al método de búsqueda
- **Línea 75:** Imprime separador

**Resultado esperado:** Encontrará el 7 en el índice 5 después de 6 pasos.


## Ejemplo de Salida

```
--- BUSQUEDA SECUENCIAL - DEMOSTRACION PASO A PASO ---
Arreglo: [0]=5  [1]=12  [2]=8  [3]=23  [4]=45  [5]=7  [6]=19  [7]=3  [8]=31  [9]=15  

--------------------------------------------------------

>>> EJEMPLO 1: Buscando elemento que EXISTE <<<

Buscando el elemento: 23
Iniciando búsqueda secuencial...

Paso 1:
  - Revisando indice [0]
  - Valor en posicion [0]: 5
  - Comparacion: 5 -- 23? No. Continuando busqueda...
Paso 2:
  - Revisando indice [1]
  - Valor en posicion [1]: 12
  - Comparacion: 12 -- 23? No. Continuando busqueda...
Paso 3:
  - Revisando indice [2]
  - Valor en posicion [2]: 8
  - Comparacion: 8 -- 23? No. Continuando busqueda...
Paso 4:
  - Revisando indice [3]
  - Valor en posicion [3]: 23
  - Comparacion: 23 -- 23? Coincidencia encontrada.
Elemento encontrado en el indice: 3

--------------------------------------------------------

>>> EJEMPLO 2: Buscando elemento que NO EXISTE <<<

Buscando el elemento: 99
Iniciando búsqueda secuencial...

Paso 1:
  - Revisando indice [0]
  - Valor en posicion [0]: 5
  - Comparacion: 5 -- 99? No. Continuando busqueda...
... (continúa hasta el paso 10) ...
Paso 10:
  - Revisando indice [9]
  - Valor en posicion [9]: 15
  - Comparacion: 15 -- 99? No. Continuando busqueda...

Elemento no encontrado en el arreglo.

--------------------------------------------------------
```

---

## Conceptos Clave

### **¿Qué es la Búsqueda Secuencial?**
Es el algoritmo de búsqueda más simple. Recorre el arreglo desde el inicio comparando cada elemento hasta encontrar el buscado o llegar al final.

### **Ventajas:**
- Simple de entender e implementar
- Funciona con arreglos desordenados
- No requiere preparación previa del arreglo

### **Desventajas:**
- Lento para arreglos grandes (O(n))
- Debe revisar todos los elementos en el peor caso

### **¿Cuándo Usarla?**
- Arreglos pequeños
- Arreglos que no están ordenados
- Cuando solo necesitas buscar una vez
- Para fines educativos

### **Alternativa:**
- **Búsqueda Binaria:** O(log n) pero requiere arreglo ordenado

---

## Notas Adicionales

- El método retorna `-1` cuando no encuentra el elemento (convención estándar)
- El método termina inmediatamente cuando encuentra el elemento (no busca duplicados)
- Si hay elementos duplicados, solo retorna el índice del primero encontrado
- La complejidad temporal es O(n) donde n es el tamaño del arreglo

---

## Autor

**Josué Porfirio Salazar López**

---