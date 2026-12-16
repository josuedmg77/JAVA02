
package vic.dominio;

public class Configuracion {
<<<<<<< HEAD
    // Atributos
    private String tipoArchivo;
    private String nombreArchivo;
    private String tipoSalida;
    private String nombreArchivoHTML;
    private String nombrePlantillaHTML;

    // Constructor vacío
    public Configuracion() {
        this.tipoArchivo = "";
        this.nombreArchivo = "";
        this.tipoSalida = "";
        this.nombreArchivoHTML = "";
        this.nombrePlantillaHTML = "";
    }

    // Constructor con parámetros
    public Configuracion(
        String tipoArchivo,
        String nombreArchivo,
        String tipoSalida,
        String nombreArchivoHTML,
        String nombrePlantillaHTML
    ) {
=======

    // Atributos
    private String tipoArchivo;
    private String nombreArchivo;
    private String tipoSalida;
    private String nombreArchivoHTML;
    private String nombrePlantillaHTML;

    // Constructor
    public Configuracion(
            String tipoArchivo,
            String nombreArchivo,
            String tipoSalida,
            String nombreArchivoHTML,
            String nombrePlantillaHTML) {

>>>>>>> 03656f10345ec760cd3e6279575e664871b69a5e
        this.tipoArchivo = tipoArchivo;
        this.nombreArchivo = nombreArchivo;
        this.tipoSalida = tipoSalida;
        this.nombreArchivoHTML = nombreArchivoHTML;
        this.nombrePlantillaHTML = nombrePlantillaHTML;
    }

<<<<<<< HEAD
    public String getTipoArchivo() { return tipoArchivo; }
    public String getNombreArchivo() { return nombreArchivo; }
    public String getTipoSalida() { return tipoSalida; }
    public String getNombreArchivoHTML() { return nombreArchivoHTML; }
    public String getNombrePlantillaHTML() { return nombrePlantillaHTML; }
}
=======
    // Getters
    public String getTipoArchivo() {
        return tipoArchivo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public String getTipoSalida() {
        return tipoSalida;
    }

    public String getNombreArchivoHTML() {
        return nombreArchivoHTML;
    }

    public String getNombrePlantillaHTML() {
        return nombrePlantillaHTML;
    }
}
>>>>>>> 03656f10345ec760cd3e6279575e664871b69a5e
