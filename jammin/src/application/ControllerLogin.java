package application;


import java.util.Vector;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.common.Config;

import model.Machine.Machine;
import model.User.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class ControllerLogin {

	    @FXML
	    private ImageView jamminLogo;

	    @FXML
	    private TextField labelUsuario;

	    @FXML
	    private PasswordField labelContraseña;

	    @FXML
	    private Button botonRegistrarse;

	    @FXML
	    private Label labelCrearCuenta;

	    @FXML
	    private Button botonIniciarSesion;

	    @FXML
	    private PasswordField labelTipoUsuario;

	    @FXML
	    private ImageView logo;
	    

	    @FXML
	    void iniciarSesion() {
	    	String textoNombre = labelUsuario.getText(); //El valor de texto que se introduzca en la interfaz
	    	String textoContrasenna = labelContraseña.getText();//El valor de contrase a que se introduzca en la interfaz
	    	Vector<Machine> v = new Vector<Machine>();
	    	Machine x = new Machine(0, null, false, 0, 0);
	    	User uD = new User(0, null, null, null, v);
	    	User uR = new User(0, null, null, null, x);
	    	String sRol = ""; 
	    	boolean uEncontradoD = true;
	    	boolean uEncontradoR = true;
	    	
	    	
	    	Connection conc =  null;
	    	Statement stmt = null;
	    	String sentenciaSql;
	    	
	    	try {
		    	Class.forName("org.mariadb.jdbc.Driver");
		    	System.out.println("Conectando a la base de datos...");
		    	
		    	conn = DriverManager.getConnection(
    				Config.getDbUrl(),
    				Config.getDbUser(),
    				Config.getDbPass()
);
PASS);
		    	
		    	System.out.println("¡Conectado!");
		    	
				sentenciaSql = "SELECT * "
						+ " FROM User "
						+ " WHERE Nombre = " + " '" + textoNombre + "' " 
						+ " AND Contrasenna = " + " '" + textoContrasenna + "' ";
	            System.out.println("sql Select: " + sentenciaSql);
	            stmt = conc.createStatement();
				ResultSet rs0 = stmt.executeQuery(sentenciaSql);
				
				if(rs0 == null) {
					uEncontradoD = false;
					uEncontradoR = false;
				} else {
						while ( rs0.next() ) {
							if (rs0.getString("Role").equals("Director")){
								uD.setId(rs0.getInt("ID_User"));
								uD.setRol(rs0.getString("Role"));
								uD.setNombre(rs0.getString("Nombre"));
								uD.setContrasenna(rs0.getString("Contrasenna"));
								uEncontradoR = false;
								sRol = rs0.getString("Role");
							} else {
								uR.setId(rs0.getInt("ID_User"));
								uR.setRol(rs0.getString("Role"));
								uR.setNombre(rs0.getString("Nombre"));
								uR.setContrasenna(rs0.getString("Contrasenna"));
								uEncontradoD = false;
								sRol = rs0.getString("Role");
							}
						}
				}
				
				if (uEncontradoR == true) {
					sentenciaSql = "SELECT ID_Machine, lugar, bRed, iBlue, iYellow, Auto"
							+ " FROM Dispositivo "
							+ " JOIN Usa USING (ID_Machine) "
							+ " JOIN User USING (ID_User) "
							+ " WHERE ID_User = " + " '" + uR.getId() + "' ";
					System.out.println("sql Select: " + sentenciaSql);
					stmt = conc.createStatement();
					ResultSet rs1 = stmt.executeQuery(sentenciaSql);
				
					while (rs1.next()) {
						int idMachine = rs1.getInt("ID_Machine");
						String lugar = rs1.getString("Lugar");
						int iBlue = rs1.getInt("iBlue");
						int iYellow = rs1.getInt("iYellow");	
						boolean bRed = rs1.getBoolean("bRed");
						boolean auto = rs1.getBoolean("Auto");
						
						Machine m = new Machine(idMachine, lugar, bRed, iBlue, iYellow, auto);
						uR.setMachine(m);
					}
				} else if (uEncontradoD == true){
					sentenciaSql = "SELECT ID_Machine, lugar, bRed, iBlue, iYellow, Auto "
							+ " FROM Dispositivo "
							+ " JOIN Usa USING (ID_Machine) "
							+ " JOIN User USING (ID_User) "
							+ " WHERE ID_User = " + " '" + uD.getId() + "' "
							+ " ORDER BY ID_Machine";
					System.out.println("sql Select: " + sentenciaSql);
					stmt = conc.createStatement();
					ResultSet rs1 = stmt.executeQuery(sentenciaSql);
				
					while (rs1.next()) {
						int idMachine = rs1.getInt("ID_Machine");
						String lugar = rs1.getString("Lugar");
						int iBlue = rs1.getInt("iBlue");
						int iYellow = rs1.getInt("iYellow");	
						boolean bRed = rs1.getBoolean("bRed");
						boolean auto = rs1.getBoolean("Auto");
						Machine m = new Machine(idMachine, lugar, bRed, iBlue, iYellow, auto);
						v.add(m);
					}
				}	
	    	} catch (SQLException se) {
	            //Handle errors for JDBC
	            se.printStackTrace();
	        } catch (Exception e) {
	            //Handle errors for Class.forName
	            e.printStackTrace();
	        }
	    	
	    	if(!uEncontradoR && !uEncontradoD) {
	    		System.out.println("Usuario no existe");
	    	} else {
	    		if(sRol.equals("Director")){
	    			iniciarSesionDirector(uD);
	    		} else if (sRol.equals("Manager")){
	    			iniciarSesionManager(uR);
	    		} else if (sRol.equals("Empleado")){
	    			iniciarSesionEmpleado(uR);
	    		} else if (sRol.equals("Vigilante")){
	    			iniciarSesionVigilante(uR);
	    		} else {
	    			System.out.println("Resultado imposible. Rol no definido");
	    		}
	    	}
	    }
	    
	    void iniciarSesionDirector(User user) {
    		try {
			FXMLLoader loaderIS = new FXMLLoader(getClass().getResource("../controlDisp.fxml"));
			
			ControllerControlDisp controlIS = new ControllerControlDisp();
			
			Vector<Machine> vectorLogin = user.getMachinesDirector();
			controlIS.setListaDirector(user, vectorLogin);
			
			loaderIS.setController(controlIS);
			
			Parent rootIS = loaderIS.load();
			
			Stage stageIS = new Stage();
			stageIS.setScene(new Scene(rootIS));
			Stage stage = (Stage) botonIniciarSesion.getScene().getWindow();
		    stage.close();
			stageIS.show();
			
    		} catch(Exception e) {
    			e.printStackTrace();
    		}
	    }
	    
	    void iniciarSesionManager(User user) {
    		try {
			FXMLLoader loaderIS = new FXMLLoader(getClass().getResource("../mainM.fxml"));
			
			ControllerMainM controlIS = new ControllerMainM();

			controlIS.setListaManager(user);
			
			loaderIS.setController(controlIS);
			
			Parent rootIS = loaderIS.load();
			
			Stage stageIS = new Stage();
			stageIS.setScene(new Scene(rootIS));
			Stage stage = (Stage) botonIniciarSesion.getScene().getWindow();
		    stage.close();
			stageIS.show();
			
    		} catch(Exception e) {
    			e.printStackTrace();
    		}
	    }
	    
	    void iniciarSesionEmpleado(User user) {
	    	try {
			FXMLLoader loaderIS = new FXMLLoader(getClass().getResource("../mainE.fxml"));
			
			ControllerMainE controlIS = new ControllerMainE();
			
            controlIS.setListaEmpleado(user);
			
			loaderIS.setController(controlIS);
			
			Parent rootIS = loaderIS.load();
			
			Stage stageIS = new Stage();
			stageIS.setScene(new Scene(rootIS));
			Stage stage = (Stage) botonIniciarSesion.getScene().getWindow();
		    stage.close();
			stageIS.show();
			
	    	} catch(Exception e) {
	    		e.printStackTrace();
	    	}
	    }
	    
	    void iniciarSesionVigilante(User user) {
    		try {
			FXMLLoader loaderIS = new FXMLLoader(getClass().getResource("../mainV.fxml"));
			
			ControllerMainV controlIS = new ControllerMainV();
			
            controlIS.setListaVigilante(user);
			
			loaderIS.setController(controlIS);
			
			Parent rootIS = loaderIS.load();
			
			Stage stageIS = new Stage();
			stageIS.setScene(new Scene(rootIS));
			Stage stage = (Stage) botonIniciarSesion.getScene().getWindow();
		    stage.close();
			stageIS.show();
			
    		} catch(Exception e) {
    			e.printStackTrace();
    		}
	    }

	    @FXML
	    void register(ActionEvent event) {
	    	try {
				FXMLLoader loaderR = new FXMLLoader(getClass().getResource("../registerMachine.fxml"));
					
				ControllerRegisterMachine controlR = new ControllerRegisterMachine();
					
				loaderR.setController(controlR);
					
				Parent rootR = loaderR.load();
					
				Stage stageR = new Stage();
				stageR.setScene(new Scene(rootR));
				Stage stage = (Stage) botonRegistrarse.getScene().getWindow();
				stage.close();
				stageR.show();
				
			} catch(Exception e) {
				e.printStackTrace();
			}
	    } 
	}