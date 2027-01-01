package proyectoFinal;
import java.util.Random;
public class Biblioteca {
//+--------------------MATRICES-------------------------+
	private Libro[][] libros = new Libro[3][3];
	private Usuario[][] usuarios= new Usuario[3][3];
	private Prestamo[][] prestamos = new Prestamo[3][3];
//+-----------------------------------------------------+


//+----------VARIABLES-----------+
	private int contUsuarios= 0;
	private int contPrestamos= 0;
	private int contLibros= 0;
//+------------------------------+
	
	
//+----------------------------INFO MATRIZ BIBLIOTECA---------------------------------+	
	public Biblioteca() {
        libros[0][0] = new Libro(1, "Miss Peregrine", "Ransom Niggs", 2011, 10);
        libros[0][1] = new Libro(2, "Crepusculo", "Stephenie Meyer", 2005, 5);
        libros[1][0] = new Libro(3, "La metamorfosis", "Franz Kafka", 1915, 7);
        libros[1][1] = new Libro(4, "Coraline", "Neil Gainman", 2002, 3);    
        contLibros= 4;
    }
//+-----------------------------------------------------------------------------------+
	
	
//================================================================================================================
	
//+----------------------------LIBROS MATRIZ-------------------------------+
	public void mostrarLibros() {
		System.out.println("\nID | TITULO | AUTOR | AÑO | STOCK");
		for(int i=0; i < libros.length; i++)
			for(int j= 0; j < libros[i].length; j++)
				if(libros[i][j]!=null)
					System.out.println(libros[i][j].getId()+ " | "+
							libros[i][j].getTitulo()+" | "+
							libros[i][j].getAutor()+" | "+
							libros[i][j].getFecha()+" | "+
							libros[i][j].getStock()				
							);
	}
//+-----------------------------------------------------------------------+
	
	
//+----------------------------------------METODO PARA REGISTRAR LIBROS----------------------------------------+
	public void registrarLibro(String titulo, String autor, int fecha, int stock) {
		int id= (int)(Math.random()*1000);
		Libro nuevo = new Libro (id, titulo, autor, fecha, stock); // Objeto
		libros[contLibros/3][contLibros%3] = nuevo; // Convertir un contador normal 1D en posicion de matriz 2D
		contLibros++;
		System.out.println("Libro agregado ID: "+id);		
	}
//+------------------------------------------------------------------------------------------------------------+
	
	
	
//+--------------------METODO PARA BUSCAR LIBROS----------------------+
	public Libro buscarLibro(int id) {
		for (int i=0; i<libros.length;i++)
			for (int j=0; j<libros[i].length;j++)
				if(libros[i][j]!=null && libros [i][j].getId()== id)
					return libros[i][j];
		return null;
	}
//+------------------------------------------------------------------+
	
	

//+-----------------METODO PARA ELIMINAR LIBROS--------------------+
	public void eliminarLibro(int id) {
		for(int i= 0;i<libros.length;i++)
			for (int j= 0;j<libros[i].length;j++)
				if(libros[i][j]!=null && libros [i][j].getId()==id)
					libros[i][j]=null;
		System.out.println("Libro eliminado.");
	}
//+----------------------------------------------------------------+
	
//=============================================================================================================

	
	
//=================================================================================

//+-------------METODO PARA REGISTRAR USUARIOS---------------+
	public void registrarUsuario(String nombre) {
		Random r = new Random();
		int id = r.nextInt(1000);
		Usuario nuevo = new Usuario(id,nombre); // Objeto
		usuarios[contUsuarios/3][contUsuarios%3]= nuevo;
		contUsuarios++;
		System.out.println("Usuario registrado ID:"+id);
	}
//+--------------------METODO PARA BUSCAR USUARIOS------------------------+	
	public Usuario buscarUsuario(int id) {
		for(int i=0;i<usuarios.length;i++)
			for(int j=0;j<usuarios[i].length;j++)
				if(usuarios[i][j]!=null && usuarios[i][j].getId()==id)
					return usuarios[i][j];
		return null;
	}
//+-----------------------------------------------------------------------+	

	

//+--------------------METODO PARA ELIMINAR USUARIOS--------------------+
	public void eliminarUsuario(int id) {
		for (int i=0; i<usuarios.length;i++)
			for(int j=0;j<usuarios[i].length;j++)
				if(usuarios[i][j]!=null && usuarios[i][j].getId()==id)
					usuarios[i][j]=null;
		System.out.println("Usuario eliminado.");
	}
//+---------------------------------------------------------------------+
	
//=============================================================================

	
	

//
//+-----------------------PRESTAMO LIBROS----------------------+
	public void pedirLibro(int idUsuario, int idLibro) {
		Usuario u = buscarUsuario(idUsuario);
		Libro l = buscarLibro(idLibro);
		
		if(u ==null || l==null) {
			System.out.println("Datos incorrectos");
			return;
		}
		
		if(!u.puedePedir()) {
			System.out.println("Maximo 2 libros.");
			return;
		}
		
        if(l.getStock()>0){
            l.disminuirStock();
            u.prestarLibro();
            prestamos[contPrestamos/3][contPrestamos%3] =
                    new Prestamo(idUsuario,idLibro);
            contPrestamos++;
            System.out.println("Prestamo exitoso.");
        } else {
            System.out.println("No disponible.");
        }
    }
//+-----------------------------------------------------------+
	
	

//+-----------------------DEVOLVER LIBROS-----------------------------+
	public void devolverLibro(int idUsuario, int idLibro) {
		Usuario u = buscarUsuario(idUsuario);
		Libro l = buscarLibro(idLibro);
		
		boolean encontrado= false;
		
		for(int i=0; i<prestamos.length;i++) {
			for(int j=0; j<prestamos[i].length;j++) {
				if(prestamos[i][j]!=null &&
						prestamos[i][j].getIdUsuario()==idUsuario &&
						prestamos[i][j].getIdLibro()==idLibro) {
					
					prestamos[i][j]=null;
					encontrado= true;
				}
			}
		}
		
		if(encontrado) {
			l.aumentarStock();
			u.devolverLibro();
			System.out.println("Devuelto correctamente. ");
		} else {
			System.out.println("Prestamo no encontrado. ");
		}
	}
//+-------------------------------------------------------------------+

	public void reporte() {
		System.out.println("Usuarios: "+contUsuarios);
		System.out.println("Libros: "+contLibros);
		System.out.println("Prestamos: "+contPrestamos);
	}
//+-------------------------------------------------------------------+	
}
	
	
	


