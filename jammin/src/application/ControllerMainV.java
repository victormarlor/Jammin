package application;

import java.sql.Statement;
import java.util.Vector;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.common.Config;

import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.Mail.Mail;
import model.User.User;

public class ControllerMainV {

	 @FXML
	    private ImageView imagenRed;

	    @FXML
	    private Button buttonActivarR;

	    @FXML
	    private Button buttonInfoR;
	    
	    @FXML
	    private Button buttonManual;

	    @FXML
	    private Label labelAutoManual;

	    @FXML
	    private Button buttonUpdate;

	    @FXML
	    private ImageView jamminLogo;

	    @FXML
	    private Label labelMenuV;

	    @FXML
	    private ImageView skeleton;

	    @FXML
	    private ImageView skeletonBlue;

	    @FXML
	    private ImageView skeletonYellow;

	    @FXML
	    private ImageView skeletonRed;

	    @FXML
	    private Label labelNombreVigilante;
	    
	    @FXML
	    private Label labelCalle;
	    
	    @FXML
	    private Button buttonCorreo;

	    private User userLogin;

		private boolean sRed;
    
    public void initialize() {
    	colorcarImagenBoton();
		
		skeletonRed.setVisible(userLogin.getMachine().isbRed());
		
		if(userLogin.getMachine().getiBlue() < 10) {
			skeletonBlue.setVisible(false);
		} else if(userLogin.getMachine().getiBlue() > 10) {
			skeletonBlue.setVisible(true);
		}
		
		if(userLogin.getMachine().getiYellow() < 10) {
			skeletonYellow.setVisible(false);
		} else if(userLogin.getMachine().getiYellow() > 10) {
			skeletonYellow.setVisible(true);
		}
    	
    	labelNombreVigilante.setText(userLogin.getNombre());
    	labelCalle.setText(userLogin.getMachine().getLugar());
    	
		if(userLogin.getMachine().isAuto() == false){
            labelAutoManual.setText("Manual");
		} else {
			labelAutoManual.setText("Automático");
		}
    }

