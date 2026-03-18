package ejercEnt;



public class Diseñador extends Empleado implements Trabajador {


public Diseñador(String nombre, double salario) {
		super(nombre, salario);
	}


@Override
public String toString() {
	return "Diseñador [nombre=" + nombre + ", salario=" + salario + "]";
}


@Override 
public void trabajar() {
	System.out.println(nombre + " Esta diseñando");
}
@Override
public void cobrar() {
	System.out.println("Sueldo " + salario);
}
 
public void mostrarColorFavorito() {
    System.out.println("El color favorito del diseñador es azul");
}
public void mostrarTipoDiseño() {
    System.out.println("Tipo de diseño: Gráfico");
}
public void mostrarTipo() {
    System.out.println("Tipo de diseño: Gráfico");
}
}

