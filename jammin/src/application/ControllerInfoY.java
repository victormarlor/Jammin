package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class ControllerInfoY {

	  @FXML
	    private ImageView jamminLogo;

	    @FXML
	    private ImageView logo;

	    @FXML
	    private Label labelTitulo;

	    @FXML
	    private ImageView imagenYellow;

	    @FXML
	    private Label labelLuz;

	    @FXML
	    private Label labelTexto;

	    @FXML
	    private Button buttonVolver;

	    @FXML
	    private Button buttonJapones;

	    @FXML
	    private Button buttonEspannol;

	    @FXML
	    private Button buttonEnglish;
	    
	    public void initialize() {
	    	labelTexto.setText("En Jammin', entendemos la importancia de utilizar nuestros productos correctamente para garantizar su longevidad y eficacia. "
	    			+ "Nuestro sensor de luz no es una excepción. Al usar nuestro sensor de luz, "
	    			+ "es crucial asegurarse de que el sensor esté colocado en un lugar donde ningún objeto lo obstruya, "
	    			+ "ya que esto puede afectar la precisión de las lecturas. "
	    			+ "Además, es importante limpiar periódicamente el sensor para eliminar el polvo o "
	    			+ "los residuos que puedan haberse acumulado en la superficie. "
	    			+ "Al seguir estas pautas simples, puede asegurarse de que su sensor de luz "
	    			+ "continúe brindando lecturas precisas y confiables en los años venideros.");
	    }
	    
	    @FXML
	    void cambiarIdiomaEng(ActionEvent event) {
	    	labelTexto.setText("");
	    	labelTexto.setText("At Jammin', we understand the importance of utilizing our products correctly to ensure their longevity and effectiveness. "
	    			+ "Our light sensor is no exception. When using our light sensor, "
	    			+ "it is crucial to ensure that the sensor is placed in a location where it will not be obstructed by any objects, "
	    			+ "as this can affect the accuracy of the readings. "
	    			+ "Additionally, it is important to regularly clean the sensor to remove any dust or debris that "
	    			+ "may have accumulated on the surface. By following these simple guidelines, you can ensure that your light sensor "
	    			+ "continues to provide accurate and reliable readings for years to come.");
	    }

	    @FXML
	    void cambiarIdiomaEsp(ActionEvent event) {
	    	labelTexto.setText("");
	    	labelTexto.setText("En Jammin', entendemos la importancia de utilizar nuestros productos correctamente para garantizar su longevidad y eficacia. "
	    			+ "Nuestro sensor de luz no es una excepción. Al usar nuestro sensor de luz, "
	    			+ "es crucial asegurarse de que el sensor esté colocado en un lugar donde ningún objeto lo obstruya, "
	    			+ "ya que esto puede afectar la precisión de las lecturas. "
	    			+ "Además, es importante limpiar periódicamente el sensor para eliminar el polvo o "
	    			+ "los residuos que puedan haberse acumulado en la superficie. "
	    			+ "Al seguir estas pautas simples, puede asegurarse de que su sensor de luz "
	    			+ "continúe brindando lecturas precisas y confiables en los años venideros.");
	    }

	    @FXML
	    void cambiarIdiomaJap(ActionEvent event) {
	    	labelTexto.setText("");
	    	labelTexto.setText("Jammin' では、製品の寿命と有効性を確保するために製品を正しく使用することの重要性を理解しています。"
	    			+ "当社の光センサーも例外ではありません。当社の光センサーを使用する際は、読み取りの精度に影響を与える可能性があるため、"
	    			+ "センサーが障害物によって遮られない場所に配置されていることを確認することが重要です。さらに、センサーを定期的に清掃して、"
	    			+ "表面に蓄積した可能性のあるほこりや破片を取り除くことが重要です。これらの簡単なガイドラインに従うことで、"
	    			+ "光センサーが今後何年にもわたって正確で信頼性の高い測定値を提供し続けることが保証されます。");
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
