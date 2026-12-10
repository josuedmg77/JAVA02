import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            String nombreArchivo = "datos.txt";
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo), StandardCharsets.ISO_8859_1);
            int contador = 0;

            for (String linea : datos) {
                if (linea.trim().isEmpty()) {
                    continue;
                }

                // El -1 evita que Java descarte campos vacíos al final (ej: 001;Med;Lab;10;)
                String[] campos = linea.split(";", -1);

                if (campos.length < 5) {
                    System.out.println("Línea con menos de 5 datos ignorada: " + linea);
                    continue;
                }

                String codigo = campos[0];
                String nombreMedicina = campos[1];
                String laboratorio = campos[2];
                String cantidad = campos[3];
                String precio = campos[4];

                Medicina medicina = new Medicina(codigo, nombreMedicina, laboratorio, cantidad, precio);

                contador++;
                System.out.println(" " + contador + " - " +
                    medicina.getCodigo() + " - " +
                    medicina.getMedicina() + " - " +
                    medicina.getLaboratorio()
                );
            }
        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
