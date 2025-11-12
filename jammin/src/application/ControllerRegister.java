package application;

import java.net.URL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;
import model.common.Config;

import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class ControllerRegister implements Initializable{

    @FXML
    private ImageView logoJammin;

    @FXML
    private ImageView logo;

    @FXML
    private Button botonVolver;
    
    @FXML
    private Button buttonRegister;

    @FXML
    private PasswordField textContraseña;

    @FXML
    private ChoiceBox<String> elegirRol;

    @FXML
    private Button buttonRegistrarDirector;
    
    @FXML
    private TextField textNombre;

    @FXML
    private Label labelResult;
    
    String Rol[] = {"Manager", "Empleado", "Vigilante"};
    
    private String machineCalle = null;
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		elegirRol.getItems().addAll(Rol);
	}

    @FXML
    void funcionVolver(ActionEvent event) {
    	try {
			FXMLLoader loaderCD = new FXMLLoader(getClass().getResource("../login.fxml"));
			
			ControllerLogin controlCD = new ControllerLogin();
			
			loaderCD.setController(controlCD);
			
			Parent rootCD = loaderCD.load();
			
			Stage stageCD = new Stage();
			stageCD.setScene(new Scene(rootCD));
			Stage stage = (Stage) botonVolver.getScene().getWindow();
		    stage.close();
			stageCD.show();
			
		} catch(Exception e) {
			e.printStackTrace();
		}
    }

    @FXML
    void register(ActionEvent event) {
    	String textoNombre = textNombre.getText(); //El valor de texto que se introduzca en la interfaz
    	String textoContrasenna = textContraseña.getText();//El valor de contrasenna que se introduzca en la interfaz
    	String sql0, sql1;
		
    	Connection conc =  null;
    	Statement stmt = null;
    	
    	if(machineCalle == null){
    		System.out.println("Aún no se ha elegido Machine. Vuelva a intentarlo.");
    	} else {
    	
    	try {
	    	Class.forName("org.mariadb.jdbc.Driver");
	    	System.out.println("Conectando a la base de datos...");
	    	
conc = DriverManager.getConnection(Config.getDbUrl(), Config.getDbUser(), Config.getDbPass());

	    	
	    	System.out.println("¡Conectado!");
	    	
            sql0 = "Insert into User(Role, Nombre, Contrasenna) "
            		+ "values('" + elegirRol.getValue() + "', '" + textoNombre + "', '" + textoContrasenna + "');";
            System.out.println("sql Insert: " + sql0);
            stmt = conc.createStatement();
            stmt.executeUpdate(sql0);  
            stmt.close();
            
            sql1 = "Insert into Usa(ID_User, ID_Machine) "
            		+ "values((SELECT ID_User FROM User ORDER BY ID_User DESC LIMIT 1), "
            		+ "(SELECT ID_Machine FROM dispositivo WHERE Lugar = '" + machineCalle + "'));";
            System.out.println("sql Insert: " + sql1);
            stmt = conc.createStatement();
            stmt.executeUpdate(sql1);  
            stmt.close();
			
        } catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    conc.close();
                }
            } catch (SQLException se) {
            }// do nothing
            try {
                if (conc != null) {
                    conc.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }//end finally try
        }//end try
    	
    	}
    }
    
    public void setCalleMachine(String cM) {
    	this.machineCalle = cM;
    }
}
