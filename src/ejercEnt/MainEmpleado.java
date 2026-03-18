package ejercEnt;

import java.util.ArrayList;
import java.util.Iterator;


public class MainEmpleado {
	public static void main(String[] args) {
		
	Programador p1 = new Programador ("Laura", 5000);
	Diseñador d1 = new Diseñador ("Lautaro", 7000);
	Programador p2 = new Programador ("Kike", 200);
	Diseñador d2 = new Diseñador ("Kaka", 7300);

	
 ArrayList<Trabajador> lista = new ArrayList<>(); 
      lista.add(p1);
      lista.add(d1);
      lista.add(p2);
      lista.add(d2);
      
      int contador = 0;
      for (Trabajador t : lista) {
          contador++;
      }
      System.out.println("Total de trabajadores en la lista: " + contador);
      
    //Nuevo contador trabbajadorres


     

      
  Iterator <Trabajador> it = lista.iterator();
      
      while (it.hasNext()) {
    	  Trabajador t = it.next();
    	  t.trabajar();
    	  t.cobrar();
    	 System.out.println("El empleado es:  " + t);
    if (t instanceof Diseñador || ((Empleado)t).getSalario() < 3000) {
    	it.remove();
    	System.out.println("Se eliminan diseñadores o sueldos mas altos de 3000" );
    }
      }
      System.out.println("La lista queda ");
      for (Trabajador t : lista) {
    	  System.out.println(t);
      }
    }
	}

