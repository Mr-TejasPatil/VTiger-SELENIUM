package genericUtility;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;


/**
 * This a class for property file
 * @version 26-03-20
 */

public class PropertiesUtility {
	
	/**
	 * 
	 * @param key
	 * @return
	 * @throws IOException
	 */
	
	public String getDataFromProerties(String key) throws IOException{
		
		FileInputStream fsi = new FileInputStream(IPathUtility.propertiesPath);
		
		Properties pro =new Properties();
		
		pro.load(fsi);
		
		
		String value = pro.getProperty(key);
		
		
		return value;
		
	}
	
	public void setDataFromProperties(String key, String value, String comment) throws IOException {
		
		FileInputStream fileInputStream = new FileInputStream(IPathUtility.propertiesPath);
		
		
		Properties properties = new Properties();
		
		properties.load(fileInputStream);
		
		properties.setProperty(key, value);
		
		FileOutputStream fileOutputStream = new FileOutputStream(IPathUtility.propertiesPath);
		
		properties.store(fileOutputStream, comment);
		
		
		
	}

}
