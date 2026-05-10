package modelo;

import java.io.Serializable;

public class Nomina extends Empleado implements Serializable{
	
	private static final long serialVersionUID = 1L;
	private double salarioPagado;
    private double salud; 
    private double pension; 
    private double auxilioTransporte; 
    private double salarioNeto;
	
    public Nomina() {
	}

	public Nomina(int id, String nombre, double salarioBasico, int dias) {
		super(id, nombre, salarioBasico, dias);
	}
    
	 public double getSalarioPagado() {
	        return getSalarioBasico() * getDias()/30;
	    }

	    public double getSalud() {
	        return getSalarioPagado() * 0.04;
	    }

	    public double getPension() {
	        return getSalarioPagado() * 0.04;
	    }
    
	    public double getAuxilioTransporte() {

	        if (getSalarioBasico() < 3500000) {
	            return 250000;
	        }

	        return 0;
	    }
	    
	    public double getSalarioNeto() {
	        return getSalarioPagado()
	                - getSalud()
	                - getPension()
	                + getAuxilioTransporte();
	    }
    
}
