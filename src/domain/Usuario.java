package domain;

public class Usuario {
	
	private long id;
	private String nombreUsuario;
	
	public Usuario(long id, String nombreUsuario) {
		this.id = id;
		this.nombreUsuario = nombreUsuario;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

}
