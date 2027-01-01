package proyectoFinal;
public class Usuario {
		
//+----------ATRIBUTOS----------+
	private String nombre;
	private int id;
	private int librosPrestados;
//+-----------------------------+
	
	

//+-------------------SETTERS Y GETTERS-------------------+
	public String getNombre() {
		return nombre;
	}
	
	public int getId() {
		return id;
	}
	
	public void setNombre(String nombre) {
		this.nombre= nombre;
	}
	
	public void setId(int id) {
		this.id= id;
	}
	
	public void setLibrosPrestados(int librosPrestados){
		this.librosPrestados= librosPrestados;
	}
//+------------------------------------------------------+	
	

	
//+-----PEDIR, PRESTAR  Y DEVOLVER-----+
	public boolean puedePedir() {
		return librosPrestados < 2;	
	}
	
	public void prestarLibro() {
		librosPrestados++;
	}
	
	public void devolverLibro() {
		if(librosPrestados > 0)
			librosPrestados--;
	}
//+-----------------------------------+	
	
	

//+---------------CONSTRUCTOR---------------+
	public Usuario (int id, String nombre) {
		this.id= id;
		this.nombre= nombre;
		this.librosPrestados= 0;
	}
//+-----------------------------------------+
	
}
