public class Medicina {

    // 1. Declaración de los 5 atributos
    String codigo;
    String medicina;
    String laboratorio;
    String cantidad;
    String precio;

    // 2. Constructor con los 5 parámetros
    public Medicina(String codigo, String medicina, String laboratorio, String cantidad, String precio) {
        this.codigo = codigo;
        this.medicina = medicina;
        this.laboratorio = laboratorio;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getMedicina() {
        return this.medicina;
    }

    public String getLaboratorio() {
        return this.laboratorio;
    }

    public String getCantidad() {
        return this.cantidad;
    }

    public String getPrecio() {
        return this.precio;
    }
}



 