public class Historial {
    // Atributos para guardar la operacion
    String tipo;          // "RESERVA" o "CANCELACION"
    String documento;     // Documento del pasajero afectado
    String codigoVuelo;   // Codigo del vuelo afectado
    
    // Constructor
    public Historial(String tipo, String documento, String codigoVuelo) {
        this.tipo = tipo;
        this.documento = documento;
        this.codigoVuelo = codigoVuelo;
    }
    
    // Getters
    String getTipo() { return tipo; }
    String getDocumento() { return documento; }
    String getCodigoVuelo() { return codigoVuelo; }
    
    // Para imprimir el historial
    public String toString() {
        return tipo + " - " + documento + " - " + codigoVuelo;
    }
}