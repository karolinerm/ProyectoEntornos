	package ejercEnt;


public class Programador extends Empleado implements Trabajador {
	
public Programador(String nombre, double salario) {
		super(nombre, salario);
		
	}

@Override
public String toString() {
	return "Programador [nombre=" + nombre + ", salario=" + salario + "]";
}

@Override
public void trabajar() {
	System.out.println(nombre + " Esta programando");
}
@Override
public void cobrar() {
	System.out.println("Sueldo " + salario);
}
public void mostrarProyecto() {
    System.out.println("Proyecto en curso: App móvil");
}
}


