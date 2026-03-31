package ejercicio5ata;

public class libro {
	String titulo;
	String autor;
	int ISBN;
	int ejemplares;

	public libro() {
	}

// parametros 
	public libro(String titulo, String autor, int iSBN, int ejemplares) {
		super();
		this.titulo = titulo;
		this.autor = autor;
		ISBN = iSBN;
		this.ejemplares = ejemplares;
	}

	// COSTRUCTOR COPIA
///	ESPERA UN OBJETO  ESPERA UNO O VARIOS DATOS 
	public libro(libro copia) {

		this.titulo = copia.titulo;
		this.autor = copia.titulo;
		this.ISBN = copia.ISBN;
		this.ejemplares = copia.ejemplares;

	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getISBN() {
		return ISBN;
	}

	public void setISBN(int iSBN) {
		ISBN = iSBN;
	}

	public int getEjemplares() {
		return ejemplares;
	}

	public void setEjemplares(int ejemplares) {
		this.ejemplares = ejemplares;
	}

	public boolean prestamo(int ejemplares) {
		if (ejemplares < 0) {
			this.ejemplares = ejemplares - 1;
			return true;
		} else {
			return false;
		}

	}
	public void devolucion (int ejemplares) {	
		this.ejemplares = ejemplares + 1;
	return;}
//


	public String toString() {
		return "libro [titulo=/n" + titulo + 
	", autor=" + autor + ", ISBN=" + ISBN + ", ejemplares=" + ejemplares + "]";
	}
}
