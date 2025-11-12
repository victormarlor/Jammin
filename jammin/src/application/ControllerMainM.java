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
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.Machine.Machine;
import model.Mail.Mail;
import model.User.User;

public class ControllerMainM {

	  @FXML
	    private ImageView imagenBlue;

	    @FXML
	    private ImageView imagenRed;

	    @FXML
	    private ImageView imagenYellow;
	    
	    @FXML
	    private Slider sliderBlue;

	    @FXML
	    private Slider sliderYellow;

	    @FXML
	    private Button ButtonInfoR;

	    @FXML
	    private Button ButtonInfoB;

	    @FXML
	    private Button ButtonInfoY;

	    @FXML
	    private Button ButtonActivarR;

	    @FXML
	    private ImageView jamminLogo;

	    @FXML
	    private Label labelMenuM;

	    @FXML
	    private ImageView skeleton;

	    @FXML
	    private ImageView skeletonBlue;

	    @FXML
	    private ImageView skeletonRed;

	    @FXML
	    private ImageView skeletonYellow;
	    
	    @FXML
	    private Label labelB;

	    @FXML
	    private Label labelY;

	    @FXML
	    private Label labelNombreManager;
	    
	    @FXML
	    private Label labelCalle;

	    @FXML
	    private Label labelAutoManual;
	    
	    @FXML
	    private Button buttonCorreo;
	    
	    @FXML
	    private Button buttonManual;

	    @FXML
	    private Button buttonUpdate;
		
		private User userLogin;
		
		private boolean sRed;

        private int sBlue;

        private int sYellow;
        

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

            labelNombreManager.setText(userLogin.getNombre());
            labelCalle.setText(userLogin.getMachine().getLugar());

			labelB.setText(Integer.toString(userLogin.getMachine().getiBlue()) + "%");
			labelY.setText(Integer.toString(userLogin.getMachine().getiYellow()) + "%");
			
