package com.apiwebservice.utilities.fileManager;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Props {

    private static String fs = File.separator;



    public static String getConfig(String keyName){
        String configPath = String.format("%ssrc%smain%sresources%stestConfig%s", fs, fs, fs, fs, fs);
        String settingFilePath = configPath + getEnv();
        String filePath = System.getProperty("user.dir")+settingFilePath;
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(filePath);
        } catch (FileNotFoundException e) {
            e.printStackTrace();        }
        Properties properties = new Properties();
        try {
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String value = properties.getProperty(keyName);
        return value;
    }

    private static String getEnv(){
        String env = System.getProperty("env");
        if(env.toLowerCase().contains("dev")){
            return "dev.properties";
        }else if(env.toLowerCase().contains("ci")){
            return "ci.properties";
        }else if(env.toLowerCase().contains("preprod")) {
            return "preprod.properties";
        }
        throw new IllegalStateException("Environment unknown");
    }




}
