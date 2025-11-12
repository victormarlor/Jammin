package model.common;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.Normalizer;

import javafx.scene.control.TextField;

/**
 * @author Javier
 */
public class Lector {
	
	public static String normalizeText(String text) {
		//https://es.stackoverflow.com/questions/31178/c%C3%B3mo-limpiar-string-de-tildes-en-java
		String cadenaNormalize = Normalizer.normalize(text, Normalizer.Form.NFD);   
		String cadenaSinAcentos = cadenaNormalize.replaceAll("[^\\p{ASCII}]", "");
		
		return (cadenaSinAcentos.toUpperCase());
	}
	
    /**
    * Lee el mensaje que mandamos y lo transforma a texto
    * @param labelUsuario Imprime el motivo por el que queremos meter texto
    * @return String Devuelve el c digo con el int ya cambiado
    */
	public static String leerTextoString(String string) {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String sRet = null;
		try {
            System.out.print(string);
			String entrada = br.readLine();
			sRet = entrada;
		} catch (IOException e) {
			System.out.println("Error de IO");
        } catch (NumberFormatException e) {
            System.out.println("Error de formato de número");
		}
		return sRet;
	}
	
    /**
    * Lee el mensaje que mandamos y lo transforma a texto
    * @param labelUsuario Imprime el motivo por el que queremos meter texto
    * @return String Devuelve el c digo con el int ya cambiado
    */
	public static String leerTextoTextField(TextField labelUsuario) {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String sRet = null;
		try {
            System.out.print(labelUsuario);
			String entrada = br.readLine();
			sRet = entrada;
		} catch (IOException e) {
			System.out.println("Error de IO");
        } catch (NumberFormatException e) {
            System.out.println("Error de formato de número");
		}
		return sRet;
	}
	
    /**
    * Lee el mensaje que mandamos y lo transforma a texto
    * @param labelUsuario Imprime el motivo por el que queremos meter texto
    * @return String Devuelve el c digo con el int ya cambiado
    */
	public static String comprobarTexto(boolean labelUsuario) {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String sRet = null;
		try {
            System.out.print(labelUsuario);
			String entrada = br.readLine();
			sRet = entrada;
		} catch (IOException e) {
			System.out.println("Error de IO");
        } catch (NumberFormatException e) {
            System.out.println("Error de formato de número");
		}
		return sRet;
	}

    /**
    * Lee el mensaje que mandamos y lo introduce como c digo (transforma el int a String) pero positivo
    * @param mensaje Lo necesitamos para introducir el mensaje, si no no hace nada
    * @return String Devuelve el c digo con el int ya cambiado
    */
    public static int leerEnteroPositivo(String mensaje) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int iRet = -1;
        try {
            System.out.print(mensaje);
            String entrada = br.readLine();
            iRet = Integer.parseUnsignedInt(entrada);
        } catch (IOException e) {
            System.out.println("Error de IO");
        } catch (NumberFormatException e) {
            System.out.println("Error de formato de n mero");
        }
        return iRet;
    }


    /**
    * Lee el mensaje que mandamos y lo introduce como c digo (transforma el int a String)
    * @param mensaje Lo necesitamos para introducir el mensaje, si no no hace nada
    * @return String Devuelve el código con el int ya cambiado
    */
    public static int leerCodigo(String mensaje) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int iRet = -1;
        try {
            System.out.print(mensaje);
            String entrada = br.readLine();
            iRet = Integer.parseInt(entrada);
        } catch (IOException e) {
            System.out.println("Error de IO");
        } catch (NumberFormatException e) {
            System.out.println("Error de formato de número");
        }
        return iRet;
    }
}