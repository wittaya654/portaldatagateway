package com.ddlg.webapp.infra;

import java.io.IOException;
import java.net.URL;
import java.util.Properties;

public class Localization {

	public static final String LANG_TH = "th";
	public static final String LANG_EN = "en";
	
    private Properties Prop;
    private static Localization conf = null;
    private static String KPI_PROP = null;
    
    private String m_lang = "th";

    private Localization(){
    	KPI_PROP = "prop/lang_th.properties";
    }
    
    public static Localization getInstance() {
        if (conf == null) {
            conf = new Localization();
            conf.init();
        }
        return conf;
    }

    public void init() {
        Prop = new Properties();

        URL settingsUrl = Thread.currentThread().getContextClassLoader().getResource(KPI_PROP);

        if (settingsUrl == null) {
//            throw new IllegalStateException(KPI_PROP +" missing");
        	setLang(Localization.LANG_TH);
        }

        try {
            Prop.load(settingsUrl.openStream());
            
        } catch (IOException e) {
            throw new RuntimeException("Could not load "+KPI_PROP + e);
        }
    }

    public String getValue(String key, String Default) {
        return Prop.getProperty(key, Default);
    }
    
    public boolean setLang(String lang){
    	m_lang = lang.toLowerCase();
    	KPI_PROP = "prop/lang_" + m_lang + ".properties";
    	init();
    	
    	return true;
    }
    
    @Override
    protected Object clone() throws CloneNotSupportedException {
    	return null;
    }
}