package com.taashee.training.web.SpringWebApp.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@ConfigurationProperties("taashee")
@Component
public class CustomAppConfiguration {
	
   private String url;
   private String state;
   
public String getUrl() {
	return url;
}
public void setUrl(String url) {
	this.url = url;
}
public String getState() {
	return state;
}
public void setState(String state) {
	this.state = state;
}
 
}
