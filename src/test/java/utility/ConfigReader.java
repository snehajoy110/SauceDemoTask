package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private static final Properties prop=new Properties();//Properties is a java class (java.util)that stores key-value paires as text
	
	static {
		try(FileInputStream file=new FileInputStream("src/main/resources/Config/configuration.properties")) {
			prop.load(file);//reads the contents into prop
		}catch(IOException e) {
			throw new RuntimeException("Could not load configuration.properties",e);
		}
	}
	
	public static String getProperty(String key) {//This method takes a key and returns its value from the loaded configuration
		return prop.getProperty(key);
		
	}

}
