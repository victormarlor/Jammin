package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import model.Machine.Machine;
import model.Mail.Mail;
import model.User.User;

public class ControllerMainD {

	    @FXML
	    private ImageView imagenBlue;

	    @FXML
	    private ImageView imagenRed;

	    @FXML
	    private ImageView imagenYellow;

	    @FXML
	    private Label labelInfoB;

	    @FXML
	    private Label labelInfoY;

	    @FXML
	    private Button ButtonInfoR;

	    @FXML
	    private Button ButtonInfoB;

	    @FXML
	    private Button ButtonInfoY;

	    @FXML
	    private Label labelInfoR;

	    @FXML
	    private ImageView jamminLogo;

	    @FXML
	    private Label labelMenuD;

	    @FXML
	    private ImageView skeleton;

	    @FXML
	    private ImageView skeletonYellow;

	    @FXML
	    private ImageView skeletonRed;

	    @FXML
	    private ImageView skeletonBlue;

	    @FXML
	    private Button buttonVolver;

	    @FXML
	    private Label labelNombreDirector;
	    
	    @FXML
	    static final String USER = "root";
	    
	    @FXML
	    static final String PASS = "";
	    
	    private Machine machine;

		private User directorLogin;

		private Vector<Machine> machinesLogin;
		
		public void initialize() {
			int b, y;
			String bLabel, yLabel;
			
			labelNombreDirector.setText(directorLogin.getNombre());
			
			if(machine.isbRed()==false) {
				labelInfoR.setText("OFF");
			} else if(machine.isbRed()==true) {
				labelInfoR.setText("ON");
			}
			
			bLabel = Integer.toString(machine.getiBlue());
			labelInfoB.setText(bLabel+"%");
			yLabel = Integer.toString(machine.getiYellow());
			labelInfoY.setText(yLabel+"%");
			
			skeletonRed.setVisible(machine.isbRed());
			b = machine.getiBlue();
			if(b < 10) {
				skeletonBlue.setVisible(false);
			} else if(b>10) {
				skeletonBlue.setVisible(true);
			}
			y = machine.getiYellow();
			if(y<10) {
				skeletonYellow.setVisible(false);
			} else if(y>10) {
				skeletonYellow.setVisible(true);
			}
			
			
	    }
	    
	    @FXML
	    void volver(ActionEvent event) {
	    	funcionVolver();
	    }
	    
	    void funcionVolver() {
	    	try {
				FXMLLoader loaderCD = new FXMLLoader(getClass().getResource("../controlDisp.fxml"));
				
				ControllerControlDisp controlCD = new ControllerControlDisp();
				
				Vector<Machine> vectorMachine = machinesLogin;
				Machine machineMainD = machine;
				controlCD.setListaDirectorSensor(directorLogin, vectorMachine, machineMainD);
				
				loaderCD.setController(controlCD);
				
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
	    @FXML
	    void mostrarInfoBMainD(ActionEvent event) {
	    	try {
				FXMLLoader loaderInfoB = new FXMLLoader(getClass().getResource("../infoB.fxml"));
				
				ControllerInfoB controlInfoBDirector = new ControllerInfoB();
				
				loaderInfoB.setController(controlInfoBDirector);
				
				Parent rootIB = loaderInfoB.load();
				
				Stage stageIB = new Stage();
				stageIB.setScene(new Scene(rootIB));
				stageIB.show();
				
			} catch(Exception e) {
				e.printStackTrace();
			}

	    }

	    @FXML
	    void mostrarInfoRMainD(ActionEvent event) {
	    	try {
				FXMLLoader loaderInfoR = new FXMLLoader(getClass().getResource("../infoR.fxml"));
				
				ControllerInfoR controlInfoRDirector = new ControllerInfoR();
				
				loaderInfoR.setController(controlInfoRDirector);
				
				Parent rootIR = loaderInfoR.load();
				
				Stage stageIR = new Stage();
				stageIR.setScene(new Scene(rootIR));
				stageIR.show(); 
				
			} catch(Exception e) {
				e.printStackTrace();
			}
				
	    }

	    @FXML
	    void mostrarInfoYMainD(ActionEvent event) {
	    	try {
				FXMLLoader loaderInfoY = new FXMLLoader(getClass().getResource("../infoY.fxml"));
				
				ControllerInfoY controlInfoYDirector = new ControllerInfoY();
				
				loaderInfoY.setController(controlInfoYDirector);
				
				Parent rootIY = loaderInfoY.load();
				
				Stage stageIY = new Stage();
				stageIY.setScene(new Scene(rootIY));
				stageIY.show(); 
				
			} catch(Exception e) {
				e.printStackTrace();
			}
	    }

		public void setListaDirectorSensor(User nombreDirector, Vector<Machine> vectorMachine, Machine machine) {
			this.directorLogin = nombreDirector;
			this.machinesLogin = vectorMachine;
			this.machine = machine;
		}
	}