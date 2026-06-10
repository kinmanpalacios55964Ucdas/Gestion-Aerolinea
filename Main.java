import java.util.*;  // Importamos todo lo necesario (Scanner, List, Stack, etc)

public class Main {
    // Scanner para leer entrada del usuario (static para usarlo en todos los metodos)
    static Scanner sc = new Scanner(System.in);
    
    // ESTRUCTURA DE DATOS 3: LISTA global de vuelos (ArrayList)
    static List<Vuelo> vuelos = new ArrayList<>();
    
    // ESTRUCTURA DE DATOS 4: PILA para historial (Stack)
    static Stack<Historial> pila = new Stack<>();
    
    // ========== MAIN: punto de entrada del programa ==========
    public static void main(String[] args) {
        // Cargamos datos de ejemplo para probar sin tener que crear todo desde cero
        Vuelo v1 = new Vuelo("AV001", "Bogota", "Medellin", 2);
        Vuelo v2 = new Vuelo("AV002", "Bogota", "Cali", 1);
        vuelos.add(v1);
        vuelos.add(v2);
        
        int opcion;  // Variable para guardar la opcion del menu
        
        // Ciclo do-while: el menu se muestra al menos una vez
        do {
            // Mostramos el menu principal
            System.out.println("\n=== SISTEMA AEROLINEA ===");
            System.out.println("1. Registrar vuelo");
            System.out.println("2. Ver vuelos");
            System.out.println("3. Registrar pasajero");
            System.out.println("4. Cancelar pasajero");
            System.out.println("5. Ver pasajeros de un vuelo");
            System.out.println("6. Ver lista de espera");
            System.out.println("7. Procesar lista de espera");
            System.out.println("8. Deshacer (UNDO)");
            System.out.println("9. Reportes con recursividad");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            
            opcion = sc.nextInt();    // Leemos un numero entero
            sc.nextLine();             // Limpiamos el buffer del teclado
            
            // Switch para ejecutar la opcion seleccionada
            switch(opcion) {
                case 1: registrarVuelo(); break;
                case 2: verVuelos(); break;
                case 3: registrarPasajero(); break;
                case 4: cancelarPasajero(); break;
                case 5: verPasajeros(); break;
                case 6: verEspera(); break;
                case 7: procesarEspera(); break;
                case 8: deshacer(); break;
                case 9: reportes(); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opcion no valida");
            }
        } while(opcion != 0);  // Repetir mientras no se elija 0
    }
    
    // ========== OPCION 1: Registrar un nuevo vuelo ==========
    static void registrarVuelo() {
        System.out.print("Codigo: ");
        String cod = sc.nextLine();
        
        System.out.print("Origen: ");
        String org = sc.nextLine();
        
        System.out.print("Destino: ");
        String dest = sc.nextLine();
        
        System.out.print("Capacidad: ");
        int cap = sc.nextInt();
        sc.nextLine();  // Limpiar buffer
        
        // Creamos el vuelo y lo agregamos a la lista
        vuelos.add(new Vuelo(cod, org, dest, cap));
        System.out.println("Vuelo creado!");
    }
    
    // ========== OPCION 2: Ver todos los vuelos ==========
    static void verVuelos() {
        System.out.println("\n--- VUELOS ---");
        // For-each: recorre cada vuelo en la lista
        for (Vuelo v : vuelos) {
            System.out.println(v.getCodigo() + " | " + v.getDestino() + " | Capacidad: " + v.capacidad);
        }
    }
    
    // ========== OPCION 3: Registrar un pasajero en un vuelo ==========
    static void registrarPasajero() {
        System.out.print("Codigo del vuelo: ");
        String cod = sc.nextLine();
        
        // Buscamos el vuelo por su codigo
        Vuelo v = buscarVuelo(cod);
        if (v == null) {
            System.out.println("Vuelo no existe");
            return;  // Salimos del metodo
        }
        
        // Pedimos datos del pasajero
        System.out.print("ID pasajero: ");
        String id = sc.nextLine();
        
        System.out.print("Nombre: ");
        String nom = sc.nextLine();
        
        System.out.print("Documento: ");
        String doc = sc.nextLine();
        
        System.out.print("Nacionalidad: ");
        String nac = sc.nextLine();
        
        // Creamos el pasajero
        Pasajero p = new Pasajero(id, nom, doc, nac);
        
        // Intentamos agregarlo al vuelo
        boolean confirmado = v.agregarPasajero(p);
        
        // Guardamos la operacion en la PILA para poder deshacer despues
        pila.push(new Historial("RESERVA", doc, cod));
        
        // Mensaje segun si se pudo confirmar o fue a espera
        if (confirmado) {
            System.out.println("Reserva confirmada");
        } else {
            System.out.println("Vuelo lleno, pasajero en lista de espera");
        }
    }
    
