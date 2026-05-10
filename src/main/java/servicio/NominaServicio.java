package servicio;

import java.io.Serializable;
import java.util.ArrayList;

import dao.NominaDAO;
import modelo.Nomina;

public class NominaServicio implements Serializable{
	
	private static final long serialVersionUID = 1L;

	private NominaDAO dao;

    public NominaServicio() {
        dao = new NominaDAO();
    }

    // Guardar
    public boolean registrar(Nomina nomina) {

        // Validación básica
        if (nomina.getId() <= 0) {
            return false;
        }

        if (nomina.getNombre() == null || nomina.getNombre().isEmpty()) {
            return false;
        }

        if (nomina.getSalarioBasico() <= 0) {
            return false;
        }

        if (nomina.getDias() <= 0 || nomina.getDias() > 30) {
            return false;
        }

        return dao.guardar(nomina);
    }

    // Leer - Listar
    public ArrayList<Nomina> obtenerLista() {
        return dao.listar();
    }

    // Leer - Buscar
    public Nomina buscarEmpleado(int id) {
        return dao.buscar(id);
    }

    // Actualizar
    public boolean actualizar(Nomina nomina) {

        if (nomina.getId() <= 0) {
            return false;
        }

        return dao.actualizar(nomina);
    }

    // Eliminar
    public boolean eliminar(int id) {

        if (id <= 0) {
            return false;
        }

        return dao.eliminar(id);
    }
}
