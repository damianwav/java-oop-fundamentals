package proyectoFinal;
// Heredando de usuario
public class Admin extends Usuario {	
//+--------ATRIBUTO--------+
	private String password;
//+------------------------+
	
	
	
//+----------------CONSTRUCTOR CON HERENCIA-----------------+
	public Admin (int id, String nombre, String password) {
		super(id, nombre); // herencia a objetos admin
		this.password = password;
	}
//+---------------------------------------------------------+
	
	
	
//+--------------------LOGIN----------------------+
	public boolean login(String passIngresada) {
		return this.password.equals(passIngresada);
	}
//+-----------------------------------------------+	
}
