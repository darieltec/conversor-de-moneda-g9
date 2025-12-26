import java.io.IOException;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ConvertirMoneda {
    private static GeneradorDeArchivo generadorDeArchivo = new GeneradorDeArchivo();

    public static void convertir(String monedaBase, String monedaTarget, ConsultarMoneda consulta, Scanner lectura) {
        double cantidad;
        double cantidadConvertida;

        Monedas monedas = consulta.buscarMoneda(monedaBase, monedaTarget);

        // Formatear la tasa de conversión
        DecimalFormat dfTasa = new DecimalFormat("0.0000");
        System.out.println("La tasa de conversión para hoy");
        System.out.println(monedaBase + " = " + dfTasa.format(monedas.getConversion_rate()) + " " + monedaTarget);

        System.out.println("Ingrese la cantidad de " + monedaBase);
        cantidad = Double.parseDouble(lectura.nextLine());
        cantidadConvertida = cantidad * monedas.getConversion_rate();

        // Formatear la cantidad y el resultado
        DecimalFormat dfCantidad = new DecimalFormat("0.00");
        DecimalFormat dfResultado = new DecimalFormat("0.0000");

        System.out.println(
                dfCantidad.format(cantidad) + " " + monedaBase + " = " +
                        dfResultado.format(cantidadConvertida) + " " + monedaTarget
        );

        // Obtener la fecha y hora actual
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String fecha = ahora.format(formatter);

        // Crear objeto Conversion
        Conversion conversion = new Conversion(
                monedaBase,
                monedaTarget,
                monedas.getConversion_rate(),
                cantidad,
                cantidadConvertida,
                fecha
        );

        // Guardar la conversión
        try {
            generadorDeArchivo.guardarConversion(conversion);
            System.out.println("\n¡Conversión guardada en 'historial_conversiones.json'!");
        } catch (IOException e) {
            System.err.println("Error al guardar la conversión: " + e.getMessage());
        }
    }

    public static void convertirOtraMoneda(ConsultarMoneda consulta, Scanner lectura) {
        System.out.println("Ingrese el código de la moneda base:");
        String monedaBase = lectura.nextLine().toUpperCase();
        System.out.println("Ingrese la moneda objetivo:");
        String monedaObjetivo = lectura.nextLine().toUpperCase();
        convertir(monedaBase, monedaObjetivo, consulta, lectura);
    }
}