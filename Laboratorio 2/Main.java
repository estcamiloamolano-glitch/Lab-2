// Menú principal 
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n Programa de Operaciones Matematicas ");
            System.out.println("1. Operaciones con matrices");
            System.out.println("2. Comparacion de metodos de ordenamiento");
            System.out.println("0. Salir");
            System.out.print("Seleccione una de las opciones: ");
            
            try {
                int opcion = sc.nextInt();
                switch (opcion) {
                    case 1:
                        new MatrizOp().mostrarMenu();
                        break;
                    case 2:
                        new OrdenadorNumeros().mostrarMenu();
                        break;
                    case 0:
                        System.out.println("Programa finalizado");
                        sc.close();
                        return;
                    default:
                        System.out.println("Opcion incorrecta intente nuevamente.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error ingrese un numero valido.");
                sc.next(); 
            }
        }
    }
}

// Punto 3.1 - Operaciones con matrices
class MatrizOp {
    Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {
        while (true) {
            System.out.println("\n Operaciones con matrices ");
            System.out.println("1. Suma de matrices");
            System.out.println("2. Producto de matrices");
            System.out.println("3. Inversa de una matriz");
            System.out.println("4. Producto de matriz por vector");
            System.out.println("0. Volver al menu principal");
            System.out.print("Seleccione una de las opciones: ");
            
            try {
                int opcion = scanner.nextInt();
                switch (opcion) {
                    case 1:
                        sumaMatrices();
                        break;
                    case 2:
                        productoMatrices();
                        break;
                    case 3:
                        inversaMatriz();
                        break;
                    case 4:
                        productoPorVector();
                        break;
                    case 0:
                        System.out.println("Regresando al menu principal");
                        return;
                    default:
                        System.out.println("Opcion incorrecta intente nuevamente");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error ingrese un numero valido.");
                scanner.next(); 
            }
        }
    }

    public double[][] leerMatriz(int filas, int columnas) {
        double[][] matriz = new double[filas][columnas];
        System.out.printf("Ingrese los elementos de la matriz (%dx%d):\n", filas, columnas);
        try {
            for (int i = 0; i < filas; i++) {
                for (int j = 0; j < columnas; j++) {
                    System.out.printf("Elemento [%d][%d]: ", i + 1, j + 1);
                    matriz[i][j] = scanner.nextDouble();
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Error Ingrese solo numeros validos.");
            scanner.next();
            return null;
        }
        return matriz;
    }

    public double[] leerVector(int tamaño) {
        double[] vector = new double[tamaño];
        System.out.printf("Ingrese los elementos del vector (tamaño %d):\n", tamaño);
        try {
            for (int i = 0; i < tamaño; i++) {
                System.out.printf("Elemento [%d]: ", i + 1);
                vector[i] = scanner.nextDouble();
            }
        } catch (InputMismatchException e) {
            System.out.println("Error ingrese solo números validos.");
            scanner.next(); 
            return null;
        }
        return vector;
    }

    private int leerEnteroPositivo(String mensaje) {
        int valor;
        do {
            System.out.print(mensaje);
            try {
                valor = scanner.nextInt();
                if (valor <= 0) {
                    System.out.println("El valor debe ser positivo");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error ingrese un numero entero valido");
                scanner.next();
                valor = -1;
            }
        } while (valor <= 0);
        return valor;
    }

    public void sumaMatrices() {
        System.out.println("\n SUMA DE MATRICES ");
        int f = leerEnteroPositivo("Numero de filas: ");
        int c = leerEnteroPositivo("Numero de columnas: ");
        
        System.out.println("\n Matriz A ");
        double[][] A = leerMatriz(f, c);
        if (A == null) return;
        
        System.out.println("\n Matriz B ");
        double[][] B = leerMatriz(f, c);
        if (B == null) return;
        
        double[][] resultado = new double[f][c];
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                resultado[i][j] = A[i][j] + B[i][j];
            }
        }
        
        System.out.println("\n  RESULTADO: Matriz A + Matriz B ");
        imprimirMatriz(resultado);
    }

    public void productoMatrices() {
        System.out.println("\n PRODUCTO DE MATRICES ");
        int f1 = leerEnteroPositivo("Filas de la matriz A: ");
        int c1 = leerEnteroPositivo("Columnas de A / Filas de B: ");
        int c2 = leerEnteroPositivo("Columnas de la matriz B: ");
        
        System.out.println("\n Matriz A ");
        double[][] A = leerMatriz(f1, c1);
        if (A == null) return;
        
        System.out.println("\n Matriz B ");
        double[][] B = leerMatriz(c1, c2);
        if (B == null) return;
        
        double[][] resultado = new double[f1][c2];
        for (int i = 0; i < f1; i++) {
            for (int j = 0; j < c2; j++) {
                for (int k = 0; k < c1; k++) {
                    resultado[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        
        System.out.println("\n RESULTADO: MatrizA × MatrizB ");
        imprimirMatriz(resultado);
    }

    public void inversaMatriz() {
        System.out.println("\n INVERSA DE UNA MATRIZ ");
        int n = leerEnteroPositivo("Tamaño de la matriz cuadrada: ");
        
        System.out.println("\n  Ingrese la matriz ");
        double[][] A = leerMatriz(n, n);
        if (A == null) return;
        
        double[][] inversa = calcularInversa(A);
        if (inversa != null) {
            System.out.println("\n MATRIZ INVERSA ");
            imprimirMatriz(inversa);
        } else {
            System.out.println("Error la matriz no tiene inversa el determinante es 0");
        }
    }

    private double[][] calcularInversa(double[][] matriz) {
        int n = matriz.length;
        double[][] A = new double[n][n];
        double[][] I = new double[n][n];
        
        for (int i = 0; i < n; i++) {
            System.arraycopy(matriz[i], 0, A[i], 0, n);
            I[i][i] = 1.0;
        }
        
        for (int i = 0; i < n; i++) {
            int maxFila = i;
            for (int k = i + 1; k < n; k++) {
                if (Math.abs(A[k][i]) > Math.abs(A[maxFila][i])) {
                    maxFila = k;
                }
            }
            
            if (maxFila != i) {
                double[] temp = A[i];
                A[i] = A[maxFila];
                A[maxFila] = temp;
                
                temp = I[i];
                I[i] = I[maxFila];
                I[maxFila] = temp;
            }
            
            if (Math.abs(A[i][i]) < 1e-10) {
                return null;
            }
            
            double pivote = A[i][i];
            for (int j = 0; j < n; j++) {
                A[i][j] /= pivote;
                I[i][j] /= pivote;
            }
            
            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = A[k][i];
                    for (int j = 0; j < n; j++) {
                        A[k][j] -= factor * A[i][j];
                        I[k][j] -= factor * I[i][j];
                    }
                }
            }
        }
        
        return I;
    }

    public void productoPorVector() {
        System.out.println("\n PRODUCTO MATRIZ × VECTOR ");
        int f = leerEnteroPositivo("Numero de filas de la matriz: ");
        int c = leerEnteroPositivo("Numero de columnas de la matriz: ");
        
        System.out.println("\n Matriz ");
        double[][] A = leerMatriz(f, c);
        if (A == null) return;
        
        System.out.println("\n  Vector ");
        double[] v = leerVector(c);
        if (v == null) return;
        
        double[] resultado = new double[f];
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                resultado[i] += A[i][j] * v[j];
            }
        }
        
        System.out.println("\n  RESULTADO ");
        for (int i = 0; i < resultado.length; i++) {
            System.out.printf("Resultado[%d]: %.4f\n", i + 1, resultado[i]);
        }
    }

    public void imprimirMatriz(double[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%10.4f ", matriz[i][j]);
            }
            System.out.println();
        }
    }
}

// Punto 3.2 - Comparación de métodos de ordenamiento
class OrdenadorNumeros {
    Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("\n COMPARACION DE METODOS DE ORDENAMIENTO ");
        System.out.println("Ejecutando comparacion de algoritmos de ordenamiento \n");
        ejecutarComparacion();
        
