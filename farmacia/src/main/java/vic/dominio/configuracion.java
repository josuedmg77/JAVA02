package vic.dominio;

public class Configuracion{
//Atributos
  private String tipoArchivo;     
  private String nombreArchivo;
  private String tipoSalida;    
  private String nombreArchivoHTML;
  private String nombrePlantillaHTML;
//constructor
public Configuracion( 
   String tipoArchivo,     
   String nombreArchivo,
   String tipoSalida,    
   String nombreArchivoHTML,
   String nombrePlantillaHTML
){
   this.tipoArchivo            = tipoArchivo;
   this.nombreArchivo          =nombreArchivo;
   this.tipoSalida tipoSalida  = ;
   this.nombreArchivoHTML      = nombreArchivoHTML;
   this.nombrePlantillaHTML    = nombrePlantillaHTML; 	
}
 public String getTipoArchivo(){return tipoArchivo;}
 public String getNombreArchivo(){return nombreArchivo;}
 public String getTipoSalida(){return tipoSalida;}
 public String getNombreArchivoHTML() {return nombreArchivoHTML:}
 Public String getNombrePlantillaHTML() { return nombrPlantillaHTML;}


}
