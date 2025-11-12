package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;
import model.common.Config;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.Machine.Machine;
import model.Mail.Mail;
import model.User.User;


public class ControllerControlDisp {
    	@FXML
    	private Button buttonCorreo;
	
	 	@FXML
	    private ImageView jamminLogo;

	    @FXML
	    private ImageView logo;
	    
	    @FXML
	    private Label labelActualizar;

	    @FXML
	    private Label labelTitulo;

	    @FXML
	    private Label labelVentanaD;

	    @FXML
	    private Label nombreDirector;

	    @FXML
	    private Button buttonSensor1;

	    @FXML
	    private Button buttonSensor2;

	    @FXML
	    private Button buttonSensor3;

	    @FXML
	    private Label labelMachine1;
	    
	    @FXML
	    private Label labelMachine2;

	    @FXML
	    private Label labelMachine3;
	    
	    @FXML
	    private ImageView sensorRojo1;

	    @FXML
	    private ImageView sensorRojo3;

	    @FXML
	    private ImageView sensorRojo2;

	    @FXML
	    private ImageView sensorAzul1;

	    @FXML
	    private ImageView sensorAzul3;

	    @FXML
	    private ImageView sensorAzul2;

	    @FXML
	    private ImageView sensorAmarillo1;

	    @FXML
	    private ImageView sensorAmarillo3;

	    @FXML
	    private ImageView sensorAmarillo2;
    
    	private Vector<Machine> machinesLogin;
	
		private Machine machine0;
		private Machine machine1;
		private Machine machine2;

		private Machine machine;

		private User directorLogin;
		
		private Pane pane;
		
	    
	    @FXML
	    public void initialize() {
	    	int b1, b2, b3, y1, y2, y3;
			
			setListaDirector(directorLogin, machinesLogin);
	    	setListaDirectorSensor(directorLogin, machinesLogin, machine);
	    	
	    	machine0 = machinesLogin.elementAt(0);
	    	machine1 = machinesLogin.elementAt(1);
	    	machine2 = machinesLogin.elementAt(2);
	    	
			sensorRojo1.setVisible(machine0.isbRed());
			sensorRojo2.setVisible(machine1.isbRed());
			sensorRojo3.setVisible(machine2.isbRed());
			
			b1 = machine0.getiBlue();
			if(b1 < 10) {
				sensorAzul1.setVisible(false);
			} else if(b1 > 10) {
				sensorAzul1.setVisible(true);
			}
			
			b2 = machine1.getiBlue();
			if(b2 < 10) {
				sensorAzul2.setVisible(false);
			} else if(b2 > 10) {
				sensorAzul2.setVisible(true);
			}
			
			b3 = machine2.getiBlue();
			if(b3 < 10) {
				sensorAzul3.setVisible(false);
			} else if(b3 > 10) {
				sensorAzul3.setVisible(true);
			}
			
			
			y1 =  machine0.getiYellow();
			if(y1 < 10) {
				sensorAmarillo1.setVisible(false);
			} else if(y1 > 10) {
				sensorAmarillo1.setVisible(true);
			}
			
			y2 = machine1.getiYellow();
			if(y2 < 10) {
				sensorAmarillo2.setVisible(false);
			} else if(y2>10) {
				sensorAmarillo2.setVisible(true);
			}
			
			y3 = machine2.getiYellow();
			if(y3<10) {
				sensorAmarillo3.setVisible(false);
			} else if(y3>10) {
				sensorAmarillo3.setVisible(true);
			}			
	    	
	    	labelMachine1.setText("Sensor 1\n" + machine0.getLugar());
	    	labelMachine2.setText("Sensor 2\n" + machine1.getLugar());
	    	labelMachine3.setText("Sensor 3\n" + machine2.getLugar());
	    	nombreDirector.setText(directorLogin.getNombre());
	    }
	    
	    void deStringALabel(Label labelMachine) {
	    	try{
	            String host = "jdbc:sqlite:C://app/app.sqlite";
	            Connection con = DriverManager.getConnection(host);
	            PreparedStatement pst = null;
	            String SQL = "select * from labels";
	            pst=con.prepareStatement(SQL);
	            ResultSet rs=pst.executeQuery();

	            while(rs.next()){

	                String name=rs.getString("Name");
	                Double Y=rs.getDouble("Y");
	                Double X=rs.getDouble("X");
	                String Text=rs.getString("Text");

	                labelMachine1.setLayoutX(X);
	                labelMachine1.setLayoutX(Y);
	                labelMachine1.setText(Text);
	                labelMachine1.setId(name);
	                pane.getChildren().add(labelMachine);

	           }
	          } catch (SQLException ex){      
	              //Logger.getLogger(app.class.getName()).log(Level.SEVERE, null, ex);
	          }
	    }

	    @FXML
	    void verSensor1(ActionEvent event) {
	    	try {
	    		
				FXMLLoader loaderVS = new FXMLLoader(getClass().getResource("../mainD.fxml"));
				
				ControllerMainD controlVS = new ControllerMainD();
				
				Vector<Machine> vectorMachine = machinesLogin;
				Machine machineMainD = machine0;
				controlVS.setListaDirectorSensor(directorLogin, vectorMachine, machineMainD);
				
				loaderVS.setController(controlVS);
				
				Parent rootVS = loaderVS.load();
				
				Stage stageVS = new Stage();
				stageVS.setScene(new Scene(rootVS));
				Stage stage = (Stage) buttonSensor1.getScene().getWindow();
			    stage.close();
				stageVS.show();
				
			} catch(Exception e) {
				e.printStackTrace();
			}
	    }

