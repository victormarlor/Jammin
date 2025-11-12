package model.common;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Clase Config
 * 
 * Se encarga de leer el archivo "config.properties" desde la raíz del proyecto.
 * Si no lo encuentra, usa valores por defecto.
 */
public class Config {
    private static final String CONFIG_FILE = "config.properties";
    private static Properties props = new Properties();

    static {
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            props.load(fis);
        } catch (IOException e) {
            System.err.println("⚠️ No se pudo cargar config.properties. Usando valores por defecto.");
        }
    }

    public static String getDbUrl() {
        return props.getProperty("db.url", "jdbc:mariadb://localhost/prijammin");
    }

    public static String getDbUser() {
        return props.getProperty("db.user", "root");
    }

    public static String getDbPass() {
        return props.getProperty("db.pass", "");
    }
}
