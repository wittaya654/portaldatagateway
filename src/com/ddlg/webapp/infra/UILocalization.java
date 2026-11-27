package com.ddlg.webapp.infra;

import java.io.IOException;
import java.net.URL;
import java.util.Properties;


public class UILocalization {

    private Properties Prop;
    private static UILocalization conf = null;
    private static String APP_PROP = "prop/lang_th.properties";
    
    private UILocalization(){
    	
    }
    
    public static UILocalization getInstance() {
        if (conf == null) {
            conf = new UILocalization();
            conf.init();
        }
        return conf;
    }

    public void init() {
        Prop = new Properties();

        URL settingsUrl = Thread.currentThread().getContextClassLoader().getResource(APP_PROP);

        if (settingsUrl == null) {
            throw new IllegalStateException(APP_PROP +" missing");
        }

        try {
            Prop.load(settingsUrl.openStream());
            
        } catch (IOException e) {
            throw new RuntimeException("Could not load "+APP_PROP + e);
        }
    }

    public String getValue(String key, String Default) {
        return Prop.getProperty(key, Default);
    }
    
    @Override
    protected Object clone() throws CloneNotSupportedException {
    	return null;
    }
    
}