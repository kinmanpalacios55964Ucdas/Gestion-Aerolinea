import java.util.*;  // Importamos ArrayList, Queue, LinkedList

public class Vuelo {
    // Atributos del vuelo
    String codigo;           // Codigo unico del vuelo (ej: AV001)
    String origen;           // Ciudad de salida
    String destino;          // Ciudad de llegada
    int capacidad;           // Maximo de pasajeros permitidos
    
    // ESTRUCTURA DE DATOS 1: LISTA (ArrayList)
    List<Pasajero> pasajeros = new ArrayList<>();  // Almacena pasajeros confirmados
    
    // ESTRUCTURA DE DATOS 2: COLA (Queue)
    Queue<Pasajero> espera = new LinkedList<>();   // Almacena pasajeros en espera (FIFO)
    
    // Constructor
    public Vuelo(String codigo, String origen, String destino, int capacidad) {
        this.codigo = codigo;
        this.origen = origen;
        this.destino = destino;
        this.capacidad = capacidad;
    }
    
    // Getters (metodos para acceder a atributos privados)
    String getCodigo() { return codigo; }
    String getDestino() { return destino; }
    List<Pasajero> getPasajeros() { return pasajeros; }
    Queue<Pasajero> getEspera() { return espera; }
    
    // Metodo para agregar un pasajero al vuelo
    boolean agregarPasajero(Pasajero p) {
        // Verificamos si hay espacio en el vuelo
        if (pasajeros.size() < capacidad) {
            pasajeros.add(p);     // Agregamos a la lista de confirmados
            return true;          // Retorna true = reserva confirmada
        } else {
            espera.add(p);        // Agregamos a la cola de espera
            return false;         // Retorna false = fue a lista de espera
        }
    }
    
    // Metodo para cancelar una reserva
    Pasajero cancelar(String documento) {
        // Recorremos la lista de pasajeros buscando por documento
        for (int i = 0; i < pasajeros.size(); i++) {
            if (pasajeros.get(i).getDocumento().equals(documento)) {
                Pasajero cancelado = pasajeros.remove(i);  // Sacamos de la lista
                
                // Si hay gente en espera, sube el primero a confirmados
                if (!espera.isEmpty()) {
                    Pasajero nuevoConfirmado = espera.poll();  // poll() saca el primero de la cola
                    pasajeros.add(nuevoConfirmado);            // Lo agrega a confirmados
                }
                return cancelado;  // Retornamos el pasajero cancelado
            }
        }
        return null;  // No se encontro el pasajero
    }
    
    // ========== RECURSIVIDAD 1: Contar pasajeros ==========
    // Metodo publico que inicia la recursion
    int contarPasajeros() {
        return contar(0);  // Empieza desde la posicion 0
    }
    
    // Metodo recursivo privado
    private int contar(int pos) {
        // CASO BASE: si llegamos al final de la lista, retornamos 0
        if (pos >= pasajeros.size()) {
            return 0;
        }
        // CASO RECURSIVO: 1 (el actual) + contar los que siguen
        return 1 + contar(pos + 1);
    }
    
    // ========== RECURSIVIDAD 2: Mostrar pasajeros ==========
    // Metodo publico que inicia la recursion
    void mostrarPasajeros() {
        mostrar(0);  // Empieza desde la posicion 0
    }
    
    // Metodo recursivo privado
    private void mostrar(int pos) {
        // CASO BASE: si llegamos al final, no hacemos nada y retornamos
        if (pos >= pasajeros.size()) {
            return;
        }
        // CASO RECURSIVO: imprimimos el actual y llamamos al siguiente
        System.out.println(pasajeros.get(pos));
        mostrar(pos + 1);
    }
}