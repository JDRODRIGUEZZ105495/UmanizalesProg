public class ArregloVehiculos {

    public static void main(String[] args) {

        // 1. Crear el arreglo de 3 vehículos
        String[] vehiculos = {"Toyota", "Subaru", "Ford"}; // Se inicializa directamente

        // 2. Recorrer el arreglo usando un bucle for-each (recomendado para legibilidad)
        System.out.println("--- Recorriendo con for-each ---");
        for (String vehiculo : vehiculos) {
            System.out.println(vehiculo);
        }

        System.out.println("\n--- Recorriendo con bucle for tradicional ---");
        // 3. Recorrer el arreglo usando un bucle for tradicional
        for (int i = 0; i < vehiculos.length; i++) {
            System.out.println(vehiculos[i]);
        }
    }
}
