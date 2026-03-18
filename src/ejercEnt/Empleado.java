package ejercEnt;

public class Empleado {
	protected String nombre;
	protected double salario;
	protected int edad;


	public Empleado(String nombre, double salario) {
		super();
		this.nombre = nombre;
		this.salario = salario;
	}


	@Override
	public String toString() {
		return "Empleado [nombre=" + nombre + ", salario=" + salario + "]";
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public double getSalario() {
		return salario;
	}


	public void setSalario(double salario) {
		this.salario = salario;
		System.out.println("El salario es " + salario); //Commit
	}

    public void mostrarNombre() {
        System.out.println("Nombre: " + nombre); //COMIIT3
    }
    public void mostrarEdad() {
        System.out.println("La edad del empleado es: " + edad);
    }
    public void mostrarProyecto() {
        System.out.println("Proyecto en curso: App móvil");
    }
}
	