    @FXML
    void activarR(ActionEvent event) throws IOException {
    	if(userLogin.getMachine().isAuto() == false) {
    	FadeTransition fadeTransition = new FadeTransition(Duration.seconds(1),skeletonRed); 
    	if(skeletonRed.isVisible()) {
	    	fadeTransition.setFromValue(1);
	    	fadeTransition.setToValue(0);
	    	skeletonRed.setVisible(false);
	    	sRed=false;
	    } else {
		    fadeTransition.setFromValue(0);
		    fadeTransition.setToValue(1);
		    skeletonRed.setVisible(true);
		    sRed=true;
	    }
	    fadeTransition.play();
	    
	    userLogin.getMachine().setbRed(sRed);
	    
		Connection conn =  null;
        Statement stmt = null;
        String sql;

        try {
            Class.forName("org.mariadb.jdbc.Driver");
            System.out.println("Conectando a la base de datos...");

            Connection conn = DriverManager.getConnection(
    		Config.getDbUrl(),
    		Config.getDbUser(),
    		Config.getDbPass()
		);


            System.out.println("¡Conectado!");
            sql = "UPDATE Dispositivo"
                    + " SET bRed = " + sRed
                    + " WHERE ID_Machine = '" 
                    + userLogin.getMachine().getId() 
                    + "';";
            System.out.println("sql Insert: "+sql);
            stmt = conn.createStatement();
            stmt.executeUpdate(sql);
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
    }

    @FXML
    void mostrarInfoR(ActionEvent event) {
    	try {
			FXMLLoader loaderInfoR = new FXMLLoader(getClass().getResource("../infoR.fxml"));
			
			ControllerInfoR controlInfoRVigilante = new ControllerInfoR();
			
			loaderInfoR.setController(controlInfoRVigilante);
			
			Parent rootIR = loaderInfoR.load();
			
			Stage stageIR = new Stage();
			stageIR.setScene(new Scene(rootIR));
			stageIR.show(); 
			
		} catch(Exception e) {
			e.printStackTrace();
		}
    }
    
    private void colorcarImagenBoton() {
		   java.net.URL linkButton1 = getClass().getResource("/application/botonencender.png");
		   Image imageButton1 = new Image(linkButton1.toString(),70, 70, false, false);		   
		   
		   buttonActivarR.setGraphic(new ImageView(imageButton1));  
	   }
    
    @FXML
    void irMailMain(ActionEvent event) {
    	Vector<Mail> listaMensajesRecibidos = new Vector<Mail>();
    	Vector<Mail> listaMensajesEnviados = new Vector<Mail>();
    	
    	Connection conn = null;
        Statement stmt = null;
        String sql0, sql1;
        
        try {
            //STEP 1: Register JDBC driver
        	Class.forName("org.mariadb.jdbc.Driver");

            //STEP 2: Open a connection
            System.out.println("Connecting to a selected database...");

            conn = DriverManager.getConnection(
                    "jdbc:mariadb://195.235.211.197/prijammin", USER, PASS);
            System.out.println("Connectado a la Base de Datos...");
    	
            sql0 = "SELECT ID_Mail, nombreRemitente, nombreDestinatario, asunto, "
            		+ "mensaje, leido, FechaEnvio "
            		+ "FROM Mail JOIN EnvianReciben "
            		+ "WHERE ID_Mail = ID_Mail_ER AND nombreRemitente = '" + userLogin.getNombre() + "';";
            System.out.println("sql Select: " + sql0);
            stmt = conn.createStatement();
			ResultSet rs0 = stmt.executeQuery( sql0 );
			while ( rs0.next() ) {
				int id = rs0.getInt("ID_Mail");
				String nombreRemitente = rs0.getString("nombreRemitente");
				String nombreDestinatario = rs0.getString("nombreDestinatario");
				String asunto = rs0.getString("asunto");
				String mensaje = rs0.getString("mensaje");
				boolean read = rs0.getBoolean("leido");
				String fecha = rs0.getString("FechaEnvio");
				
				Mail mR = new Mail(id, nombreRemitente, nombreDestinatario, fecha, asunto, mensaje, read);
				listaMensajesRecibidos.add(mR);	
			}
			
			sql1 = "SELECT ID_Mail, nombreRemitente, nombreDestinatario, asunto, "
            		+ "mensaje, leido, FechaEnvio "
            		+ "FROM Mail JOIN EnvianReciben "
            		+ "WHERE ID_Mail = ID_Mail_ER AND nombreDestinatario = '" + userLogin.getNombre() + "';";
            System.out.println("sql Select: "+sql1);
            stmt = conn.createStatement();
			ResultSet rs1 = stmt.executeQuery( sql1 );
			while ( rs1.next() ) {
				int id = rs1.getInt("ID_Mail");
				String nombreRemitente = rs1.getString("nombreRemitente");
				String nombreDestinatario = rs1.getString("nombreDestinatario");
				String asunto = rs1.getString("asunto");
				String mensaje = rs1.getString("mensaje");
				boolean read = rs1.getBoolean("leido");
				String fecha = rs1.getString("FechaEnvio");
				
				Mail mE = new Mail(id, nombreRemitente, nombreDestinatario, fecha, asunto, mensaje, read);
				listaMensajesEnviados.add(mE);	
			}
			
			conn.close();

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
        
    	try {
			FXMLLoader loaderInfoY = new FXMLLoader(getClass().getResource("../mensajeLista.fxml"));
		
			ControllerMensajeLista controlMLista = new ControllerMensajeLista();
			controlMLista.setMailMain(userLogin.getNombre(), listaMensajesRecibidos, listaMensajesEnviados);		
			loaderInfoY.setController(controlMLista);
		
			Parent rootIY = loaderInfoY.load();
		
			Stage stageIY = new Stage();
			stageIY.setScene(new Scene(rootIY));
			stageIY.show(); 
		
		} catch(Exception e) {
			e.printStackTrace();
		}
    }
    
    //TODO:
    @FXML
    void actualizar(ActionEvent event) {
    	Connection conn = null;
        Statement stmt = null;
        String sql;
        
        try {
            //STEP 1: Register JDBC driver
        	Class.forName("org.mariadb.jdbc.Driver");

            //STEP 2: Open a connection
            System.out.println("Connecting to a selected database...");

            conn = DriverManager.getConnection(
                    "jdbc:mariadb://195.235.211.197/prijammin", USER, PASS);
            System.out.println("Connectado a la Base de Datos...");
            
			sql = "SELECT bRed, iBlue, iYellow"
					+ " FROM Dispositivo "
					+ " JOIN Usa USING (ID_Machine) "
					+ " JOIN User USING (ID_User) "
					+ " WHERE ID_User = " + " '" + userLogin.getId() + "' ";
			System.out.println("sql Select: " + sql);
			stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			
			while (rs.next()) {
				userLogin.getMachine().setbRed(rs.getBoolean("bRed"));
	            skeletonRed.setVisible(userLogin.getMachine().isbRed());
	            
				userLogin.getMachine().setiBlue(rs.getInt("iBlue"));
				userLogin.getMachine().setiYellow(rs.getInt("iYellow"));
				
	            if(userLogin.getMachine().getiBlue() < 10) {
	            	skeletonBlue.setVisible(false);
	            } else if(userLogin.getMachine().getiBlue() > 10) {
	                skeletonBlue.setVisible(true);
	            }

	            if(userLogin.getMachine().getiYellow() < 10) {
	                skeletonYellow.setVisible(false);
	            } else if(userLogin.getMachine().getiYellow() > 10) {
	                skeletonYellow.setVisible(true);
	            }
			}

            conn.close();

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
        
        userLogin.getMachine().setAuto(true);
    }

    //TODO:
    @FXML
    void cambiarManualAuto(ActionEvent event) {
    	Connection conn = null;
        Statement stmt = null;
        String sql;
        
        try {
            //STEP 1: Register JDBC driver
        	Class.forName("org.mariadb.jdbc.Driver");

            //STEP 2: Open a connection
            System.out.println("Connecting to a selected database...");

            conn = DriverManager.getConnection(
                    "jdbc:mariadb://195.235.211.197/prijammin", USER, PASS);
            System.out.println("Connectado a la Base de Datos...");
            
            if(userLogin.getMachine().isAuto() == true) {
                sql = "UPDATE Dispositivo"
                        + " SET Auto = 0"
                        + " WHERE ID_Machine = '" 
                        + userLogin.getMachine().getId() 
                        + "';";
                labelAutoManual.setText("Manual");
                userLogin.getMachine().setAuto(false);
            } else {
                sql = "UPDATE Dispositivo"
                        + " SET Auto = 1"
                        + " WHERE ID_Machine = '" 
                        + userLogin.getMachine().getId() 
                        + "';";
                labelAutoManual.setText("Automático");
                userLogin.getMachine().setAuto(true);
            }
            stmt = conn.createStatement();
            stmt.executeUpdate(sql);  
            stmt.close();
            
            conn.close();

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

	public void setListaVigilante(User user) {
		this.userLogin = user;
	}
}