package model.User;

import java.util.Vector;

import model.common.Role;
import model.Machine.Machine;

public class User extends Role{
	private int id;
	private String nombre;
	private String contrasenna;
	private Machine machine;
	private Vector<Machine> machinesDirector;
	
	//Constructor director
	public User(int id, String roleConst, String nombreConst, String contrasennaConst, Vector<Machine> machinesDirectorConst){
		super(roleConst);
		this.id = id;
		this.nombre = nombreConst;
		this.contrasenna = contrasennaConst;
		this.machinesDirector = machinesDirectorConst;
	}
	
	//Constructor resto de roles
	public User(int id, String roleConst, String nombreConst, String contrasennaConst, Machine machineConst) {
		super(roleConst);
		this.id = id;
		this.nombre = nombreConst;
		this.contrasenna = contrasennaConst;
		this.machine = machineConst;
	}
	
	public void setId(int id) {
		this.id = id;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setContrasenna(String contrasenna) {
		this.contrasenna = contrasenna;
	}

	public void setMachine(Machine machine) {
		this.machine = machine;
	}

	public int getId() {
		return id;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public String getContrasenna() {
		return contrasenna;
	}
	
	public Machine getMachine() {
		return machine;
	}
	
	public Machine getMachine1() {
		return machinesDirector.elementAt(0);
	}
	
	public Machine getMachine2() {
		return machinesDirector.elementAt(1);
	}
	
	public Machine getMachine3() {
		return machinesDirector.elementAt(2);
	}
	
	public Vector<Machine> getMachinesDirector() {
		return machinesDirector;
	}

	public void setMachines(Vector<Machine> machines) {
		this.machinesDirector = machines;
	}
	
	//toString
	public String toString(){
	String sRet = "Rol: " + this.getRol() + ".\n";
	sRet += "ID: " + id + ".\n";	
	sRet += "Nombre completo: " + nombre + ".\n";
	sRet += "Contraseña: " + contrasenna + ".\n";
	sRet += "Máquina a su cargo : " + machine + ".\n";
	return sRet;
	}

	//toStringDirector()
	public String toStringDirector(){
	String sRet = "Rol: " + this.getRol() + ".\n";
	sRet += "ID: " + id + ".\n";	
	sRet += "Nombre completo: " + nombre + ".\n";
	sRet += "Contraseña: " + contrasenna + ".\n";
	sRet += "Maquinas: " + machinesDirector + ".\n";
	return sRet;
	}
	
	public String toStringNombre(){
	String sRet = "Rol: " + this.getRol() + ".\n";
	sRet += "Nombre completo: " + nombre + ".\n";
	return sRet;
	}
}