	    @FXML
	    void verSensor2(ActionEvent event) {
	    	try {
				FXMLLoader loaderVS = new FXMLLoader(getClass().getResource("../mainD.fxml"));
				
				ControllerMainD controlVS = new ControllerMainD();
				
				Vector<Machine> vectorMachine = machinesLogin;
				Machine machineMainD = machine1;
				controlVS.setListaDirectorSensor(directorLogin, vectorMachine, machineMainD);
				
				loaderVS.setController(controlVS);
				
				Parent rootVS = loaderVS.load();
				
				Stage stageVS = new Stage();
				stageVS.setScene(new Scene(rootVS));
				Stage stage = (Stage) buttonSensor2.getScene().getWindow();
			    stage.close();
				stageVS.show();
				
			} catch(Exception e) {
				e.printStackTrace();
			}
	    }

	    @FXML
	    void verSensor3(ActionEvent event) {
	    	try {
				FXMLLoader loaderVS = new FXMLLoader(getClass().getResource("../mainD.fxml"));
				
				ControllerMainD controlVS = new ControllerMainD();
				
				Vector<Machine> vectorMachine = machinesLogin;
				Machine machineMainD = machine2;
				controlVS.setListaDirectorSensor(directorLogin, vectorMachine, machineMainD);
				
				loaderVS.setController(controlVS);
				
				Parent rootVS = loaderVS.load();
				
				Stage stageVS = new Stage();
				stageVS.setScene(new Scene(rootVS));
				Stage stage = (Stage) buttonSensor3.getScene().getWindow();
			    stage.close();
				stageVS.show();
				
			} catch(Exception e) {
				e.printStackTrace();
			}
	    }

	    @FXML
	    void actualizar(ActionEvent event) {
	        labelActualizar.setText("Actualizando...");
	    	Connection conn = null;
	        Statement stmt = null;
	        String sql;
	        
	        try {
	            //STEP 1: Register JDBC driver
	        	Class.forName("org.mariadb.jdbc.Driver");

	            //STEP 2: Open a connection
	            System.out.println("Connecting to a selected database...");

	            Connection conn = DriverManager.getConnection(
    			Config.getDbUrl(),
    			Config.getDbUser(),
    			Config.getDbPass()
			);

	            System.out.println("Connectado a la Base de Datos...");
	            
				sql = "SELECT bRed, iBlue, iYellow, Auto"
						+ " FROM Dispositivo "
						+ " JOIN Usa USING (ID_Machine) "
						+ " JOIN User USING (ID_User) "
						+ " WHERE ID_User = " + " '" + directorLogin.getId() + "' "
						+ " ORDER BY ID_Machine";
				System.out.println("sql Select: " + sql);
				stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(sql);
				int i = 0;
				
				while (rs.next()) {
					machinesLogin.get(i).setbRed(rs.getBoolean("bRed"));
					machinesLogin.get(i).setiBlue(rs.getInt("iBlue"));
					machinesLogin.get(i).setiYellow(rs.getInt("iYellow"));
					machinesLogin.get(i).setAuto(rs.getBoolean("Auto"));
					i++;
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
	        initialize();
	        labelActualizar.setText("Actualizado");
	    }
	    
	    @FXML
	    void funcionCorreo(ActionEvent event) {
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
	            		+ "WHERE ID_Mail = ID_Mail_ER AND nombreRemitente = '" + directorLogin.getNombre() + "';";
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
	            		+ "WHERE ID_Mail = ID_Mail_ER AND nombreDestinatario = '" + directorLogin.getNombre() + "';";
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
	        
	        System.out.println(listaMensajesEnviados);
	        
	    	try {
				FXMLLoader loaderInfoY = new FXMLLoader(getClass().getResource("../mensajeLista.fxml"));
				
				String nombreDirectorLogin = directorLogin.getNombre();
				ControllerMensajeLista controlMLista = new ControllerMensajeLista();
				controlMLista.setMailMain(nombreDirectorLogin, listaMensajesRecibidos, listaMensajesEnviados);		
				loaderInfoY.setController(controlMLista);
			
				Parent rootIY = loaderInfoY.load();
			
				Stage stageIY = new Stage();
				stageIY.setScene(new Scene(rootIY));
				stageIY.show(); 
			
			} catch(Exception e) {
				e.printStackTrace();
			}
	    }
	    
	    public void setListaDirector(User directorLogin, Vector<Machine> machinesLogin) {
	        this.directorLogin = directorLogin;
	        this.machinesLogin = machinesLogin;
	    }
	    
	    public void setListaDirectorSensor(User directorLogin, Vector<Machine> machinesLogin, Machine machine) {
	        this.directorLogin = directorLogin;
	        this.machinesLogin = machinesLogin;
	        this.machine = machine;
	    }
	}