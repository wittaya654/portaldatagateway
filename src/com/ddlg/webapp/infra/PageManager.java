package com.ddlg.webapp.infra;

public class PageManager {
	private static PageManager m_instance = null;
	
	public static final int PAGE_HOME = 0000;
	public static final int PAGE_PHONETIC_HOME = 1000;
	public static final int PAGE_ANALYTIC_HOME = 2000;
	public static final int PAGE_DATASOURCE_HOME = 3000;
	public static final int PAGE_CONVER_HOME = 4000;
	public static final int PAGE_SETTINGS_HOME = 5000;
	public static final int PAGE_USER_HOME = 6000;
	
	public static final int PAGE_GENTELELLA = 99000;
	
	private int m_currentPage = this.PAGE_HOME;
	
	private PageManager(){
		
	}
	
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return null;
	}
	
	public static PageManager getInstance(){
		if(m_instance == null){
			m_instance = new PageManager();
		}
		
		return m_instance;
	}
	
	public void setPageIndex(int pageIndex){
		this.m_currentPage = pageIndex;
	}
	
	public int getPageIndex(){
		return m_currentPage;
	}
}