        System.out.println("\nPresione Enter para volver al menu principal");
        try {
            System.in.read();
        } catch (Exception e) {
            
        }
    }

    public static double[] generarArreglo(int n) {
        double[] arr = new double[n];
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextDouble() * 1000; 
        }
        return arr;
    }

    public static void burbuja(double[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    double temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void insercion(double[] arr) {
        for (int i = 1; i < arr.length; i++) {
            double key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    public static void seleccion(double[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            double temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    public static void mergeSort(double[] arr, int izq, int der) {
        if (izq < der) {
            int mid = (izq + der) / 2;
            mergeSort(arr, izq, mid);
            mergeSort(arr, mid + 1, der);
            merge(arr, izq, mid, der);
        }
    }

    private static void merge(double[] arr, int izq, int mid, int der) {
        int n1 = mid - izq + 1;
        int n2 = der - mid;

        double[] L = new double[n1];
        double[] R = new double[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[izq + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0;
        int k = izq;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    public static long medirTiempo(Runnable metodo) {
        long inicio = System.nanoTime();
        metodo.run();
        long fin = System.nanoTime();
        return (fin - inicio) / 1000000; 
    }

    public static void ejecutarComparacion() {
        int[] tamanios = {100, 500, 1000, 5000, 10000};

        System.out.printf("%-10s %-12s %-12s %-12s %-12s\n", "Tamanio", "Burbuja(ms)", "Insercion(ms)", "Seleccion(ms)", "MergeSort(ms)");
        System.out.println(" ");

        for (int n : tamanios) {
            double[] arr = generarArreglo(n);

            double[] arr1 = arr.clone();
            double[] arr2 = arr.clone();
            double[] arr3 = arr.clone();
            double[] arr4 = arr.clone();

            long t1 = medirTiempo(() -> burbuja(arr1));
            long t2 = medirTiempo(() -> insercion(arr2));
            long t3 = medirTiempo(() -> seleccion(arr3));
            long t4 = medirTiempo(() -> mergeSort(arr4, 0, arr4.length - 1));

            System.out.printf("%-10d %-12d %-12d %-12d %-12d\n", n, t1, t2, t3, t4);
        }
    }
} 
