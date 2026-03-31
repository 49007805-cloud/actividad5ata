
package ejercicio5ata;


public class main {

	
	public static void main(String[] args) {
		libro libro1 = new libro();
		
		
		libro1.setTitulo("Don Quijote de la Mancha");
		libro1.setAutor("Miguel de Cervantes Saavedra");
		libro1.setISBN(35347486);
		libro1.setEjemplares(2);
		 System.out.println(libro1.toString());
		 
		 
		
		libro libro2 = new libro("El codigo oculto","Laura Perez",987654,8);
		libro2.devolucion(libro2.getEjemplares());
		libro2.devolucion(libro2.getEjemplares());
		libro2.devolucion(libro2.getEjemplares());
		libro2.prestamo(libro2.getEjemplares());
		libro2.prestamo(libro2.getEjemplares());

		System.out.println(libro2.toString());

		libro libro3 = new libro(libro2);
		libro3.devolucion(libro3.getEjemplares());
		libro3.prestamo(libro3.getEjemplares());
		libro3.prestamo(libro3.getEjemplares());
		libro3.prestamo(libro3.getEjemplares());
		libro3.setAutor("Martin Gomez");

		System.out.println(libro3.toString());

		libro libro4 = new libro("Sombras del pasado","Ana Torres",123789,4);

		libro4.prestamo(libro4.getEjemplares());
		libro4.prestamo(libro4.getEjemplares());
		libro4.devolucion(libro4.getEjemplares());
		libro4.setTitulo("Sombras eternas");

		System.out.println(libro4.toString());

		libro libro5 = new libro(libro4);

		libro5.setAutor("Diego Ruiz");
		libro5.prestamo(libro5.getEjemplares());
		libro5.devolucion(libro5.getEjemplares());
		libro5.devolucion(libro5.getEjemplares());

		System.out.println(libro5.toString());

		libro libro6 = new libro("El ultimo viaje","Sofia Ramirez",456321,6);

		libro6.prestamo(libro6.getEjemplares());
		libro6.prestamo(libro6.getEjemplares());
		libro6.devolucion(libro6.getEjemplares());
		libro6.setAutor("S. Ramirez");

		libro libro7 = new libro(libro6); 
		libro7.prestamo(libro7.getEjemplares());
		libro7.prestamo(libro7.getEjemplares());
		libro7.devolucion(libro7.getEjemplares());
	
	}
	
}
