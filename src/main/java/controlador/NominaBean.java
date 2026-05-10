package controlador;

import java.io.Serializable;
import java.util.ArrayList;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import modelo.Nomina;
import servicio.NominaServicio;


@Named("dto")
@SessionScoped
public class NominaBean implements Serializable{

	 private static final long serialVersionUID = 1L;
	 
	 private Nomina nomina;
	 private NominaServicio servicio;
	 
	 public NominaBean() {

	        nomina = new Nomina();
	        servicio = new NominaServicio();
	    }
	 
	// Guardar dato
	    public void guardar() {

	    	servicio.registrar(nomina);

	        // Limpiar formulario
	        nomina = new Nomina();
	    }

	    // Leer - Listar
	    public ArrayList<Nomina> getListaNomina() {
	        return servicio.obtenerLista();
	    }

	    // Leer - Buscar
	    public void buscar() {

	        if (nomina.getId() != null) {

	            Nomina encontrada =
	                    servicio.buscarEmpleado(nomina.getId());

	            if (encontrada != null) {

	                nomina = encontrada;
	            }
	        }
	    }

	    // Actualizar
	    public void actualizar() {

	        if (nomina.getId() != null) {

	            servicio.actualizar(nomina);

	            nomina = new Nomina();
	        }
	    }

	    // Eliminar
	    public void eliminar() {

	        if (nomina.getId() != null) {

	            servicio.eliminar(nomina.getId());

	            nomina = new Nomina();
	        }
	    }

	    // Getters Y Setters
	    public Nomina getNomina() {
	        return nomina;
	    }

	    public void setNomina(Nomina nomina) {
	        this.nomina = nomina;
	    }
}

