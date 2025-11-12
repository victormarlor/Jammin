package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Slider;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.Mail.Mail;
import java.util.Vector;

import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;

public class ControllerMensajeLista {

    @FXML
    private Button buttonVolver;

    @FXML
    private Button buttonCorreoNuevo;
    
    @FXML
    private VBox VBoxMensaje;
    
    @FXML
    private Button buttonMensajesEnviados;

    @FXML
    private Button buttonMensajesRecibidos;
    
    @FXML
    private Label labelMensaje;
   
    @FXML
    private ScrollPane scrollPaneMensaje;

    
    private String nombreUser;
    
    private Vector<Mail> recibidos;
    private Vector<Mail> enviados;
    
    public void initialize() {
    	for (Mail mail : recibidos) {
    	    Label label = new Label(mail.getNombreDestinatario() + " | " + mail.getAsunto());
    	    VBoxMensaje.getChildren().add(label);
    	    label.setTextFill(Color.WHITE);
    	    
    	    label.setOnMouseClicked(new EventHandler<MouseEvent>() {
    	        @Override
    	        public void handle(MouseEvent event) {
    	        	labelMensaje.setText("Enviado por: " + mail.getNombreRemitente()
    	        			+ "\nAsunto: " + mail.getAsunto()
    	        			+ "\n" + mail.getMensaje());
    	        	
    	            // Acción a realizar cuando se hace clic en el label
    	            System.out.println("Se hizo clic en el label");
    	        }
    	    });
    	}
    }
        

    @FXML
    void funcionCorreoNuevo(ActionEvent event) {
    	try {
			FXMLLoader loaderCD = new FXMLLoader(getClass().getResource("../mensajeNew.fxml"));
			
			ControllerMensajeNuevo controlMN = new ControllerMensajeNuevo();
			controlMN.setMensajeNuevo(nombreUser);
			
			loaderCD.setController(controlMN);
			
			Parent rootCD = loaderCD.load();
			
			Stage stageCD = new Stage();
			stageCD.setScene(new Scene(rootCD));
			Stage stage = (Stage) buttonCorreoNuevo.getScene().getWindow();
			stageCD.show();
			
		} catch(Exception e) {
			e.printStackTrace();
		}
    }
    
    @FXML
    void cambiarAMensajesEnviados(ActionEvent event) {
    	VBoxMensaje.getChildren().clear();
    	for (Mail mail : enviados) {
    		System.out.println(enviados);
    	    Label label = new Label(mail.getNombreDestinatario() + " | " + mail.getAsunto());
    	    VBoxMensaje.getChildren().add(label);
    	    label.setTextFill(Color.WHITE);
    	    
    	    label.setOnMouseClicked(new EventHandler<MouseEvent>() {
    	        @Override
    	        public void handle(MouseEvent event) {
    	        	labelMensaje.setText("Enviado a: " + mail.getNombreDestinatario()
    	        			+ "\nAsunto: " + mail.getAsunto()
    	        			+ "\n" + mail.getMensaje());
    	        	
    	            // Acción a realizar cuando se hace clic en el label
    	            System.out.println("Se hizo clic en el label");
    	        }
    	    });
    	}
    }

    @FXML
    void cambiarAMensajesRecibidos(ActionEvent event) {
    	VBoxMensaje.getChildren().clear();
    	for (Mail mail : recibidos) {
    	    Label label = new Label(mail.getNombreDestinatario() + " | " + mail.getAsunto());
    	    VBoxMensaje.getChildren().add(label);
    	    label.setTextFill(Color.WHITE);
    	    
    	    label.setOnMouseClicked(new EventHandler<MouseEvent>() {
    	        @Override
    	        public void handle(MouseEvent event) {
    	        	labelMensaje.setText("Enviado por: " + mail.getNombreRemitente()
    	        			+ "\nAsunto: " + mail.getAsunto()
    	        			+ "\n" + mail.getMensaje());
    	        	
    	            // Acción a realizar cuando se hace clic en el label
    	            System.out.println("Se hizo clic en el label");
    	        }
    	    });
    	}
    }

    @FXML
    void funcionVolver(ActionEvent event) {
    	try {
			Stage stage = (Stage) buttonVolver.getScene().getWindow();
	    	stage.close();
		
    	} catch(Exception e) {
			e.printStackTrace();
		}
    }
    
    public void setMailMain(String sMM, Vector<Mail> e, Vector<Mail> r) {
    	this.nombreUser = sMM;
    	this.enviados = e;
    	this.recibidos = r;
    	
    }
}