    // ========== OPCION 4: Cancelar un pasajero ==========
    static void cancelarPasajero() {
        System.out.print("Codigo del vuelo: ");
        String cod = sc.nextLine();
        
        Vuelo v = buscarVuelo(cod);
        if (v == null) {
            System.out.println("Vuelo no existe");
            return;
        }
        
        System.out.print("Documento del pasajero: ");
        String doc = sc.nextLine();
        
        // Cancelamos la reserva
        Pasajero cancelado = v.cancelar(doc);
        
        if (cancelado != null) {
            // Guardamos en la pila para posible deshacer
            pila.push(new Historial("CANCELACION", doc, cod));
            System.out.println("Cancelado: " + cancelado.getNombre());
        } else {
            System.out.println("Pasajero no encontrado");
        }
    }
    
    // ========== OPCION 5: Ver pasajeros de un vuelo (CON RECURSIVIDAD) ==========
    static void verPasajeros() {
        System.out.print("Codigo del vuelo: ");
        String cod = sc.nextLine();
        
        Vuelo v = buscarVuelo(cod);
        if (v == null) {
            System.out.println("Vuelo no existe");
            return;
        }
        
        System.out.println("\n--- PASAJEROS CONFIRMADOS ---");
        v.mostrarPasajeros();  // LLAMADA RECURSIVA (esta en la clase Vuelo)
    }
    
    // ========== OPCION 6: Ver lista de espera (COLA) ==========
    static void verEspera() {
        System.out.print("Codigo del vuelo: ");
        String cod = sc.nextLine();
        
        Vuelo v = buscarVuelo(cod);
        if (v == null) {
            System.out.println("Vuelo no existe");
            return;
        }
        
        System.out.println("\n--- LISTA DE ESPERA (COLA) ---");
        // Recorremos la cola con for-each (no la modifica)
        for (Pasajero p : v.getEspera()) {
            System.out.println(p);
        }
    }
    
    // ========== OPCION 7: Procesar lista de espera ==========
    static void procesarEspera() {
        System.out.print("Codigo del vuelo: ");
        String cod = sc.nextLine();
        
        Vuelo v = buscarVuelo(cod);
        if (v == null) {
            System.out.println("Vuelo no existe");
            return;
        }
        
        // Verificamos si hay alguien en espera
        if (!v.getEspera().isEmpty()) {
            // poll() saca el primer elemento de la cola (FIFO)
            Pasajero p = v.getEspera().poll();
            // Lo agregamos a la lista de confirmados
            v.getPasajeros().add(p);
            System.out.println(p.getNombre() + " paso de espera a confirmado");
        } else {
            System.out.println("No hay nadie en espera");
        }
    }
    
    // ========== OPCION 8: Deshacer ultima operacion (CON PILA) ==========
    static void deshacer() {
        // Verificamos si hay operaciones en la pila
        if (pila.isEmpty()) {
            System.out.println("No hay nada para deshacer");
            return;
        }
        
        // pop() saca el ultimo elemento de la pila (LIFO)
        Historial h = pila.pop();
        
        // Buscamos el vuelo
        Vuelo v = buscarVuelo(h.getCodigoVuelo());
        
        // Solo podemos deshacer reservas (las cancelaciones no se revierten en este ejemplo)
        if (v != null && h.getTipo().equals("RESERVA")) {
            v.cancelar(h.getDocumento());  // Cancelamos esa reserva
            System.out.println("Se deshizo la reserva del documento: " + h.getDocumento());
        } else {
            System.out.println("Solo se puede deshacer reservas");
        }
    }
    
