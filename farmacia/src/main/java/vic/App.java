package vic;

import vic.dominio.Medicina;
import vic.dominio.Configuracion;
import vic.infraestructura.MedicinaRepositorio;
import vic.aplicacion.MedicinaRepositorioFactory;
import vic.aplicacion.ConfiguracionFactory;
import vic.presentacion.MedicinaSalida;
import vic.aplicacion.MedicinaSalidaFactory;

import java.util.List;
import java.util.ArrayList;

public class App{
    public static void main(String[] args){

        Configuracion config = ConfiguracionFactory.get();
        MedicinaRepositorio repo = MedicinaRepositorioFactory.get(
                            config.getTipoArchivo(),
                            config.getNombreArchivo() );

        List<Medicina> lista = repo.getAll();
	MedicinaSalida salida = MedicinaSalidaFactory.get(config.getTipoSalida());	
    salida.show(lista);   
    }
}
