package proyectoFinal;
public class Libro {
	
//+------ATRIBUTOS------------------+
	private String titulo;
	private String autor;
	private int fecha;
	private int id;
	private int stock;
//+---------------------------------+	
	
	
//+------------------------SETTERS Y GETTERS---------------------------+
	public String getTitulo() {
		return titulo;
	}
	
	public String getAutor() {
		return autor;
	}
	
	public int getFecha() {
		return fecha;
	}
	
	public int getId() {
		return id;
	
	}
	
	public int getStock() {
		return stock;
	}
	
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public void setAutor(String autor) {
		this.autor = autor;
	}
	
	public void setFecha(int fecha) {
		this.fecha = fecha;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public void setStock(int stock) {
		this.stock= stock;
	}
//+--------------------------------------------------------------------+
	
	
//+-------------------------------CONSTRUCTOR----------------------------------+
	public Libro (int id, String titulo, String autor, int fecha, int stock) {
		this.id = id;
		this.titulo = titulo;
		this.autor = autor;
		this.fecha = fecha;
		this.stock = stock;
	}
//+----------------------------------------------------------------------------+
	
	
//+-------------------------------+
	public void disminuirStock() {
		stock--;
	}
	
	public void aumentarStock() {
		stock++;
	}
//+-------------------------------+
}