			if(userLogin.getMachine().isAuto() == false){
	            labelAutoManual.setText("Manual");
			} else {
				labelAutoManual.setText("Automático");
			}
        }

        @FXML
        void activarY(MouseEvent  event) throws IOException {
        	if(userLogin.getMachine().isAuto() == false) {
            double a;
            String yLabel;

            a = sliderYellow.getValue();
            
            FadeTransition fadeTransition = new FadeTransition(Duration.seconds(1),skeletonYellow); 
            if(a < 10) {
                fadeTransition.setFromValue(1);
                fadeTransition.setToValue(0);
                skeletonYellow.setVisible(false);
            } else if(a > 10) {
                fadeTransition.setFromValue(0);
                fadeTransition.setToValue(1);
                skeletonYellow.setVisible(true);
            }
            fadeTransition.play();
            
            sYellow =(int) sliderYellow.getValue();
            yLabel = Integer.toString(userLogin.getMachine().getiYellow());
			labelY.setText(yLabel+"%");

            userLogin.getMachine().setiYellow(sYellow);
            
            Connection conn =  null;
            Statement stmt = null;
            String sql;

            try {
                Class.forName("org.mariadb.jdbc.Driver");
                System.out.println("Conectando a la base de datos...");

                conn = DriverManager.getConnection(
    			Config.getDbUrl(),
    			Config.getDbUser(),
    			Config.getDbPass()
);


                System.out.println("¡Conectado!");
                sql = "UPDATE Dispositivo"
                        + " SET iYellow = " + sYellow 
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
        void activarB(MouseEvent  event) throws IOException {
        	if(userLogin.getMachine().isAuto() == false) {
            String bLabel;
            double a = sliderBlue.getValue();
            FadeTransition fadeTransition = new FadeTransition(Duration.seconds(1),skeletonBlue);
            if(a < 10) { 
                fadeTransition.setFromValue(1);
                fadeTransition.setToValue(0);
                skeletonBlue.setVisible(false);
            } else if(a > 10) {
                fadeTransition.setFromValue(0);
                fadeTransition.setToValue(1);
                skeletonBlue.setVisible(true);
            }
            fadeTransition.play();
            
            sBlue=(int) sliderBlue.getValue();
            bLabel = Integer.toString(userLogin.getMachine().getiBlue());
			labelB.setText(bLabel+"%");
			userLogin.getMachine().setiBlue(sBlue);
			
			Connection conn =  null;
            Statement stmt = null;
            String sql;

            try {
                Class.forName("org.mariadb.jdbc.Driver");
                System.out.println("Conectando a la base de datos...");

                conn = DriverManager.getConnection(
                        "jdbc:mariadb://195.235.211.197/prijammin", USER, PASS);

                System.out.println("¡Conectado!");
                sql = "UPDATE Dispositivo"
                        + " SET iBlue = " + sBlue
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
        void activarR(ActionEvent event) throws IOException {
        	if(userLogin.getMachine().isAuto() == false) {
            FadeTransition fadeTransition = new FadeTransition(Duration.seconds(1),skeletonRed); 
            if(skeletonRed.isVisible()) {
                fadeTransition.setFromValue(1);
                fadeTransition.setToValue(0);
                skeletonRed.setVisible(false);
                sRed = false;
            } else {
                fadeTransition.setFromValue(0);
                fadeTransition.setToValue(1);
                skeletonRed.setVisible(true);
                sRed = true;
            }
            fadeTransition.play();
            userLogin.getMachine().setbRed(sRed);

			Connection conn =  null;
            Statement stmt = null;
            String sql;

            try {
                Class.forName("org.mariadb.jdbc.Driver");
                System.out.println("Conectando a la base de datos...");

                conn = DriverManager.getConnection(
                        "jdbc:mariadb://195.235.211.197/prijammin", USER, PASS);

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
	    void mostrarInfoB(ActionEvent event) {
	    	try {
				FXMLLoader loaderInfoB = new FXMLLoader(getClass().getResource("../infoB.fxml"));
				
				ControllerInfoB controlInfoBManager = new ControllerInfoB();
				
				loaderInfoB.setController(controlInfoBManager);
				
				Parent rootIB = loaderInfoB.load();
				
				Stage stageIB = new Stage();
				stageIB.setScene(new Scene(rootIB));
				stageIB.show();
				
			} catch(Exception e) {
				e.printStackTrace();
			}
	    }

	    @FXML
	    void mostrarInfoR(ActionEvent event) {
	    	try {
				FXMLLoader loaderInfoR = new FXMLLoader(getClass().getResource("../infoR.fxml"));
				
				ControllerInfoR controlInfoRManager = new ControllerInfoR();
				
				loaderInfoR.setController(controlInfoRManager);
				
				Parent rootIR = loaderInfoR.load();
				
				Stage stageIR = new Stage();
				stageIR.setScene(new Scene(rootIR));
				stageIR.show(); 
				
			} catch(Exception e) {
				e.printStackTrace();
			}
	    }

	    @FXML
	    void mostrarInfoY(ActionEvent event) {
	    	try {
				FXMLLoader loaderInfoY = new FXMLLoader(getClass().getResource("../infoY.fxml"));
				
				ControllerInfoY controlInfoY = new ControllerInfoY();
				
				loaderInfoY.setController(controlInfoY);
				
				Parent rootIY = loaderInfoY.load();
				
				Stage stageIY = new Stage();
				stageIY.setScene(new Scene(rootIY));
				stageIY.show(); 
				
			} catch(Exception e) {
				e.printStackTrace();
			}
	    }
	    
	    private void colorcarImagenBoton() {
			   java.net.URL linkButton1 = getClass().getResource("/application/botonencender.png");
			   
			   Image imageButton1 = new Image(linkButton1.toString(),70, 70, false, false);		   
			   
			   ButtonActivarR.setGraphic(new ImageView(imageButton1));  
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
		            
					labelB.setText(Integer.toString(rs.getInt("iBlue")) + "%");
					userLogin.getMachine().setiBlue(rs.getInt("iBlue"));
					
					labelY.setText(Integer.toString(rs.getInt("iYellow")) + "%");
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
	    
	    public void setListaManager(User userM) {
	    	this.userLogin = userM;
	    }
}