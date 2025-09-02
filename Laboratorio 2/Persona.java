public class Persona {
    private String cedula;
    private String nombre;
    private double estatura;
    private int edad;
    
    // Constructor
    public Persona(String cedula, String nombre, double estatura, int edad) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.estatura = estatura;
        this.edad = edad;
    }
    
    // Getters
    public String getCedula() {
        return cedula;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public double getEstatura() {
        return estatura;
    }
    
    public int getEdad() {
        return edad;
    }
    
    // Setters
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setEstatura(double estatura) {
        this.estatura = estatura;
    }
    
    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    @Override
    public String toString() {
        return "Cédula: " + cedula + " | Nombre: " + nombre + 
               " | Estatura: " + estatura + "m | Edad: " + edad + " años";
    }
}