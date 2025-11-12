package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import model.common.Config;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.Date;
import java.text.SimpleDateFormat;

public class ControllerMensajeNuevo {

	@FXML
	private TextField mensajeField;

	@FXML
	private Button buttonEnviar;

	@FXML
	private Button buttonVolver;

	@FXML
	private TextField paraField;

	@FXML
	private TextField asuntoField;

	@FXML
	private TextArea mensajeArea;

	@FXML
	private Label labelError;

	String nombreRemitente, nombreDestinatario, asunto, mensaje;

	@FXML
	void enviarMail(ActionEvent event) {
		nombreDestinatario = paraField.getText();
		asunto = asuntoField.getText();
		mensaje = mensajeArea.getText();
		Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String fechaActual = sdf.format(date);

		if (nombreDestinatario.equals("") || mensajeArea.equals("")) {
			labelError.setText("Mensaje no enviado. Falta poner un destinatario o escribir un mensaje.");
		} else {

			Connection conn = null;
			Statement stmt = null;
			String sql1, sql2;
			try {
				// STEP 1: Register JDBC driver
				Class.forName("org.mariadb.jdbc.Driver");

				// STEP 2: Open a connection
				System.out.println("Connecting to a selected database...");

conc = DriverManager.getConnection(Config.getDbUrl(), Config.getDbUser(), Config.getDbPass());

				System.out.println("Connectado a la Base de Datos...");

				if (asunto.equals(null)) {

					sql1 = "Insert into Mail(nombreRemitente, nombreDestinatario, asunto, mensaje, leido) " + "values('"
							+ nombreRemitente + "', (SELECT nombre FROM User WHERE nombre LIKE '%" + nombreDestinatario + "%'), 'Sin asunto', '" + mensaje
							+ "', 0);";
					System.out.println("sql Insert: " + sql1);
					stmt = conn.createStatement();
					stmt.executeUpdate(sql1);
					stmt.close();

				} else {

					sql1 = "Insert into Mail(nombreRemitente, nombreDestinatario, asunto, mensaje, leido) " + "values('"
							+ nombreRemitente + "', (SELECT nombre FROM User WHERE nombre LIKE '%" + nombreDestinatario + "%'), '" + asunto + "', '" + mensaje
							+ "', 0);";
					System.out.println("sql Insert: " + sql1);
					stmt = conn.createStatement();
					stmt.executeUpdate(sql1);
					stmt.close();

				}
				
				sql2 = "Insert into EnvianReciben(ID_Mail_ER, ID_User_Remitente, ID_User_Destinatario, FechaEnvio) " + "values("
						+ "(SELECT ID_Mail FROM Mail ORDER BY ID_Mail DESC LIMIT 1), "
						+ "(SELECT ID_User FROM User WHERE Nombre = '" + nombreRemitente + "'), "
						+ "(SELECT ID_User FROM User WHERE Nombre LIKE '%" + nombreDestinatario + "%'), "
							+ "'" + fechaActual + "');";
				System.out.println("sql Insert: " + sql2);
				stmt = conn.createStatement(); 	
				stmt.executeUpdate(sql2);
				stmt.close();

				// STEP 6: Cerrando conexion.
				conn.close();

			} catch (SQLException se) {
				// Handle errors for JDBC
				se.printStackTrace();
			} catch (Exception e) {
				// Handle errors for Class.forName
				e.printStackTrace();
			} finally {
				// finally block used to close resources
				try {
					if (stmt != null) {
						conn.close();
					}
				} catch (SQLException se) {
				} // do nothing
				try {
					if (conn != null) {
						conn.close();
					}
				} catch (SQLException se) {
					se.printStackTrace();
				} // end finally try
			} // end try

		}
	}

	@FXML
	void volverMail(ActionEvent event) {
		try {
			Stage stage = (Stage) buttonVolver.getScene().getWindow();
			stage.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setMensajeNuevo(String sMN) {
		this.nombreRemitente = sMN;
	}
}