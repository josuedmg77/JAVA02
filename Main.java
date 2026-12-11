import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import com.google.gson.*;

public class Main {
    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Error: Se requiere el nombre del archivo y su tipo (JSON o TXT)");
                return;
            }

            String nombreArchivo = args[0];
            String tipoArchivo = args[1];

            // Caso 1: archivo TXT
            if (tipoArchivo.equals("TXT")) {
                List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
                int contador = 0;

                for (String linea : datos) {
                    contador++;
                    String[] campos = linea.split(";");

                    String codigo = campos[0];
                    String nombre = campos[1];
                    String laboratorio = campos[2];
                    String cantidad = campos[3];
                    String precio = campos[4];

                    Medicina medicina = new Medicina(codigo, nombre, laboratorio, cantidad, precio);

                    System.out.println(" " + contador + " - " +
                        medicina.getCodigo() + ": " +
                        medicina.getMedicina() + " " +
                        medicina.getLaboratorio() + " " +
                        medicina.getCantidad() + " " +
                        medicina.getPrecio());
                }
            } else if (tipoArchivo.equals("JSON")) { // Caso 2: archivo JSON
                String contenido = Files.readString(Path.of(args[0]));
                JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
                int contador = 0;

                for (JsonElement fila : datos) {
                    JsonObject campos = fila.getAsJsonObject();

                    String codigo = campos.get("codigo").getAsString();
                    String nombre = campos.get("nombre").getAsString();
                    String laboratorio = campos.get("laboratorio").getAsString();
                    String cantidad = campos.get("cantidad").getAsString();
                    String precio = campos.get("precio").getAsString();

                    Medicina medicina = new Medicina(codigo, nombre, laboratorio, cantidad, precio);
                    contador++;

                    System.out.println(" " + contador + " - " +
                        medicina.getCodigo() + ": " +
                        medicina.getMedicina() + " " +
                        medicina.getLaboratorio() + " " +
                        medicina.getCantidad() + " " +
                        medicina.getPrecio());
                }
            }

        } catch (Exception e) {
            System.out.println("Error al leer los datos del archivo: " + e.getMessage());
        }
    }
}
