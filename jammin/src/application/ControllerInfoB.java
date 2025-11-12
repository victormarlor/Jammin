package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class ControllerInfoB {

	 @FXML
	    private ImageView jamminLogo;

	    @FXML
	    private ImageView logo;

	    @FXML
	    private Label labelTitulo;

	    @FXML
	    private ImageView imagenBlue;

	    @FXML
	    private Label labelSonido;

	    @FXML
	    private Label infoBlue;

	    @FXML
	    private Button buttonVolver;

	    @FXML
	    private Button buttonEspannol;

	    @FXML
	    private Button buttonIngles;

	    @FXML
	    private Button botonJapones;
	    
	    void initialize() {
	    	infoBlue.setText("En Jammin', nos enorgullecemos de ofrecer sensores de micrófono de alta calidad que están diseñados "
	    			+ "para brindar resultados precisos y confiables. Para asegurarse de aprovechar al máximo el sensor de su micrófono, "
	    			+ "es importante usarlo correctamente. Primero, asegúrese de que el sensor esté colocado en un lugar donde ningún "
	    			+ "objeto lo obstruya, ya que esto puede afectar la precisión de las lecturas. "
	    			+ "Además, es importante mantener el sensor del micrófono alejado de cualquier fuente de contaminación acústica, "
	    			+ "como el tráfico o la construcción, para minimizar las interferencias y garantizar los mejores resultados posibles. "
	    			+ "Al seguir estas pautas simples, puede asegurarse de que el sensor de su micrófono continúe brindando "
	    			+ "resultados precisos y confiables para todas sus necesidades de audio.");
	    }

	    @FXML
	    void volver(ActionEvent event) {
	    	try {
				Stage stage = (Stage) buttonVolver.getScene().getWindow();
			    stage.close();
				
			} catch(Exception e) {
				e.printStackTrace();
			}
	    }
	    
	    @FXML
	    void cambiarIdiomaEng(ActionEvent event) {
	    	infoBlue.setText("");
	    	infoBlue.setText("At Jammin', we pride ourselves on providing high-quality microphone sensors that are designed to deliver "
	    			+ "accurate and reliable results. To ensure that you get the most out of your microphone sensor, it's important to use it properly. "
	    			+ "First, make sure that the sensor is placed in a location where it will not be obstructed by any objects, "
	    			+ "as this can affect the accuracy of the readings. Additionally, it is important to keep the microphone sensor away "
	    			+ "from any sources of noise pollution, such as traffic or construction, to minimize interference and ensure the best possible results. "
	    			+ "By following these simple guidelines, you can ensure that your microphone sensor continues to provide accurate and reliable results for all your audio needs.");
	    	
	    }

	    @FXML
	    void cambiarIdiomaEsp(ActionEvent event) {
	    	infoBlue.setText("");
	    	infoBlue.setText("En Jammin', nos enorgullecemos de ofrecer sensores de micrófono de alta calidad que están diseñados "
	    			+ "para brindar resultados precisos y confiables. Para asegurarse de aprovechar al máximo el sensor de su micrófono, "
	    			+ "es importante usarlo correctamente. Primero, asegúrese de que el sensor esté colocado en un lugar donde ningún "
	    			+ "objeto lo obstruya, ya que esto puede afectar la precisión de las lecturas. "
	    			+ "Además, es importante mantener el sensor del micrófono alejado de cualquier fuente de contaminación acústica, "
	    			+ "como el tráfico o la construcción, para minimizar las interferencias y garantizar los mejores resultados posibles. "
	    			+ "Al seguir estas pautas simples, puede asegurarse de que el sensor de su micrófono continúe brindando "
	    			+ "resultados precisos y confiables para todas sus necesidades de audio.");
	    }

	    @FXML
	    void cambiarIdiomaJap(ActionEvent event) {
	    	infoBlue.setText("");
	    	infoBlue.setText("Jammin' では、正確で信頼性の高い結果を提供するように設計された高品質のマイク センサーを提供することに誇りを持っています。"
	    			+ "マイク センサーを最大限に活用するには、適切に使用することが重要です。"
	    			+ "最初に、センサーが障害物によって遮られない場所に配置されていることを確認してください。"
	    			+ "これは読み取りの精度に影響を与える可能性があります。さらに、干渉を最小限に抑えて最良の結果を得るために、"
	    			+ "マイクセンサーを交通や建設などの騒音源から遠ざけることが重要です。"
	    			+ "これらの簡単なガイドラインに従うことで、マイク センサーがすべてのオーディオ ニーズに対して正確で信頼できる結果を提供し続けることができます。");
	    }
	}
