package com.AutomationExcercise.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfigFile {
	   Properties prop;
	   
       public ReadConfigFile() throws IOException {
    	   FileInputStream fis = new FileInputStream("./src/test/resources/TestData.properties");
    	   prop = new Properties();
    	   prop.load(fis);
       }
       
       public String readProperty(String key) {
    	   return prop.getProperty(key);
       }
}
