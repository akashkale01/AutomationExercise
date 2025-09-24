
	package utils;

	import java.io.FileInputStream;
	import java.io.IOException;
	import java.util.Properties;

	public class ConfigReader {

	    private Properties prop;

	    /**
	     * Loads the properties from the config.properties file
	     * @return Properties object with all config values
	     */
	    public Properties initProperties() {
	        prop = new Properties();
	        try (FileInputStream fis = new FileInputStream("src/main/resources/config.properties")) {
	            prop.load(fis);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        return prop;
	    }

	    /**
	     * Get value by key from loaded properties
	     * @param key - property key
	     * @return value as String
	     */
	    public String getProperty(String key) {
	        if (prop == null) {
	            initProperties();
	        }
	        return prop.getProperty(key);
	    }

		public static String get(String string) {
			
			return null;
		}
	}