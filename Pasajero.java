public class Pasajero {
    // Atributos del pasajero
    String id;           // Identificador unico del pasajero
    String nombre;       // Nombre completo
    String documento;    // Numero de identificacion (cedula, pasaporte)
    String nacionalidad; // Pais de origen
    
    // Constructor: se ejecuta cuando creamos un nuevo pasajero
    public Pasajero(String id, String nombre, String documento, String nacionalidad) {
        this.id = id;               // this.id se refiere al atributo de la clase
        this.nombre = nombre;       // el parametro nombre se asigna al atributo
        this.documento = documento;
        this.nacionalidad = nacionalidad;
    }
    
    // Metodo getter: devuelve el documento del pasajero
    public String getDocumento() { 
        return documento; 
    }
    
    // Metodo getter: devuelve el nombre
    public String getNombre() { 
        return nombre; 
    }
    
    // Metodo toString: se llama automaticamente cuando imprimimos un pasajero
    public String toString() {
        return id + " - " + nombre + " - " + documento;
    }
}