    // ========== OPCION 9: Reportes con recursividad ==========
    static void reportes() {
        System.out.println("\n--- REPORTES ---");
        System.out.println("1. Contar pasajeros de un vuelo (recursivo)");
        System.out.println("2. Contar pasajeros hacia un destino (recursivo)");
        System.out.println("3. Buscar pasajero por documento en todos los vuelos (recursivo)");
        System.out.print("Opcion: ");
        
        int op = sc.nextInt();
        sc.nextLine();
        
        if (op == 1) {
            // REPORTE 1: Contar pasajeros de un vuelo
            System.out.print("Codigo vuelo: ");
            Vuelo v = buscarVuelo(sc.nextLine());
            if (v != null) {
                int total = v.contarPasajeros();  // LLAMADA RECURSIVA
                System.out.println("Total pasajeros: " + total);
            }
        }
        else if (op == 2) {
            // REPORTE 2: Contar pasajeros hacia un destino
            System.out.print("Destino: ");
            String destino = sc.nextLine();
            int total = contarPorDestino(0, destino);  // LLAMADA RECURSIVA
            System.out.println("Pasajeros hacia " + destino + ": " + total);
        }
        else if (op == 3) {
            // REPORTE 3: Buscar pasajero por documento
            System.out.print("Documento: ");
            String doc = sc.nextLine();
            Pasajero p = buscarPasajeroEnTodos(0, doc);  // LLAMADA RECURSIVA
            if (p != null) {
                System.out.println("Encontrado: " + p);
            } else {
                System.out.println("No existe pasajero con ese documento");
            }
        }
    }
    
    // ========== RECURSIVIDAD 3: Contar pasajeros por destino ==========
    // Parametros: pos = indice actual en la lista de vuelos, destino = ciudad a buscar
    static int contarPorDestino(int pos, String destino) {
        // CASO BASE: si ya recorrimos todos los vuelos, retornamos 0
        if (pos >= vuelos.size()) {
            return 0;
        }
        
        // Obtenemos el vuelo actual
        Vuelo v = vuelos.get(pos);
        
        // Variable para acumular la cuenta
        int suma = 0;
        
        // Si el destino del vuelo coincide con el que buscamos
        if (v.getDestino().equals(destino)) {
            suma = v.contarPasajeros();  // Usamos el metodo recursivo de Vuelo
        }
        
        // CASO RECURSIVO: suma actual + llamada con el siguiente vuelo
        return suma + contarPorDestino(pos + 1, destino);
    }
    
    // ========== RECURSIVIDAD 4: Buscar pasajero en todos los vuelos ==========
    static Pasajero buscarPasajeroEnTodos(int pos, String documento) {
        // CASO BASE: si ya recorrimos todos los vuelos, no se encontro
        if (pos >= vuelos.size()) {
            return null;
        }
        
        // Buscamos en el vuelo actual
        Vuelo v = vuelos.get(pos);
        Pasajero p = buscarEnVuelo(v, 0, documento);
        
        // CASO RECURSIVO: si lo encontramos, lo retornamos, si no, seguimos con el siguiente vuelo
        if (p != null) {
            return p;
        }
        return buscarPasajeroEnTodos(pos + 1, documento);
    }
    
    // Metodo auxiliar recursivo para buscar dentro de un vuelo especifico
    static Pasajero buscarEnVuelo(Vuelo v, int pos, String doc) {
        // CASO BASE: si recorrimos todos los pasajeros del vuelo, no se encontro
        if (pos >= v.getPasajeros().size()) {
            return null;
        }
        
        // Si el documento coincide, retornamos el pasajero
        if (v.getPasajeros().get(pos).getDocumento().equals(doc)) {
            return v.getPasajeros().get(pos);
        }
        
        // CASO RECURSIVO: buscar en la siguiente posicion del mismo vuelo
        return buscarEnVuelo(v, pos + 1, doc);
    }
    
    // ========== METODO AYUDANTE: Buscar vuelo por codigo (NO recursivo, mas simple) ==========
    static Vuelo buscarVuelo(String codigo) {
        // Recorremos la lista de vuelos
        for (Vuelo v : vuelos) {
            if (v.getCodigo().equals(codigo)) {
                return v;  // Lo encontramos
            }
        }
        return null;  // No existe
    }
}