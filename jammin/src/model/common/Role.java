package model.common;
public class Role{
	private String rol;
	
	public Role(String rolConst) {
        if(comprobarRol(rolConst)){
            this.rol = rolConst;
        } else {
        	System.out.println("Error");
        }
	}
	
	public String getRol() {
		return rol;
	}
	
    public void setRol(String rol) {
		this.rol = rol;
	}

	public static boolean comprobarRol(String rol) {
        boolean bRet = false;
        if(rol == "Director" || rol == "Empleado" || 
        		rol == "Manager" || rol == "Vigilante"){
            bRet = true;
	}
            return bRet;
	}


	public boolean equals(Object r){
        Role nR = (Role) r;
        if (this.rol.equals(nR.getRol())){
            return true;
        } else { 
            return false;
        }
	}
}