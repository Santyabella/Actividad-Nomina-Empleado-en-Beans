package modelo;

import java.io.Serializable;
import java.util.Objects;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;


public class Empleado extends Persona implements Serializable{

	private static final long serialVersionUID = 1L;
    
    
    @DecimalMin(
        value = "1000",
        inclusive = true,
        message = "El salario básico debe ser mayor a 1000"
    )

    @DecimalMax(
        value = "50000000",
        inclusive = true,
        message = "El salario básico no puede superar 50 millones"
    )
	private Double salarioBasico;
	

    @Min(
        value = 1,
        message = "Los días trabajados deben ser mínimo 1"
    )

    @Max(
        value = 31,
        message = "Los días trabajados no pueden superar 31"
    )
    private Integer dias;
	
	public Empleado() {
	}

	public Empleado(Integer id, String nombre, Double salarioBasico, Integer dias) {
		super(id, nombre);
		this.salarioBasico = salarioBasico;
		this.dias = dias;
	}

	public Double getSalarioBasico() {
		return salarioBasico;
	}

	public void setSalarioBasico(Double salarioBasico) {
		this.salarioBasico = salarioBasico;
	}

	public Integer getDias() {
		return dias;
	}

	public void setDias(Integer dias) {
		this.dias = dias;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(dias, salarioBasico);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		Empleado other = (Empleado) obj;
		return dias == other.dias
				&& Double.doubleToLongBits(salarioBasico) == Double.doubleToLongBits(other.salarioBasico);
	}

	@Override
	public String toString() {
		return "Empleado [salarioBasico=" + salarioBasico + ", dias=" + dias + "]";
	}
	
	
	
	
}
