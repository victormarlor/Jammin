package model.Machine;
public class Machine {
	private int id;
	private String lugar;
	private boolean bRed;
	private int iBlue;
	private int iYellow;
	private boolean auto;
	
	public Machine(int idConst, String lugarConst, boolean bRedConst, int iBlueConst, int iYellowConst){
		this.id = idConst;
		this.lugar = lugarConst;
		this.bRed = bRedConst;
		this.iBlue = iBlueConst;
		this.iYellow = iYellowConst;
		this.auto = false;
	}
	
	public Machine(int idConst, String lugarConst, boolean bRedConst, int iBlueConst, int iYellowConst, boolean autoConst){
		this.id = idConst;
		this.lugar = lugarConst;
		this.bRed = bRedConst;
		this.iBlue = iBlueConst;
		this.iYellow = iYellowConst;
		this.auto = autoConst;
	}	
	
	public int getId() {
		return id;
	}


	public String getLugar() {
		return lugar;
	}


	public boolean isbRed() {
		return bRed;
	}


	public int getiBlue() {
		return iBlue;
	}


	public int getiYellow() {
		return iYellow;
	}

	public boolean isAuto() {
		return auto;
	}

	public void setAuto(boolean auto) {
		this.auto = auto;
	}

	public void setbRed(boolean bRed) {
		this.bRed = bRed;
	}


	public void setiBlue(int iBlue) {
		this.iBlue = iBlue;
	}


	public void setiYellow(int iYellow) {
		this.iYellow = iYellow;
	}


	public String toString(){
		String sRet = "Consola: \n";
		sRet += "Id: " + id + ".\n";
		sRet += "El interruptor infrarrojo está " + bRed + ".\n";
		sRet += "El sensor de sonido está al " + iBlue + ".\n";
		sRet += "El sensor de luz está al " + iYellow + ".\n";
		return sRet;
	}
}