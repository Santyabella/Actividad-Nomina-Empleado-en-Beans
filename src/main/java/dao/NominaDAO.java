package dao;

import java.io.Serializable;
import java.util.ArrayList;

import modelo.Nomina;

public class NominaDAO implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private static ArrayList<Nomina> listaNomina;

    public NominaDAO() {
        listaNomina = new ArrayList<>();
    }

    // Guardar un nuevo dato
    public boolean guardar(Nomina nomina) {

        // Validar que no exista el Id
        if (buscar(nomina.getId()) == null) {

            listaNomina.add(nomina);
            return true;
        }

        return false;
    }

    // Leer - Buscar todos los datos del ArrayList
    public ArrayList<Nomina> listar() {
        return listaNomina;
    }

    // leer - buscar datos por Id
    public Nomina buscar(int id) {

        for (Nomina n : listaNomina) {

            if (n.getId() == id) {
                return n;
            }
        }

        return null;
    }

    // Actualizar Datos utilizando la Id
    public boolean actualizar(Nomina nominaActualizada) {

        for (int i = 0; i < listaNomina.size(); i++) {

            if (listaNomina.get(i).getId() == nominaActualizada.getId()) {

                listaNomina.set(i, nominaActualizada);
                return true;
            }
        }

        return false;
    }

    // Borrar Datos utilizando la Id
    public boolean eliminar(int id) {

        Nomina nomina = buscar(id);

        if (nomina != null) {

            listaNomina.remove(nomina);
            return true;
        }

        return false;
    }
}


