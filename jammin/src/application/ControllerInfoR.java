package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class ControllerInfoR {

	 @FXML
	    private ImageView jamminLogo;

	    @FXML
	    private ImageView logo;

	    @FXML
	    private Label labelTitulo;

	    @FXML
	    private ImageView imagenRed;

	    @FXML
	    private Label labelInfrarrojo;

	    @FXML
	    private Label labelInfo;

	    @FXML
	    private Button buttonVolver;
	    
	    @FXML
	    private Button buttonEspannol;

	    @FXML
	    private Button buttonEnglish;

	    @FXML
	    private Button buttonJapones;
	    
	    @FXML
	    void initialize() {
	    	labelInfo.setText("En Jammin', comprendemos la importancia de utilizar correctamente nuestra tecnología de infrarrojos para garantizar un rendimiento óptimo. "
	    			+ "Nuestros sensores infrarrojos están diseñados para proporcionar lecturas precisas y precisas, "
	    			+ "pero para aprovecharlos al máximo, es importante usarlos de la manera correcta. "
	    			+ "Cuando utilice el sensor de infrarrojos, asegúrese de colocarlo en un lugar donde ningún objeto lo obstruya, "
	    			+ "ya que esto puede afectar la precisión de las lecturas. "
	    			+ "Además, es importante mantener el sensor limpio y libre de polvo o residuos, "
	    			+ "ya que esto también puede afectar la precisión de las lecturas. "
	    			+ "Además, es importante tener en cuenta que los sensores infrarrojos son sensibles a la luz solar y otras fuentes de radiación infrarroja, "
	    			+ "así que asegúrese de colocar el sensor correctamente para evitar interferencias. "
	    			+ "Al seguir estas sencillas pautas, puede asegurarse de que su sensor de infrarrojos "
	    			+ "continúe brindando resultados precisos y confiables para todas sus necesidades de detección.");	
	    }
	    

	    @FXML
	    void cambiarIdiomaEsp(ActionEvent event) {
	    	labelInfo.setText("");
	    	labelInfo.setText("En Jammin', comprendemos la importancia de utilizar correctamente nuestra tecnología de infrarrojos para garantizar un rendimiento óptimo. "
	    			+ "Nuestros sensores infrarrojos están diseñados para proporcionar lecturas precisas y precisas, "
	    			+ "pero para aprovecharlos al máximo, es importante usarlos de la manera correcta. "
	    			+ "Cuando utilice el sensor de infrarrojos, asegúrese de colocarlo en un lugar donde ningún objeto lo obstruya, "
	    			+ "ya que esto puede afectar la precisión de las lecturas. "
	    			+ "Además, es importante mantener el sensor limpio y libre de polvo o residuos, "
	    			+ "ya que esto también puede afectar la precisión de las lecturas. "
	    			+ "Además, es importante tener en cuenta que los sensores infrarrojos son sensibles a la luz solar y otras fuentes de radiación infrarroja, "
	    			+ "así que asegúrese de colocar el sensor correctamente para evitar interferencias. "
	    			+ "Al seguir estas sencillas pautas, puede asegurarse de que su sensor de infrarrojos "
	    			+ "continúe brindando resultados precisos y confiables para todas sus necesidades de detección.");	
	    }

	    @FXML
	    void cambiarIdiomaJap(ActionEvent event) {
	    	labelInfo.setText("");
	    	labelInfo.setText("Jammin' では、赤外線技術を正しく使用して最適なパフォーマンスを確保することの重要性を理解しています。"
	    			+ "当社の赤外線センサーは、正確で正確な測定値を提供するように設計されていますが、それらを最大限に活用するには、正しい方法で使用することが重要です。"
	    			+ "赤外線センサーを使用するときは、読み取りの精度に影響を与える可能性があるため、"
	    			+ "物体によって遮られない場所に配置してください。さらに、センサーを清潔に保ち、ほこりや破片がないようにすることが重要です。"
	    			+ "これも読み取りの精度に影響を与える可能性があるためです。"
	    			+ "さらに、赤外線センサーは太陽光やその他の赤外線放射源に敏感であることに注意することが重要です。"
	    			+ "そのため、干渉を避けるためにセンサーを正しく配置してください。これらの簡単なガイドラインに従うことで、"
	    			+ "赤外線センサーがすべてのセンシング ニーズに対して正確で信頼性の高い結果を提供し続けることができます。");
	    }

	    @FXML
	    void cambiarIdiomaEng(ActionEvent event) {
	    	labelInfo.setText("");
	    	labelInfo.setText("At Jammin', we understand the importance of using our infrared technology "
	    			+ "correctly to ensure optimal performance. Our infrared sensors are designed to provide precise and accurate readings, "
	    			+ "but to get the most out of them, it's important to use them in the right way. When using the infrared sensor, "
	    			+ "make sure that it is placed in a location where it will not be obstructed by any objects, as this can affect the accuracy of the readings."
	    			+ "Additionally, it is important to keep the sensor clean and free of dust or debris, as this can also affect the accuracy of the readings."
	    			+ "Furthermore, it's important to note that Infrared sensors are sensitive to sunlight and other sources of infrared radiation,"
	    			+ " so make sure to position the sensor correctly to avoid interference. By following these simple guidelines, "
	    			+ "you can ensure that your infrared sensor continues to provide accurate and reliable results for all your sensing needs.");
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

	}
