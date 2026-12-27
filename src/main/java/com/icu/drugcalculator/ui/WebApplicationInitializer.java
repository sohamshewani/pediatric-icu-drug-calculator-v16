package com.icu.drugcalculator.ui;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import javax.servlet.Filter;
import java.util.Arrays;
import java.util.List;

@Configuration
public class WebApplicationInitializer {
    @Bean
    public FilterRegistrationBean<Filter> filterRegistrationBean() {
        FilterRegistrationBean<Filter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new LoggingFilter());
        List<String> urlPatterns = Arrays.asList("/");
        registration.setUrlPatterns(urlPatterns);
        return registration;
    }
}
class LoggingFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        // Log the request and response details here.
        chain.doFilter(request, response);
    }
}