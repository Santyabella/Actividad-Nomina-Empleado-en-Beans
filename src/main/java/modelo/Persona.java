package modelo;

import java.io.Serializable;
import java.util.Objects;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class Persona implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@NotNull(message = "El ID es obligatorio")

	@Min(value = 1,
	     message = "El ID debe ser mayor a 0")

	@Max(value = 99999,
	     message = "El ID no puede superar 5 dígitos")
	private Integer id;
	

	@Size(min = 0, max = 50,
	      message = "El nombre debe tener entre 0 y 50 caracteres")

	@Pattern(
		    regexp = "^$|^[A-Za-zÁÉÍÓÚáéíóúÑñ]+(?: [A-Za-zÁÉÍÓÚáéíóúÑñ]+)*$",
		    message = "El nombre solo debe contener letras y un espacio entre palabras"
		)
	private String nombre;
	
	public Persona() {
	}
	
	public Persona(Integer id, String nombre) {
		this.id = id;
		this.nombre = nombre;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(id), nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return id == other.id && Objects.equals(nombre, other.nombre);
	}

	@Override
	public String toString() {
		return "Persona [id=" + id + ", nombre=" + nombre + "]";
	}
	
	
	
	
	
	

}
