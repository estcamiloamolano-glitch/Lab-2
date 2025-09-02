public class Ordenamiento {
    
    // Ordenamiento burbuja para estatura (mayor a menor)
    public static void burbujaEstatura(Persona[] personas) {
        int n = personas.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (personas[j].getEstatura() < personas[j + 1].getEstatura()) {
                    // Intercambiar
                    Persona temp = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = temp;
                }
            }
        }
    }
    
    // Ordenamiento burbuja para edad (mayor a menor)
    public static void burbujaEdad(Persona[] personas) {
        int n = personas.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (personas[j].getEdad() < personas[j + 1].getEdad()) {
                    // Intercambiar
                    Persona temp = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = temp;
                }
            }
        }
    }
    
    // Mergesort para estatura (mayor a menor)
    public static void mergesortEstatura(Persona[] personas) {
        if (personas.length <= 1) return;
        mergesortEstaturaRecursivo(personas, 0, personas.length - 1);
    }
    
    private static void mergesortEstaturaRecursivo(Persona[] personas, int izq, int der) {
        if (izq < der) {
            int medio = izq + (der - izq) / 2;
            mergesortEstaturaRecursivo(personas, izq, medio);
            mergesortEstaturaRecursivo(personas, medio + 1, der);
            mergeEstatura(personas, izq, medio, der);
        }
    }
    
    private static void mergeEstatura(Persona[] personas, int izq, int medio, int der) {
        int n1 = medio - izq + 1;
        int n2 = der - medio;
        
        Persona[] izquierda = new Persona[n1];
        Persona[] derecha = new Persona[n2];
        
        for (int i = 0; i < n1; i++) {
            izquierda[i] = personas[izq + i];
        }
        for (int j = 0; j < n2; j++) {
            derecha[j] = personas[medio + 1 + j];
        }
        
        int i = 0, j = 0, k = izq;
        
        while (i < n1 && j < n2) {
            // Mayor a menor: >= para estatura
            if (izquierda[i].getEstatura() >= derecha[j].getEstatura()) {
                personas[k] = izquierda[i];
                i++;
            } else {
                personas[k] = derecha[j];
                j++;
            }
            k++;
        }
        
        while (i < n1) {
            personas[k] = izquierda[i];
            i++;
            k++;
        }
        
        while (j < n2) {
            personas[k] = derecha[j];
            j++;
            k++;
        }
    }
    
    // Mergesort para edad (mayor a menor)
    public static void mergesortEdad(Persona[] personas) {
        if (personas.length <= 1) return;
        mergesortEdadRecursivo(personas, 0, personas.length - 1);
    }
    
    private static void mergesortEdadRecursivo(Persona[] personas, int izq, int der) {
        if (izq < der) {
            int medio = izq + (der - izq) / 2;
            mergesortEdadRecursivo(personas, izq, medio);
            mergesortEdadRecursivo(personas, medio + 1, der);
            mergeEdad(personas, izq, medio, der);
        }
    }
    
    private static void mergeEdad(Persona[] personas, int izq, int medio, int der) {
        int n1 = medio - izq + 1;
        int n2 = der - medio;
        
        Persona[] izquierda = new Persona[n1];
        Persona[] derecha = new Persona[n2];
        
        for (int i = 0; i < n1; i++) {
            izquierda[i] = personas[izq + i];
        }
        for (int j = 0; j < n2; j++) {
            derecha[j] = personas[medio + 1 + j];
        }
        
        int i = 0, j = 0, k = izq;
        
        while (i < n1 && j < n2) {
            // Mayor a menor: >= para edad
            if (izquierda[i].getEdad() >= derecha[j].getEdad()) {
                personas[k] = izquierda[i];
                i++;
            } else {
                personas[k] = derecha[j];
                j++;
            }
            k++;
        }
        
        while (i < n1) {
            personas[k] = izquierda[i];
            i++;
            k++;
        }
        
        while (j < n2) {
            personas[k] = derecha[j];
            j++;
            k++;
        }
    }
}