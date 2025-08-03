package com.trackanywhere.personaltracker.configurations;

import com.trackanywhere.personaltracker.filters.RequestPreProcessingFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfigurations {

    @Bean
    public FilterRegistrationBean<RequestPreProcessingFilter> requestPreProcessingFilterFilterRegistrationBean(){

        FilterRegistrationBean<RequestPreProcessingFilter> requestPreProcessingFilterFilterRegistrationBean = new FilterRegistrationBean<>();
        requestPreProcessingFilterFilterRegistrationBean.setFilter(new RequestPreProcessingFilter());
        requestPreProcessingFilterFilterRegistrationBean.addUrlPatterns("/api/*");
        return requestPreProcessingFilterFilterRegistrationBean;
    }
}
