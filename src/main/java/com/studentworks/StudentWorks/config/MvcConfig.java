package com.studentworks.StudentWorks.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
public class MvcConfig {

    @Bean 
    public InternalResourceViewResolver viewResolver() { //view resolver 
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
        resolver.setPrefix("/WEB-INF/jsp/"); // JSP folder
        resolver.setSuffix(".jsp");
        return resolver;
    }
}
