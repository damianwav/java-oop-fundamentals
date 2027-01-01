package proyectoFinal;

public class Prestamo {
	
//+--------ATRIBUTOS--------+
	private int idUsuario;
	private int idLibro;
//+-------------------------+
	

	
//+-----------GETTERS-----------+
	public int getIdUsuario() {
		return idUsuario;
	}
	public int getIdLibro() {
		return idLibro;
	}
//+-----------------------------+
		
		
		
//+------------------CONSTRUCTOR------------------+
	public Prestamo (int idUsuario, int idLibro) {
		this.idUsuario = idUsuario;
		this.idLibro= idLibro;
	}
//+----------------------------------------------+
}
