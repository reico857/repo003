package org.sang;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;


@SpringBootApplication
@MapperScan("org.sang.mapper")
public class HrserverApplication extends WebMvcConfigurerAdapter  {

	
	public static void main(String[] args) {
		SpringApplication.run(HrserverApplication.class, args);
	}
	
//	@Override  
//    public void addCorsMappings(CorsRegistry registry) {  
//  
//        registry.addMapping("/**")  
//                .allowCredentials(true)  
//                .allowedHeaders("*")  
//                .allowedOrigins("*")  
//                .allowedMethods("*");  
//  
//    } 
}
