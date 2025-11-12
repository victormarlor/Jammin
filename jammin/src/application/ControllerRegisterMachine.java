package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import model.common.Config;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ControllerRegisterMachine {

    @FXML
    private Button buttonOk;

    @FXML
    private Button buttonVolver;
    
    @FXML
    private Button registrarDirectorButton;

    @FXML
    private TextField machineField;

    @FXML
    private Button buscarMachine;

    @FXML
    private Label labelMachineEncontrado;
    
    private String calleMachine;

    @FXML
    void buscarMachine(ActionEvent event) {
    	calleMachine = machineField.getText();
    	
    	Connection conn = null;
        Statement stmt = null;
        String sql;
        try {
            //STEP 1: Register JDBC driver
        	Class.forName("org.mariadb.jdbc.Driver");

            //STEP 2: Open a connection
            System.out.println("Connecting to a selected database...");

            conn = DriverManager.getConnection(Config.getDbUrl(), Config.getDbUser(), Config.getDbPass());

            System.out.println("Connectado a la Base de Datos...");
            
            //STEP 5: Realizando una consulta
            sql = "SELECT * FROM Dispositivo WHERE Lugar LIKE " + "'%" + calleMachine + "%'";
            System.out.println("sql Select: "+sql);
            stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery( sql );
			while ( rs.next() ) {
				calleMachine = rs.getString("Lugar");
				labelMachineEncontrado.setText(calleMachine);
			}
			rs.close();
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
                    conn.close();
                }
            } catch (SQLException se) {
            }// do nothing
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }//end finally try
        }//end try
    }

    @FXML
    void okMachine(ActionEvent event) {
		try {
    		FXMLLoader loaderCD = new FXMLLoader(getClass().getResource("../register.fxml"));
		
			ControllerRegister controlRD = new ControllerRegister();
			controlRD.setCalleMachine(calleMachine);
		
			loaderCD.setController(controlRD);
		
			Parent rootCD = loaderCD.load();
		
			Stage stageCD = new Stage();
			stageCD.setScene(new Scene(rootCD));
			Stage stage = (Stage) buttonOk.getScene().getWindow();
	    	stage.close();
			stageCD.show();
		
		} catch(Exception e) {
			e.printStackTrace();
		}
    }

    @FXML
    void registrarDirector(ActionEvent event) {
		try {
    		FXMLLoader loaderCD = new FXMLLoader(getClass().getResource("../registerDirector.fxml"));
		
			ControllerRegisterDirector controlRD = new ControllerRegisterDirector();
		
			loaderCD.setController(controlRD);
		
			Parent rootCD = loaderCD.load();
		
			Stage stageCD = new Stage();
			stageCD.setScene(new Scene(rootCD));
			Stage stage = (Stage) registrarDirectorButton.getScene().getWindow();
	    	stage.close();
			stageCD.show();
		
		} catch(Exception e) {
			e.printStackTrace();
		}
    }

    @FXML
    void volver(ActionEvent event) {
		try {
    		FXMLLoader loaderCD = new FXMLLoader(getClass().getResource("../login.fxml"));
		
			ControllerLogin controll = new ControllerLogin();
		
			loaderCD.setController(controll);
		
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