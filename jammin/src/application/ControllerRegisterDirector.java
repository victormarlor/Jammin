package application;


import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ResourceBundle;
import model.common.Config;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ControllerRegisterDirector implements Initializable{

    @FXML
    private Button buttonVolver;

    @FXML
    private Button buttonOk;
    
    @FXML
    private TextField nombreTextField;

    @FXML
    private PasswordField contrasennaTextField;

    @FXML
    private TextField calle1TextField;

    @FXML
    private TextField calle2TextField;

    @FXML
    private TextField calle3TextField;
    
    @FXML
    private Label labelAdviceUser;

    @FXML
    private Label labelAdvice;
    

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		String sLabel = "AVISO: Se recomienda comprobar los datos introducidos."
				+ "\nEstos no podrán ser cambiados más adelante. Si la sentencia es correcta, se cerrará la pestaña cuando pulse aceptar.";
		labelAdvice.setText(sLabel);;
	}
    
    @FXML
    void funcionRegistrarDirector(ActionEvent event) {
    	String textoNombre = nombreTextField.getText();
    	String textoContrasenna = contrasennaTextField.getText();
    	String calle1 = calle1TextField.getText();
    	String calle2 = calle2TextField.getText();
    	String calle3 = calle3TextField.getText();
    	
    	Connection conc =  null;
    	Statement stmt1, stmt2, stmt3 = null;
    	String sqlCrearUser;
    	String sqlCrearMachine;
    	String sqlCrearUsa;
    	
    	try {
	    	Class.forName("org.mariadb.jdbc.Driver");
	    	System.out.println("Conectando a la base de datos...");
	    	
	    	conc = DriverManager.getConnection(Config.getDbUrl(), Config.getDbUser(), Config.getDbPass());

	    	
	    	System.out.println("¡Conectado!");
	    	
            sqlCrearUser = "Insert into User(Role, Nombre, Contrasenna) "
            		+ "values('" + "Director" + "', '" + textoNombre + "', '" + textoContrasenna + "');";
            System.out.println("sql Insert: " + sqlCrearUser);
            stmt1 = conc.createStatement();
            stmt1.executeUpdate(sqlCrearUser);  
            stmt1.close();
            
            sqlCrearMachine = "Insert into Dispositivo(Lugar, iBlue, iYellow, bRed) "
            		+ "values('" + calle1 + "', '" + "0" + "', '" + "0" + "', '" + "0" + "'), "
            				+ "('" + calle2 + "', '" + "0" + "', '" + "0" + "', '" + "0" + "'), "
            						+ "('" + calle3 + "', '" + "0" + "', '" + "0" + "', '" + "0" + "')";
            System.out.println("sql Insert: " + sqlCrearMachine);
            stmt2 = conc.createStatement();
            stmt2.executeUpdate(sqlCrearMachine);  
            stmt2.close();
	    	
            sqlCrearUsa = "INSERT INTO Usa (ID_User, ID_Machine)\r\n"
            		+ "VALUES ("
            		+ "  (SELECT ID_User FROM User ORDER BY ID_User DESC LIMIT 1),"
            		+ "  (SELECT ID_Machine FROM Dispositivo ORDER BY ID_Machine DESC LIMIT 2, 1)"
            		+ "), ("
            		+ "  (SELECT ID_User FROM User ORDER BY ID_User DESC LIMIT 1),"
            		+ "  (SELECT ID_Machine FROM Dispositivo ORDER BY ID_Machine DESC LIMIT 1, 1)"
            		+ "), ("
            		+ "  (SELECT ID_User FROM User ORDER BY ID_User DESC LIMIT 1),"
            		+ "  (SELECT ID_Machine FROM Dispositivo ORDER BY ID_Machine DESC LIMIT 1)"
            		+ "); ";
            System.out.println("sql Insert: " + sqlCrearUsa);
            stmt3 = conc.createStatement();
            stmt3.executeUpdate(sqlCrearUsa);  
            stmt3.close();
            
			conc.close();
            
    	} catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }

    	try {
			Stage stage = (Stage) buttonVolver.getScene().getWindow();
		    stage.close();
			
		} catch(Exception e) {
			e.printStackTrace();
		}
    }

    @FXML
    void funcionVolver(ActionEvent event) {
		try {
    		FXMLLoader loaderCD = new FXMLLoader(getClass().getResource("../registerMachine.fxml"));
		
			ControllerRegisterMachine controlR = new ControllerRegisterMachine();
		
			loaderCD.setController(controlR);
		
			Parent rootCD = loaderCD.load();
		
			Stage stageCD = new Stage();
			stageCD.setScene(new Scene(rootCD));
			Stage stage = (Stage) buttonVolver.getScene().getWindow();
	    	stage.close();
			stageCD.show();
		
		} catch(Exception e) {
			e.printStackTrace();
		}
    }
}