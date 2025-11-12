package model.Mail;

public class Mail {
	private int id;
	private String nombreRemitente;
	private String nombreDestinatario;
	private String fecha;
	private String asunto;
	private String mensaje;
	private boolean isRead;
	
	public Mail(int idConst, String nombreRemitenteConst, String nombreDestinatarioConst, String fechaConst, String asuntoConst, String mensajeConst, boolean isReadConst) {
		this.id = idConst;
		this.nombreRemitente = nombreRemitenteConst;
		this.nombreDestinatario = nombreDestinatarioConst;
		this.fecha = fechaConst;
		this.asunto = asuntoConst;
		this.mensaje = mensajeConst;
		this.isRead = isReadConst;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public void setNombreRemitente(String nombreRemitente) {
		this.nombreRemitente = nombreRemitente;
	}
	
	public void setNombreDestinatario(String nombreDestinatario) {
		this.nombreDestinatario = nombreDestinatario;
	}
	
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	
	public void setAsunto(String asunto) {
		this.asunto = asunto;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
	
	public int getId() {
		return id;
	}
	
	public String getNombreRemitente() {
		return nombreRemitente;
	}
	
	public String getNombreDestinatario() {
		return nombreDestinatario;
	}
	
	public String getFecha() {
		return fecha;
	}

	public String getAsunto() {
		return asunto;
	}

	public String getMensaje() {
		return mensaje;
	}
	
	public boolean isRead() {
		return isRead;
	}

	public String toString() {
		String sRet = "Mensaje: ";
		sRet += "\nEscrito por: " + nombreRemitente;
		sRet += "\nEnviado a: " + nombreDestinatario;
		sRet += "\nAsunto: " + asunto;
		sRet += "\nFecha: " + fecha;
		sRet += "\nMensaje: " + mensaje;
		sRet += "\n¿Ha sido leido?" + isRead;
		return sRet;
	}
}